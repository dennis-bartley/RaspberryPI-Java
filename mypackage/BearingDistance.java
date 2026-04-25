package mypackage;

public class BearingDistance {
	
	private GeoPoint fromPoint;
	private GeoPoint toPoint;
	
	public BearingDistance(String fromWpt, String toWpt)
	{
		Globals globals = Globals.get_globals();
		try
		{
			this.fromPoint = globals.Waypoints.get(fromWpt).toGeoPoint();
			this.toPoint = globals.Waypoints.get(toWpt).toGeoPoint();
		}
		catch (Exception e)
		{
			fromPoint = null;
			toPoint = null;
		}
	}
	
	public double getBearing()
	{
		if ((fromPoint == null) | (toPoint == null))
		{
			return 0.0;
		}
		return this.fromPoint.bearingToPoint(this.toPoint);
	}
	
	public double getDistance()
	{
		if ((fromPoint == null) | (toPoint == null))
		{
			return 0.0;
		}
		return this.fromPoint.distanceToPoint(this.toPoint);
	}

}
