package mypackage;

import java.util.HashMap;

public class NmeaParser
{
	private static HashMap<String, String[]> valuesBySentenceType;
		   
	public NmeaParser()
	{		
		valuesBySentenceType = new HashMap<String, String[]>();
		valuesBySentenceType.put("$GPGGA", 
				new String[]{"Data Fix", "time", "lat", "latns", "long", "longew", "GPSQuality", "satelites", "hdop", "altitude"});
		valuesBySentenceType.put("$GNGGA",
				new String[]{"Data Fix", "time", "lat", "latns", "long", "longew", "GPSQuality", "satelites", "hdop", "altitude"});
		valuesBySentenceType.put("$GPGLL",
				new String[]{"Geographic Position", "lat", "latns", "long", "longew", "time", "status"});
		valuesBySentenceType.put("$GPBOD",
				new String[]{"Bearing Origin to Destination", "bearingtrue", "t", "bearingmag", "m"});
		valuesBySentenceType.put("$GPBWC",
				new String[] {"Bearing and distance to waypoint", "time", "wptlat", "latns", "wptlong", "longew", "bearingtrue", "t","bearingmag","m", "distance", "n"});
		valuesBySentenceType.put("$GPVTG",
				new String[]{"Track Made Good", "headingtrue", "t", "headingmag", "m", "speedkts", "n", "speedkilo", "k"});
		valuesBySentenceType.put("$GPHDT",
				new String[]{"Heading True", "heading"});
		valuesBySentenceType.put("$GPZDA",
				new String[]{"Date and Time", "time", "day", "month", "year", "zone", "zone minutes"});
		valuesBySentenceType.put("$GPRMC",
				new String[]{"Recommended Minimum Sequence C", "time", "Status", "lat", "latns", "long", "longew", "speed", "headingtrue", "date","magvariation"});
		valuesBySentenceType.put("$GPRMB",
				new String[]{"Recommended Minimum sequence B", "status", "xte", "LR", "owaypoint", "dwaypoint", "range", "bearing", "vmg", "arrived"});
		valuesBySentenceType.put("$PGRMZ", 
				new String[]{"Altitude", "altitude", "unit", "dimension"});
		valuesBySentenceType.put("$GPGSA",
				new String[]{"Active Sattelites", "Mode1","Mode2","Id1","ID2","ID3","ID4"});
		valuesBySentenceType.put("$GPGSV",
				new String[]{"Satellites In View", "TotalMessages", "MessageNumber", "SattelitesInView", "SVPrn", "ElevationDegrees", "AzimuthDegrees", "SNR"});
		valuesBySentenceType.put("$GNRMC",
				new String[]{"Recommended Minimum Sequence C", "time", "Status", "lat", "latns", "long", "longew", "speed", "headingtrue", "date","magvariation","vardirection"});
		valuesBySentenceType.put("$GNVTG",
				new String[]{"Track Made Good", "headingtrue", "t", "headingmag", "m", "speedkts", "n", "speedkilo", "k"});
		valuesBySentenceType.put("$GLGSA",
				new String[]{"Active Sattelites", "Mode1","Mode2","Id1","ID2","ID3","ID4"});
		valuesBySentenceType.put("$GLGSV",
				new String[]{"Satellites In View", "TotalMessages", "MessageNumber", "SattelitesInView", "SVPrn", "ElevationDegrees", "AzimuthDegrees", "SNR"});
	}
	
	public static HashMap<String, String> parse(String input)
	{
		HashMap<String, String> results = null;
		
		String[] tokens = input.split(",");
		String type = tokens[0];
		if (valuesBySentenceType.containsKey(type))
		{
			String[] values = valuesBySentenceType.get(type);
			if (values != null)
			{
				results = new HashMap<String, String>();
				results.put("type", type);
				results.put("description", values[0]);
				try
				{
					for (int i = 1; i < values.length; i++)
					{
						results.put(values[i], tokens[i]);
					}
					return results;
				}
				catch(Exception e)
				{
					// System.out.println("Caught NMEAParser Exception" + e.toString());
					// If GPS isn't connected, this error is expected
				}
			}
		}
		else
		{
			System.out.println(type + " Not in map");
		}
		return results;
	}
}