package mypackage;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.logging.Level;
import java.lang.Math;

/*
import mypackage.hhmmss;
import mypackage.Pair;
*/



public class Utils {
	
	public static double latToDecimal(String str)
	{
		double result = 0.0;
		
		try
		{
		    double hours = Double.valueOf(str.substring(0,2));
		    double minutes = Double.valueOf(str.substring(2));
		    result =  (hours < 0) ? hours - minutes/60.0 : hours + minutes/60.0;
		}
		catch(Exception e)
		{
			// poorly formatting value... return 0
		}
	    
	    return result;
	}

	
	public static double longToDecimal(String str)
	{
		double result = 0.0;
		
		try
		{
		    double hours = Double.valueOf(str.substring(0,3));
		    double minutes = Double.valueOf(str.substring(3));
		    result = (hours < 0) ? hours - minutes/60.0 : hours + minutes/60.0;
		}
		catch(Exception e)
		{
			// poorly formatted longitude, return 0
		}
		
		return result;
	}
	
	
	public static double angleFromHeading(double alpha, double beta)
	{
	    double  delta = alpha - beta;
	    if (delta < 0.0)
	    {
	        delta = 360.0 - delta;
	    }
	    if (delta > 180.0)
	    {
	        delta = 360.0 - delta;
	    }
	    return delta;
	}
	
	
	public static void runShellCommand(String xcmd)
	{
		try
		{
			String[] cmd = {"/bin/sh","-c", xcmd};
			Runtime r = Runtime.getRuntime();
			Process p = r.exec(cmd);
			int exitCode = p.waitFor();
			BufferedReader b = new BufferedReader(new InputStreamReader(p.getInputStream()));
			String line = "";
			
			while ((line = b.readLine()) != null) {
			  System.out.println(line);
			}
			System.out.println("OS Command: " + xcmd + " Exit code: " + exitCode);
			Globals.get_globals().logger.log(Level.INFO, "OS Command: " + xcmd);
			
			b.close();
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	
	
	
	// converts yymmdd or hhmmss to year, month, day
	public static hhmmss toXXYYZZ(String value)
	{
		
	   float xasFloat = Float.valueOf(value);
	   int x = (int)xasFloat;
	   int xx = (x / 10000);
	   int yy = (x % 10000 / 100);
	   int zz = (x % 100);
	   return new hhmmss(xx, yy, zz);
	}
	
	            		
	 public static void setDateTime(String date, String time)
	 {
		System.out.println(date + " " + time);
	    hhmmss aDate =  toXXYYZZ(date);
	    hhmmss aTime  = toXXYYZZ(time);
	    System.out.println(aDate);
	    System.out.println(aTime);
	    System.out.println("aDate " + aDate.hh + " " + aDate.mm + " " + aDate.ss);
	    String xdate = String.format("20%2d-%2d-%2d", aDate.ss, aDate.mm, aDate.hh);
	    xdate = xdate.replace(' ', '0');
	    String xtime = String.format("%2d:%2d:%2d", aTime.hh, aTime.mm, aTime.ss);
	    xtime = xtime.replace(' ','0');
	    System.out.println("xdate/xtime" + xdate + " " + xtime);
	            		   
	    String cmd = String.format("date --set='%s %s'", xdate, xtime);
	    runShellCommand(cmd);
	}
	

            		    		
            		    		
	// convert from a location hours and hundreths to hhmm.hundreds
	// return a string hh mm.xxx
	public static String fromLocation(double location, int precision)
	{
		double x = Math.abs(location);
	    double hours = Math.floor(x);
	    double minutes = (x - hours) * 60.0;
	    
	    String rc;
	    if (location < 0.0)
	    {
	    	rc = String.format("-%2.0f %4.2f", hours, minutes);
	    }
	    else
	    {
	    	rc = String.format("%2.0f %4.2f", hours, minutes);
	    }
	    
	    return rc;
	}
     
	
	public static String fromTime(String time)
	{
	    // print time
	    // pad on the left to 8 characters
	    // time = time.rjust(8, '0');
	    // print("Time", time)
	    String hours = time.substring(0,2);
	    // print "Hours", hours
	    String minutes = time.substring(2,4);
	    // print "Minutes", minutes
	    String seconds = time.substring(4);
	    // print "seconds", seconds
	    // rc =  ("%s %s %s") % (hours, minutes, seconds)
	    String rc = hours + " " + minutes + " " + seconds;
	    // print "From Time:", time, rc
	    return rc;
	}
	
	// convert a time in hours to a string
	public static String hoursToMinSec(double aTime)
	{
	    int hours = (int)aTime;
	    double  mins = (aTime - hours) * 60.0;
	    int minutes = (int)mins;
	    
	    double secs = (mins - minutes) * 60.0;
	    int seconds = (int)secs;
	    // System.out.println(String.format("atime %f mins %f minutes %d secs %f seconds %d", aTime, mins, minutes, secs, seconds));
	    return String.format("%d:%02d:%02d", hours, minutes, seconds);
	}
	
	public static ArrayList<String> sortWaypoints(HashMap<String, Waypoint> aMap)
	{
		// this may be a klunky way of getting the map sorted... but it works
		ArrayList<String> sortedKeys = new ArrayList<String>();
		for (String key : aMap.keySet())
		{
			sortedKeys.add(key);
		}
		Collections.sort(sortedKeys);
		return sortedKeys;
	}
	

	// convert headings < 0 or > 360
	public static double fixHeading(double heading)
	{
		if (heading >= 360.0)
		{
			return (heading - 360.0);
		}
		if (heading < 0.0)
		{
			return heading + 360.0;
		}
	    return heading;
	 }
	
	// Compute the time and distance to either the port tack or starboard tack layline
	//
	public static Pair<Double, Double> timeDistanceToLayline(double bearingToWaypoint, double distanceToWaypoint, double laylineAngle, 
			                                          double speed, String whichLayline)
	{
		double theta;
	    if (whichLayline == "stbd")
	    {
	        theta = laylineAngle - bearingToWaypoint;
	        // print("theta0", theta);
		}
	    else
	    {
	        theta = bearingToWaypoint - laylineAngle;
	        // print('theta0', theta)
	    }
	    if (theta < -180.0)
	    {
	        theta = theta + 360;
	    }
	    // print('theta', theta);
	    
	    double timeToLayline = 999.0;
	    double distanceToLayline = Math.sin(Math.toRadians(theta)) * distanceToWaypoint;
	    if (speed > .01)
	    {
	        timeToLayline = distanceToLayline / speed;
	    }
	        
	    return new Pair<Double, Double>(timeToLayline, distanceToLayline);
	}
	 
   /*
	public static String hoursToMinSec(int aTime)
	{
	    int hours = int(aTime);
	    int mins = aTime - hours;
	    double mins = mins * 60.0
	    int minutes = int(mins);
	    double secs = mins - minutes
	    int seconds = int(secs * 60.0);
	    return "%s:%s:%s" % (hours, minutes, seconds);
	}

	public static double[] timeDistanceToLayline(double bearingToWaypoint, double distanceToWaypoint, 
			double laylineAngle, double speed, String whichLayline)
	{
	    if whichLayline == "stbd":
	        double theta = laylineAngle - bearingToWaypoint;
	        // print("theta0", theta)
	    else:
	        theta = bearingToWaypoint - laylineAngle
	        // print('theta0', theta)
	    if (theta < -180.0)
	    {
	        theta = theta + 360;
	    }
	    // print('theta', theta)
	    
	        
	    double timeToLayline = 999.0;
	    double distanceToLayline = math.sin(math.toRadians(theta)) * distanceToWaypoint;
	    if (speed > .01)
	    {
	        timeToLayline = distanceToLayline / speed
	    }
	    return([timeToLayline, distanceToLayline]);
	}
	*/
}


                