package mypackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;

public class Course 
{
// Given a course. display the heading distance, and wind angles

	double [] wind = { 50,80, 100, 120, 160, 181 };
	String [] pointOfSail = {"beat", "jib reach", "close reach" ,"reach", "broad reach", "run"};

	String HTMLTemplate = "";
	Globals globals;

  public Course()
  {
	  this.globals = globals.get_globals();
 
      try
      {
          File file = new File("Course.html");
          FileReader fr = new FileReader(file);
          BufferedReader br = new BufferedReader(fr);
          String line;
          while ((line = br.readLine()) != null)
          {
          	this.HTMLTemplate += line;
          }
          br.close();
      }
      catch(Exception e)
      {
      	System.out.println(e);
          HTMLTemplate = "<br>Welcome to PlanxtyPI 1<br>";
       }
  }
            
   public String getState(double angle)
   {
	    angle = Math.abs(angle);

        for (int i = 0; i < this.wind.length; i++)
        {
            if (angle < this.wind[i])
            {
                return pointOfSail[i];
            }
        }
        return "???";
   }
        
    // find the point of sail given the apparent wind angle
    public String getStatus(double angle)
    {
    	String tack;
    	
        if (angle >= 0.0)
        {
            tack = "stbd";
        }
        else
        {
            tack = "port";
        }   
        String pointOfSail = getState(angle);
        return String.format("%s tack %s", tack, pointOfSail);
    }
            
    public String displayCourse()
    {
        return displayIt("BC1", 0);
    }
        
    public String displayIt(String course, int trueWind)
    {
        
        String result = "";
        String message = "";
        
        course = course.toUpperCase();
        if (!globals.Routes.containsKey(course))
        {
            message = String.format("%s is not a valid course,", course);
        }
            
        if ((trueWind < 0) || (trueWind > 360))
        {
            message = message + " True wind must be between 0 and 360";
        }
            
        if (message != "")
        {
        	result = HTMLTemplate.replace("%course", message);
            result = result.replace("%id", course);
            result = result.replace("%trueWind", String.valueOf(trueWind));
            return result;
        }
            
        Route route = globals.Routes.get(course);
        String[] waypoints = route.getWaypoints();
        String label = route.getName();
        
        String html = "";
        double totalDistance = 0.0;
        
        for (int i=0; i < waypoints.length-1; i++)
        {
            String fromWaypointName = waypoints[i];
            String toWaypointName = waypoints[i+1];
            GeoPoint fromPt = route.getGeoPoint(i);
            GeoPoint toPt = route.getGeoPoint(i + 1);
            System.out.println("From " + fromWaypointName + " to " + toWaypointName);
          
            double distance = fromPt.distanceToPoint(toPt);
            double bearing = fromPt.bearingToPoint(toPt);
            double windAngle = trueWind - bearing;
            if (windAngle < 0.0)
            {
                 windAngle = windAngle + 360.0;
            }
            
            if (windAngle > 180.0)
            {
                windAngle = windAngle - 360.0;
            }
                
            String status = getStatus(windAngle);
            totalDistance = totalDistance + distance;
                
            //System.out.println(fromWaypointName, toWaypointName, distance, bearing, windAngle, status);
            html += String.format("<tr><td>%s</td><td>%s</td>", fromWaypointName, toWaypointName);
            html += String.format("<td align='center'>%5.2f</td><td align='center'>%3.0f</td><td align='center'>%3.0f</td><td>%s</td></tr>",
            					   distance, bearing, windAngle, status);
        }
            
        result = HTMLTemplate.replace("%course", html);
        result = result.replace("%title", (String)globals.Config.get("title"));
        result = result.replace("%id", course);
        result = result.replace("%trueWind", String.valueOf(trueWind));
        result = result.replace("%totalDistance", String.format("%5.2f", totalDistance));
        result = result.replace( "%label", label);
        return result;
    }
    
   public String displayCoursePost(HashMap<String, String> form, String hostName)
   {
        String courseID = "S1";
        if (form.containsKey("courseID"))
        {
            courseID = form.get("courseID");
        }
        
        String trueWind = "0";
        if (form.containsKey("wind"))
        {
            trueWind = form.get("wind");
        }
            
        String html = displayIt(courseID, Integer.valueOf(trueWind));
    
        return html;
   }
}
        