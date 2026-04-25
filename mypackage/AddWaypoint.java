package mypackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class AddWaypoint {
	
	private String HTMLTemplate;
	private Globals globals; 
	
	public AddWaypoint() 
	{   
		globals = Globals.get_globals();
		HTMLTemplate = "";
        try
        {
            File file = new File("AddWaypoint.html");
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null)
            {
            	HTMLTemplate += line;
            }
            br.close();
        }
        catch(Exception e)
        {
        	System.out.println(e);
            HTMLTemplate = "<br>Welcome to PlanxtyPI 1<br>";
         }
	}
	
	public String addWaypoint()
	{
		ArrayList<String> sortedWaypoints = Utils.sortWaypoints(globals.Waypoints);
        String html = "<table><tr><th>Waypoint</th><th>Lat</th><th>Long</th><th>Description</th></tr><tr></tr>";
        for (String wpt : sortedWaypoints)
        {
            Waypoint latLong = globals.Waypoints.get(wpt);
            html += String.format("<tr><td>%s</td><td>%s<K/td><td>%s</td></tr>", wpt, latLong.lat, latLong.lng);
        }
        
        String nameInput = "<input name='WaypointName' type='text' size='6'>";
        String latInput="<input name='lat' type='text' size='6' value='%s'>";
        String longInput = "<input name='long' type='text' size='6' value='%s'>";
        String description="<input name='description' type='text' size='10'>";
        GeoPoint currentLoc = new GeoPoint((double)globals.Status.get("gpslat"), (double)globals.Status.get("gpslong"));
        String latString  = currentLoc.getLatString();
        String longString = currentLoc.getLongString();
        latInput  = String.format(latInput, latString);
        longInput = String.format(longInput, longString);
        String  addButton="<input type='submit' id='addWaypoint' value='addWaypoint' name='formName'>";
        String  markButton="<input type='submit' id='mark' value='mark' name='formName'>";
        
        String fromWpt = "<input name='fromWpt', id='fromWpt', type='text' size='6'>";
        String distanceInput = "<input name='distance' type='text' size='6'>";
        String bearingInput = "<input name='bearing' type='text' size='6'>";
        String projectName = "<input name='projectName' type='text' size='10'>";
        String projectButton="<input type='submit' id='projectWaypoint' value='projectWaypoint' name='formName'>";
        
        
        String activateWaypointList = "<select name='ActivateWaypoint'>";
        String selected = "";
        for (String waypoint : sortedWaypoints)
        {
            activateWaypointList += String.format("<option%s>%s</option>", selected, waypoint);
        }
        activateWaypointList += "</select>";
        String activateWaypoint = "<input type='submit' id='gotoWaypoint' value='gotoWaypoint' name='formName'>";
        
        html += "<br>";
        html += "<tr><td>Wpt Name</td><td>Lat</td><td>Lon</td><td>Description</td></tr>"; 
        html += String.format("<tr><td>%s</td><td>%s</td><td>%s</td><td>%s</td><td>%s</td><td>%s</td></tr>",
        		nameInput, latInput, longInput, description,addButton, markButton);
        html += "<tr></tr>";
        html += "<tr><td>From WP</td><td>Bearing</td><td>Distance</td><td>Projected Name<td></tr>";
        html += String.format("<tr><td>%s</td><td>%s</td><td>%s</td><td>%s</td><td>%s</td></tr>",
        		fromWpt, bearingInput, distanceInput, projectName, projectButton);
        
        html += "<tr><td>&nbsp</td></tr>";
        html += String.format("<tr><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td><td>%s</td><td>%s</td></tr>",
        		activateWaypointList, activateWaypoint);
        html += "</table>";
        
        String response = HTMLTemplate.replace("%waypoints", html);
        response = response.replace("%title", (String)globals.Config.get("title"));
        // self.requestHandler.wfile.write(response)
        return response;
	}
	
	/*
	 * Construct a waypoint given lat and long
	 */
	public String onAddWaypoint(HashMap<String, String> form, String hostnbame)
	{
		String name = form.get("WaypointName");
		String lat = form.get("lat").replace("+"," ");
		String lon = form.get("long").replace("+"," ");
		Waypoint waypoint = new Waypoint(name, lat, lon);
		globals.Waypoints.put(name, waypoint);
		
		// add this waypoint to any route int might be in
		addToRoutes(name, waypoint);
		
		return addWaypoint();
	}
	
	/*
	 * Waypoint projection... construct a waypoint given a range and bearing from another waypoint
	 */
	public String onProjectWaypoint(HashMap<String, String> form, String hostname)
	{
		System.out.println(form);
		String projectName = form.get("projectName");
		String fromWptName = form.get("fromWpt");
		Waypoint fromWpt = globals.Waypoints.get(fromWptName);
		if (fromWpt != null)
		{
		double bearing = Double.valueOf(form.get("bearing"));
			double distance = Double.valueOf(form.get("distance"));
				        
			GeoPoint fromGeo = new GeoPoint(fromWpt.getLat(), fromWpt.getLong());
			Waypoint newWaypoint = new Waypoint(projectName, fromGeo.pointFromRangeBearing(distance, bearing));
			globals.Waypoints.put(projectName, newWaypoint);
			
			// add this new waypoint to any routes it might be in
			addToRoutes(projectName, newWaypoint);
				        
			return "New waypoint " + projectName + " " + newWaypoint.getLat() + " " + newWaypoint.getLong();
		}
		else
		{
			return "Waypoint not found:" +  fromWptName;
		}
	}
	
	/*
	 * COnstruct a waypoint from the current position
	 */
	public String onMark(HashMap<String, String> form, String hostname)
	{
		String waypointName = form.get("WaypointName");
		GeoPoint point = new GeoPoint((double)globals.Status.get("gpslat"), (double)globals.Status.get("gpslong"));
		Waypoint waypoint = new Waypoint(waypointName, point);
		globals.Waypoints.put(waypointName,  waypoint);
		addToRoutes(waypointName, waypoint);
		
		return "Newwaypoint " + waypointName + " " + point.getLat() + " " + waypoint.getLong();
	}
	
	// Add this waypoint to any routes it may appear in
	public void addToRoutes(String waypointName, Waypoint waypoint) 
	{
		Set<String> routeNames = globals.Routes.keySet();
		for (String routeName : routeNames)
		{
			Route route = globals.Routes.get(routeName);
			route.addToRoute(waypointName, waypoint);		
		}
	}
}
