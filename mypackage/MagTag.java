package mypackage;

import java.util.HashMap;

import mypackage.Utils;

public class MagTag {
	
	Globals globals;
	HashMap<String, Object> status;
	
	public MagTag()
	{
		globals = Globals.get_globals();
		status =  globals.Status;
	}
	

	
	public String getMagTagData(String id)
	{
		if (id == null) id = "0";
		switch(id)
		{
		case "0":
			// Range bearing
			return rangeBearing();
			
		case "1":
			// Lat/lon
			return latLon();
			
		case "2":
			// speed/heading
			return speedHeading();
			
		case "3":
			// headings
			return headings();
			
		case "4":
			// Compass
			return compassHeel();
			
		case "5":
			// time to mark
			return timeToMark();
			
		case "6":
			// Laylines
			return laylines();
			
		case "7":
			// anemometer
			return anemometer();
			
		case "8":
			// headings
			return upwindHeadings();
			
		case "9":
			// Starboard/port upwind
			return upwindHeadings();
			
		default:
			return "Not|Defined|yet";
		}
	}
	
	public String rangeBearing()
	{
		try
		{
			double time = 0.0;
			double speed = (double)status.get("gpsspeed");
			double distance = (double)status.get("gpsdistancetomark");

			if (speed > 0.0)
			{
				time = (distance/speed) * 60.0;
			}
		
		return String.format("Range/Bearing to %s|%4.2fnm %4.2fkt|%03.0f %3.0fm %dQ", 
				status.get("waypointName"),
				distance, speed,
				status.get("gpsbearingtomark"), status.get("boatheading"), status.get("gpsquality"));
		}
		catch(Exception e)
		{
			System.out.println(e);
			return "bad";
		}
	}
		
	public String latLon()
	{
	    return String.format("Latitude/Longitude| %s lt|%s ln",
	    	    Utils.fromLocation((double)status.get("gpslat"), 2), 
	            Utils.fromLocation((double)status.get("gpslong"), 2));

	}
	
	public String speedHeading()
	{
		/*return String.format("GPS Speed/Heading|%4.2f kts|%3.0fd %s",
				this.status.get("gpsspeed"),
				this.status.get("gpsheading"),
				this.status.get("gpstime"));
				*/
		/* return the mean speed and heading */
		float speed = this.globals.GpsSpeeds.mean();
		float heading = this.globals.Headings.mean();
		
		return String.format("GPS Speed/Heading|%4.2f kts|%3.0fd %s",
				this.globals.GpsSpeeds.mean(),
				this.globals.Headings.mean(),
				this.status.get("gpstime"));
	}
	
	public String headings()
	{
		String result;
		result = String.format("     Upwind downwind|stbd %3.0f|port %3.0f",
				globals.Status.get("upwindstarboardheading"),
				globals.Status.get("upwindportheading"));
		return result;
	}
	
	public String compassHeel()
	{
		String result = " Compass|Heel|Pitch";
		try
		{
	    result = String.format("Compass/heel/pitch|%3.0f deg|%2dH %2dP",
	    		this.status.get("boatheading"),
	    		this.status.get("heelangle"),
	    		this.status.get("pitch"));
		}
		catch(Exception e)
		{
			Console.println("Caught " + e);
		}
	    return result;
	}
	
	public String timeToMark()
	{
	    double distance = (double)this.status.get("gpsdistancetomark");
	    double speed = (double)this.status.get("gpsspeed");
	    double timeToMark = speed > 0.0 ? distance/speed : 24.0;
	    String aTime = Utils.hoursToMinSec(timeToMark);
	    return String.format("time/distance to %s|%s|%3.1f nm %3.1f kts",
	    		this.status.get("waypointName"),
	    		aTime,
	    		distance,
	    		speed);
	}
	
	public String anemometer()
	{
		 return String.format("Wind bat %2.0f  Angle Speed|App  %3.0f %3.1f|True %3.0f %3.1f",
				 this.status.get("batteryStatus"),
				 this.status.get("awa"), this.status.get("aws"),
				 this.status.get("twa"), this.status.get("tws"));
				 
	}
	
	public String laylines()
	{
		if ((String)this.status.get("navigating") == "False")
		{
			return "Time to laylne|not navigating| ";
		}
		
		double starboardHeading = (double)this.status.get("upwindstarboardheading");
		double portHeading = (double)this.status.get("upwindportheading");
		
		if ((starboardHeading == -1.0) | (portHeading == -1.0))
		{
			return "Time to layline|port/starboard|not set";
		}
		double bearing = (double)this.status.get("gpsbearingtomark");
		double distance = (double)this.status.get("gpsdistancetomark");
		double speed = (double)this.status.get("gpsspeed");
		
		Pair<Double, Double> starboardLayline = Utils.timeDistanceToLayline(bearing, distance, portHeading, 
                													  speed, "stbd");
		
		Pair<Double, Double> portLayline = Utils.timeDistanceToLayline(bearing, distance, starboardHeading, 
				  												 speed, "port");
		
		String timeToPortLayline = Utils.hoursToMinSec(portLayline.getKey());
		String timeToStarboardLayline = Utils.hoursToMinSec(starboardLayline.getKey());
		
		return String.format("time to laylne|Port %s|stbd %s", timeToPortLayline, timeToStarboardLayline);
	}
	
	public String upwindHeadings()
	{
		return String.format("Upwind headings now: %3.0f|Port %3.0f|Stbd %3.0f",
				this.status.get("boatheading"),
				this.status.get("upwindportheading"),
				this.status.get("upwindstarboardheading"));
	}
}
