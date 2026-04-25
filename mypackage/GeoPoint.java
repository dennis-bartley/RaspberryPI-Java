package mypackage;

import java.lang.Math;
import mypackage.Utils;

public class GeoPoint {
	
	public double lat;
	public double lon;
	public double range;
	public double bearing;
	
	public GeoPoint()
	{
	}
	
	public GeoPoint(double latitude, double longitude)
	{
		this.lat = latitude;
		this.lon = longitude;
	}
	
	public GeoPoint(String latitude, String longitude)
	{
		this.lat = Utils.latToDecimal(latitude);
		this.lon = Utils.longToDecimal(longitude);
	}
	
	public GeoPoint setLocation(double latitude, double longitude)
	{
		this.lat = latitude;
		this.lon = longitude;
		return this;
	}
	
	public GeoPoint  setLocation(String latitude, String longitude)
	{
		this.lat = Utils.latToDecimal(latitude);
		this.lon = Utils.longToDecimal(longitude);
		return this;
	}
	
	public double getLat()
	{
		return lat;
	}
	
	public double getLon()
	{
		return lon;
	}
	
	public String getLatString()
	{
		return Utils.fromLocation(lat, 3);
	}
	
	public String getLongString()
	{
		return Utils.fromLocation(lon, 3);
	}
	
    public double distanceToPoint(GeoPoint wpt)
    {
    	// Radius of the earth at 39 N in nautical miles
    	double R = 3440.0;
        double wptLong = wpt.lon;
        double selfLong = this.lon;
        /*
        if wptLong >= 0:
            print("*** wpt long > 0", wptLong)
            wptLong = -wptLong
        if selfLong >= 0:
            print("*** self long > 0", selfLong)
            selfLong = -selfLong
        */
        
        double dlat = Math.toRadians(this.lat - wpt.lat);
        double dlon = Math.toRadians(selfLong - wptLong);
        
        double a = Math.pow((Math.sin(dlat/2.0)), 2) + Math.cos(Math.toRadians(this.lat)) * Math.cos(Math.toRadians(wpt.lat)) * Math.pow( Math.sin(dlon/2.0), 2);
        double c = 2.0 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        double distance =  R * c;
        return distance;
    }
    
    public double bearingToPoint(GeoPoint wpt)
    {
        double lat1 = Math.toRadians(this.lat);
        double lat2 = Math.toRadians(wpt.lat);
        double long1 = Math.toRadians(this.lon);
        double long2 = Math.toRadians(wpt.lon);
        double dlat = lat2 - lat2;
        double dlong = long2 - long1;
        // print "lat1 %r lat2 %r long1 %r long2 %r dlat %r dlong %r" % (lat1, lat2, long1, long2, dlat, dlong)
        
        double y = Math.sin(dlong) * Math.cos(lat2);
        Double x = Math.cos(lat1) * Math.sin(lat2) - Math.sin(lat1) * Math.cos(lat2) * Math.cos(dlong);
        double bearing = Math.toDegrees( Math.atan2(y, x));
        return (bearing < 0.0) ? bearing + 360.0 : bearing;
    }
    
    public GeoPoint pointFromRangeBearing(double range, double bearing)
    {
    	//  Radius of the earth at 39 N in nautical miles
    	double R = 3440.0;
    
        double lat1 = Math.toRadians(lat);
        double long1 = Math.toRadians(lon);
        
        double lat2 = Math.asin(Math.sin(lat1) * Math.cos(range/R) + Math.cos(lat1) * Math.sin(range/R) * Math.cos(bearing));
        double long2 = long1 + Math.atan2( Math.sin(bearing)*Math.sin(range/R) * Math.cos(lat1), 	                           Math.cos(range/R) - Math.sin(lat1)*Math.sin(lat2));
        
        GeoPoint rc = new GeoPoint(Math.toDegrees(lat2), Math.toDegrees(long2));
        return rc;
    }
}
