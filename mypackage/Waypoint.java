package mypackage;

import mypackage.GeoPoint;

public class Waypoint
{
	public String name;
	public String lat;
	public String lng;
	public String description;
	
	public Waypoint(String name, String lat, String lng)
	{
		this.name = name;
		this.lat = lat;
		this.lng = lng;
		this.description = "";
	}
	
	public Waypoint(String name, String lat, String lng, String desc)
	{
		this.name = name;
		this.lat = lat;
		this.lng = lng;
		this.description = desc;
	}
	
	public Waypoint(String name, GeoPoint point)
	{
		this.name = name;
		this.lat = point.getLatString();
		this.lng = point.getLongString();
	}
	
	public GeoPoint toGeoPoint()
	{
		return new GeoPoint(this.lat, this.lng);
	}
	
	public String getLat()
	{
		return lat;
	}
	
	public String getLong()
	{
		return lng;
	}
	
	public String getName()
	{
		return this.name;
	}
	
}