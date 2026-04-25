package mypackage;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.io.BufferedReader;

import mypackage.Utils;

public class DisplayRoutes {
	
	private String HTMLTemplate;
	private Globals globals = null;
	
	public DisplayRoutes()
	{
		HTMLTemplate = "";
        try
        {
        	globals = Globals.get_globals();
            File file = new File("gpsstatus.html");
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null)
            {
            	HTMLTemplate += line;
            }
        }
        catch(Exception e)
        {
        	System.out.println(e);
        	System.out.println("Cant find file");
            HTMLTemplate = "<br>Welcome to PlanxtyPI 1<br>";
         }
	}
	
	public String showRoutes()
	{
		String html = this.HTMLTemplate;
		try {
		
		String latitude = Utils.fromLocation((Double)globals.Status.get("gpslat"), 3);
		String longitude = Utils.fromLocation((Double)globals.Status.get("gpslong"), 3);
		String speed = Double.toString((Double)globals.Status.get("gpsspeed"));
		String course = Double.toString((Double)globals.Status.get("gpsheading"));
		String distance = String.format("%4.2f", (Double)globals.Status.get("gpsdistancetomark"));
		String bearing = String.format("%03.0f", (Double)globals.Status.get("gpsbearingtomark"));
		String activeRoute = (String)globals.Status.get("navRoute");
		String markName = (String)globals.Status.get("waypointName");
		if (markName == null)
		{
			markName = "None";
		}
		
		if (activeRoute == null)
		{
			activeRoute = "None";
		}
		
		html = html.replace("%latitude", latitude);
		html = html.replace("%longitude", longitude);
		html = html.replace("%gpsspeed", speed);
		html = html.replace("%gpsheading", course);
		html = html.replace("%distanceToMark", distance);
		html = html.replace("%bearingToMark", bearing);
		html = html.replace("%aroute", activeRoute);
		html = html.replace("%title", (String)globals.Config.get("title"));
		        
		// this may be a klunky way of getting the map sorted... but it works
		ArrayList<String> sortedKeys = new ArrayList<String>();
		for (String key : globals.Routes.keySet())
		{
			sortedKeys.add(key);
		}
		Collections.sort(sortedKeys);
		
        String routesString = "\n<table>\n";
        for ( String routeName :  sortedKeys) 
        {
        	Route route = (Route)globals.Routes.get(routeName);
            String waypoints = compose(route.waypointNames);
            routesString += "<tr> <td> " + routeName + " </td> <td> " + waypoints + " </td> <td>" + route.getDescription() + "</td></tr>\n" ;  
        }
        routesString += "</table>";
        
        String activateList;
        String selected = "";
        activateList = "<select name='ActivateRoute'>";
        for (String routeName : sortedKeys)
        {
            if (routeName == activeRoute)
            {
                selected = " selected";
            }
            else
            {
            	selected = "";
            }
            activateList += String.format("<option%s>%s</option>", selected, routeName);
        }
        activateList += "</select>";
        
		ArrayList<String> sortedWaypoints = new ArrayList<String>();
		for (String key : globals.Waypoints.keySet())
		{
			sortedWaypoints.add(key);
		}
		Collections.sort(sortedWaypoints);
        
        String waypointList;
        waypointList = "<select name='Waypoint'>";
        for (String waypointName : sortedWaypoints)
        {
        	selected = "";
        	waypointList += String.format("<option%s>%s</option>",  selected, waypointName);
        }
        waypointList += "</select>";
        
        
        // Construct a table of bearing/distance between waypoints for the active route
        String bearingDistance = "";
        if (activeRoute != "None")
        {
            bearingDistance =  "<table><tr><th>waypoints</th><th>Bearing</th><th>Distance</th></tr>";
            
            Route route = globals.Routes.get(activeRoute);
            String[] waypoints = route.getWaypoints();
            
            for (int index = 0; index < waypoints.length - 1; index++)
            {
                BearingDistance brgDst= new BearingDistance(waypoints[index], waypoints[index + 1]);
                double aBearing = brgDst.getBearing();
                double aDistance = brgDst.getDistance();
                
                bearingDistance += String.format("<tr><td>%s -> %s</td><td><center>%03.0f</center></td><td><center>%4.2f</center></td></tr>",
                		waypoints[index], waypoints[index+1], aBearing, aDistance);
            }
            bearingDistance += "<table><br>";
        }
        
        html = html.replace("%mark", markName);
        html = html.replace("%routes", routesString);
        html = html.replace("%activate", activateList);
        html = html.replace("%bearingDistance",bearingDistance);
        html = html.replace("%waypoints", waypointList);
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
		
		
		return html;
	}
    
    // take a String array and return a comma separated string with all elements
    public static String compose(String[] strs)
    {
    	String rc = "";
    	
    	rc = strs[0];
    	for (int i = 1 ; i < strs.length; i++)
    	{
    		rc = rc + ", " + strs[i];
    	}

    	
    	return rc;
    }
    	
}
