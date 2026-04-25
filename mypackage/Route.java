package mypackage;
import java.util.HashMap;

public class Route
{
	public String name;
	public String description;
	public String[] waypointNames;
	public GeoPoint[] geopoints;
	public int routeLength;
	
	public Route(String name, String description, String[] wptNames, HashMap<String, Waypoint>waypoints)
	{
		this.name = name;
		this.description = description;
		this.waypointNames = wptNames;
		this.routeLength = wptNames.length;
		this.geopoints = new GeoPoint[this.routeLength];
		String waypointName = "";
		for (int i = 0; i < this.routeLength; i++)
		{
			waypointName = waypointNames[i];
			Waypoint waypoint = waypoints.get(waypointNames[i]);
			// If the waypoint is defined, construct a geoPoint
			if (waypoint != null)
			{
				this.geopoints[i] = new GeoPoint(waypoint.lat, waypoint.lng);
			}
			else
			{
				// The waypoint isn't yet defined. Hopefully it will be by the time this route is used
				System.out.println("Cant find waypoint " + waypointName + " Route " + name);
				this.geopoints[i] = null;
			}
		}
	}
	
	public boolean updateRoute()
	{
		Globals globals = Globals.get_globals();
		for (int i = 0; i < this.routeLength; i++)
		{
			Waypoint waypoint = globals.Waypoints.get(this.waypointNames[i]);
			if (waypoint != null)
			{
				this.geopoints[i] = new GeoPoint(waypoint.lat, waypoint.lng);
			}
		}
		return true;
	}
	
	public boolean addToRoute(String waypointName, Waypoint waypoing)
	{
		return false;
	}
	
	public String getName()
	{
		return name;
	}
	
	public String getDescription()
	{
		return description;
	}
	
	/*
	 * Return a GeoPoint for a given waypoint
	 * ... if the waypoint didn't exist at the time the route was constructed
	 *     Add it now.
	 */
	public GeoPoint getGeoPoint(int leg)
	{
		if (this.geopoints[leg] == null)
		{
			// the waypoint wasn't defined when this route was constructed... 
			// See if it now exists, and add the geopoint
			Globals globals = Globals.get_globals();
			String waypointName = waypointNames[leg];
			if (globals.Waypoints.containsKey(waypointName))
			{
				Waypoint waypoint = globals.Waypoints.get(waypointName);
				GeoPoint point = new GeoPoint(waypoint.getLat(), waypoint.getLong());
				geopoints[leg] = point;
			}
			else
			{
				// The waypoint doesn't exist... ooops
				return null;
			}
		}
		
		return this.geopoints[leg];
	}
	
	int getLength()
	{
		return routeLength;
	}
	
	String[] getWaypoints()
	{
		return this.waypointNames;
	}
	
	String getWaypoint(int leg)
	{
		return this.waypointNames[leg];
	}	
}