package mypackage;
import java.util.logging.Level;


public class Navigator extends Thread
{
	private double range;
	private double bearing;
	private double markDelta;
	private GeoPoint aGeoPoint = new GeoPoint();
	private Globals globals;
	
	public void Naviator()
	{
		globals = Globals.get_globals();
	}
	
	public void run()
	{
		System.out.println("Starting Navigator");
		Globals globals = Globals.get_globals();

		globals.logger.log(Level.INFO, "Starting Navigator");
		int iteration = 0;
		while(globals.Status.get("shutdown") == "False")
		{
			iteration += 1;
			try
			{
				Thread.sleep((int)globals.Config.get("navsleep"));
			}
			catch (InterruptedException e)
			{
				return;
			}
			
			updateNavData();
		}
		System.out.println("Stopping Navigator");
	}
	
	public void updateNavData() 
	{
		Globals globals = Globals.get_globals();
		
		double heading;
		heading = ((int)globals.Config.get("usecompassheading") == 1) ? (double)globals.Status.get("compassTrue") : 
			                                                            (double)globals.Status.get("gpsheading");
		globals.Status.put("boatheading", heading);
		globals.Headings.add(heading);
		if (globals.Status.get("navigating") == "False") return;
		
		Boolean onRoute = false;
		
		markDelta = (double)globals.Config.get("markdelta");
		int leg = -1;
		
		String routeName = (String)globals.Status.get("navRoute");
		
		Route route = globals.Routes.get(routeName);
		onRoute = route != null;
		
		GeoPoint toWaypoint = null;
		Waypoint wpt = (Waypoint)globals.Status.get("waypoint");
		if (wpt != null)
		{
			toWaypoint = wpt.toGeoPoint();
		}
		if (onRoute)
		{
			leg = (int)globals.Status.get("navLeg");
			toWaypoint = route.getGeoPoint(leg);
			if (toWaypoint == null)
			{
				return;
			}
		}
		
		
		// avoid making a new GeoPoint each time
		GeoPoint fromWaypoint = this.aGeoPoint.setLocation((Double)globals.Status.get("gpslat"), (Double)globals.Status.get("gpslong"));
		
		double distance = fromWaypoint.distanceToPoint(toWaypoint);
		double bearing = fromWaypoint.bearingToPoint(toWaypoint);
		globals.Status.put("gpsdistancetomark", distance);
		globals.Status.put("gpsbearingtomark", bearing);

		if (onRoute && distance <= markDelta)
		{
			// to next leg
			int nextLeg = leg + 1;
			if (nextLeg < route.routeLength)
			{
				String[] waypointNames = route.waypointNames;
				String newWaypointName = waypointNames[nextLeg];
				Waypoint newWaypoint = (Waypoint)globals.Waypoints.get(newWaypointName);
				globals.Status.put("waypointName",  newWaypointName);
				globals.Status.put("Waypoint", newWaypoint);
				globals.Status.put("navLeg", nextLeg);
				globals.logger.log(Level.INFO, "Rounded mark " + waypointNames[leg] +"  going to " + newWaypointName);
			}
			else
			{
				System.out.println("Finished route");
				globals.logger.log(Level.INFO, "Finished Route");
				globals.Status.put("navigating", "False");
			}
		}
	}	
}
