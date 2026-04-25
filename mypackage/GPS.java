package mypackage;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.logging.Level;


public class GPS extends Thread
{
	private BufferedReader reader;
	private boolean continueReading = true;
	private concreteGPS abstractGPS;
	private Globals globals;
	
	public GPS()
	{
		globals = Globals.get_globals();
	}
	
	public void initGPS()
	{
		try
		{
			this.reader = new BufferedReader(new FileReader("gps.txt"));
			abstractGPS = new concreteGPS("/dev/ttyUSB0");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	
	
	public void run()
	{
		globals.logger.log(Level.INFO, "Starting GPS");
		this.initGPS();
		int sleep = (int)globals.Config.get("navsleep");
		NmeaParser parser = new NmeaParser();
		
		while (globals.Status.get("shutdown") == "False")
		{
			
			String sentence = this.readGPS();
			// System.out.println(sentence);
			if (sentence == null | sentence == " ")
			{
				break;
			}
			
			HashMap<String, String> sen = NmeaParser.parse(sentence);
			if (sen != null)
			{
				this.processSentence(sen);
			}			
		}
		System.out.println("Stoping GPS");
	}
	
	public void processSentence(HashMap<String, String> sentence)
	{
		String type = sentence.get("type");
		String lat;
		String lon;
		String time;
		String speed;
		String heading;
		String date;
		String quality;
		String hdop;
		String satelites;
		String altitude;
		String headingt;
		String headingm;
		String sentenceStatus;
		
		try
		{
			switch(type) 
			{
			// Recommended Minimum C 
			case "$GPRMC":
			case "$GNRMC":
					sentenceStatus = sentence.get("Status");
					if (sentenceStatus.contains("A"))
					{
						lat = sentence.get("lat");
						lon = sentence.get("long");
						time = sentence.get("time");
						date = sentence.get("date");
						speed = sentence.get("speed");
						heading = sentence.get("headingtrue");
						
				        globals.Status.put("gpstime", this.GMTtoLocal(time));
				        globals.Status.put("gpstimeutc", time);
				        globals.Status.put("date", date);
				        globals.Status.put("gpsheading", Double.valueOf(heading));
				        globals.Status.put("gpsspeed", Double.valueOf(speed)
				        		);
				        globals.GpsSpeeds.add(Double.valueOf(speed));
				        		
				        double latitude = Utils.latToDecimal(lat);
				        double longitude = -Utils.longToDecimal(lon);
				        
				        globals.Status.put("gpslat", latitude);
				        globals.Status.put("gpslong", longitude);
						
				        // Globals.STATUS['gpsdate'], Globals.STATUS['gpstime'])
				        
				        // updateWaypointInfo(lat, lng)
				        
				        if ((boolean)globals.Status.get("gpsFirstFix"))
				        {
				        	System.out.println(sentence);
				        	Utils.setDateTime(date, (String)globals.Status.get("gpstime"));
				        	globals.Status.put("gpsFirstFix",  false);
				        }
					}
			        
			        break;
			       
			    // Data fix
			    case "$GPGGA":
			    case "$GNGGA":
					lat = sentence.get("lat");
					lon = sentence.get("long");
					time = sentence.get("time");
					quality = sentence.get("GPSQuality");
					satelites = sentence.get("satelites");
					hdop = sentence.get("hdop");
					altitude = sentence.get("altitude");
					
					try 
					{
						globals.Status.put("gpsaltitude", Double.valueOf(altitude));
						globals.Status.put("gpshdop", Double.valueOf(hdop));
						globals.Status.put("gpsquality", Integer.valueOf(quality));
						globals.Status.put("gpssatelites", Integer.valueOf(satelites));
					}
					catch(Exception e)
					{
						return;
					}
					break;
					
				// Track made good	
			    case "$GPVTG":
				case "$GNVTG":
			    	headingt = sentence.get("headingtrue");
			    	headingm = sentence.get("headngmag");
			    	speed = sentence.get("speedkts");
			    	
			    	globals.Status.put("gpsspeed", Double.valueOf(speed));
			    	globals.Status.put("gpsheading",  Double.valueOf(headingt));
			    	
			    // ignore all others
				default:
					break;
			}
		}
		
		catch(Exception e)
		{
			System.out.println( "GPS caught: " + e);
			e.printStackTrace();
		}
		
	}

	private String GMTtoLocal(String gmt) {
		double time = Double.valueOf(gmt);
		double local = time + (int)globals.Config.get("timezone")*10000;
		if (local < 0)
		{
			local = 240000.9 + local;
		}
		return String.valueOf(local);
	};
	

	private String readGPS() 
	{
		try
		{
			//Thread.sleep(1000);
			// For now, we're reading from a file
			// String str = this.reader.readLine();
			String str = this.abstractGPS.readLine();
			// System.out.println(str);
			return str;
		}
		catch(Exception e)
		{
			return null;
		}
	}	
}
