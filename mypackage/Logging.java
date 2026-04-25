package mypackage;

import java.util.logging.Level;
import java.io.FileWriter;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Set;

public class Logging extends Thread {
	
	static Logging logging_instance = null;
	
	private Boolean logging = false;
	Globals globals = Globals.get_globals();
	
	private FileWriter file  = null;
	
	
	public void run()
	{
		System.out.println("Starting Logging");

		globals.logger.log(Level.INFO, "Starting Logging");
		int sleepTime = (int)globals.Config.get("logSleep");
		while(globals.Status.get("shutdown") == "False")
		{
			try
			{
				Thread.sleep(sleepTime);
			}
			catch (InterruptedException e)
			{
				return;
			}
			
			if (logging)
			{
				updateLoggingData(file);
			}
		}
		System.out.println("Stopping Logging");
		stopLogging();
	}
	
	public String startLogging()
	{
        if (file == null)
        {
        	try
        	{
	            // logger.info("Start GPS logging")
	        	String dateTime = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
	            String fn = globals.Config.get("name") + "-" + dateTime +  ".gpx";
	    
	            file = new FileWriter(fn);
	            System.out.println("Start logging file: " + fn);
	            globals.logger.log(Level.INFO, "Starting logging: " + fn);
	            
	            String header = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
	                     " <gpx creator=\"Wikiloc - http://www.wikiloc.com\" version=\"1.1\"" +
	            		 " xmlns=\"http://www.topografix.com/GPX/1/1\" xmlns:xsi\"http://www.w3.org/2001/XMLSchema-instance\"" +
	            		 " xsi:schemaLocation=\"http://www.topografix.com/GPX/1/1 http://www.topografix.com/GPX/1/1/gpx.xsd\">\n";
	            file.write(header);
	            
	            Set<String> keys = globals.Waypoints.keySet();
	            double elevation = (double)globals.Status.get("gpsaltitude");
	            for (String waypointname : keys)
	            {
					Waypoint wpt = (Waypoint)globals.Waypoints.get(waypointname);
					GeoPoint point = new GeoPoint(wpt.getLat(), wpt.getLong());
		            dateTime = dateTime.replace(" ","T");
	                String wptstr = String.format("<wpt lat=\"%10.6f\" lon=\"%9.6f\">\n", point.getLat(), point.getLon()) +
	                         String.format("  <ele>%6.2f</ele>\n",  elevation) +
	                         String.format("  <time>%s</time>\n",  dateTime) +
	                         String.format("  <name>%s</name>\n",  waypointname) +
	                         "</wpt>\n";
	                         
	                file.write(wptstr);
	            }
	                
	            String trailer = "<trk>\n" +
	                      "   <name>Example GPX Document</name>\n" +
	                      "   <trkseg>\n";
	            file.write(trailer);
	            logging = true;
	                         
	            return "Logging on";
        	}
        	catch(Exception e)
        	{
        		System.out.println(e);
        		return("Logging not started");
        	}
        }
        else
        {
            return "Already logging";
        }
	}

	public String stopLogging()
	{
        // logger.info("Stop GPS logging");
        if (file != null)
        {
            System.out.println("stop Logging");
            globals.logger.log(Level.INFO, "Stop logging");
            String entry = "   </trkseg>\n" +
                    "  </trk>\n" +
                    "</gpx>";
            
            try
            {
	            file.write(entry);
	            file.close();
            }
            catch(Exception e)
            {
            	System.out.println(e);
            }
            file = null;
            logging = false;
            return "Logging off";
        }
        else
        {
            return "Not logging";
        }
	}
	
	private void updateLoggingData(FileWriter file)
	{
	    if (file != null)
	    {
            String dateTime = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss").format(new Date());
            dateTime = dateTime.replace(" ","T");
            
	        String entry = String.format("     <trkpt lat=\"%10.6f\" lon=\"%9.6f\">\n", globals.Status.get("gpslat"), globals.Status.get("gpslong")) +
	                String.format("       <ele>%s</ele>\n", globals.Status.get("gpsaltitude")) +
	                String.format("       <time>%s</time>\n", dateTime) +
	                String.format("       <course>%s</course>\n" , globals.Status.get("gpsheading")) +
	                String.format("       <speed>%s</speed>\n", globals.Status.get("gpsspeed")) +
	                "     </trkpt>\n";
	        try
	        {
	        	file.write(entry);
	        }
	        catch(Exception e)
	        {
	        	System.out.println(e);
	        }
	    }
    }
	
	public static Logging get_logging()
	{	
		if (logging_instance == null)
		{
			logging_instance = new Logging();
		}
		return logging_instance;
	}
}

