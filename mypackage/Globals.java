/*
 * Version 2.0.0 
 * 	Use Java so that threads are indeed run concurrently
 * Version 2.0.1
 * 	update html titles with version number
 * Version 2.0.2
 * 	Automatically set OS date/time from GPX on first fix
 * Version 2.0.3
 *  Fixes for errors in Magtag, Routes
 * Version 2.0.4 
 *  Add setConfig, various fixes to catch errors 
 * Version 2.0.5
 *  Add speed and time to waypoint to MagTag 
 * Version 2.0.6
 *  Add set stbd/port upwind
 */
package mypackage;

import java.util.HashMap;

import mypackage.Waypoint;
import mypackage.Route;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Globals
{
	private static Globals global_instance = null;
	
	public HashMap<String, Waypoint> Waypoints;
	public HashMap<String, Object> Config;
	public HashMap<String, Object> Status;
	public HashMap<String, Route> Routes;
	public String[] MagTagCfg;
	public Logger logger;
	
	public CompassCircularList Headings;
	public CircularList GpsSpeeds;
	
	public Globals()
	{	
		// Don't put blanks in the waypoint name
		this.Waypoints = new HashMap<String, Waypoint>();
		this.Waypoints.put("SA7", new Waypoint("SA7", "41 51.1748", "-87 33.4083"));
        this.Waypoints.put("SA3", new Waypoint("SA3", "41 54.33", "-87 32.38"));
        this.Waypoints.put("R1",  new Waypoint("R1", "41 52.26", "-87 33.41"));
        this.Waypoints.put("R2",  new Waypoint("R2", "41 51.94", "-87 32.37"));
        this.Waypoints.put("R3",  new Waypoint("R3", "41 51.17", "-87 31.95"));
        this.Waypoints.put("R4",  new Waypoint("R4", "41 50.40", "-87 32.37"));
        this.Waypoints.put("R5",  new Waypoint("R5", "41 50.08", "-87 33.41"));
        this.Waypoints.put("R6",  new Waypoint("R6", "41 50.408" , "-87 34.445"));
        this.Waypoints.put("R7",  new Waypoint("R7", "41 51.1702", "-87 34.8208"));
        this.Waypoints.put("R8",  new Waypoint("R8", "41 51.94", "-87 34.44"));
        this.Waypoints.put("R", new Waypoint("R", "41 45.60", "-87 28.03", "Northeast Shoal Lighted Buoy (Light List # 19790)"));
        this.Waypoints.put("D", new Waypoint("D", "41 46.17", "-87 23.45", "Indiana Shoal Buoy #2 (Light List # 19785)"));
        this.Waypoints.put("C", new Waypoint("C", "41 48.41", "-87 32.08", "Clemson Shoal Lighted Bell (Light List # 19910)"));
        this.Waypoints.put("Burnham", new Waypoint("Burnham", "41 51.1058", "-87 36.5271", "Burnham Harbour"));
        this.Waypoints.put("EI14", new Waypoint("EI14", "41 51.7180", "-87 36.6367", "Slip EI14"));
        this.Waypoints.put("1144", new Waypoint("1144", "41 52.0394", "-87 47.1788", "1144 Gunderson, Oak Park, Il."));
        this.Waypoints.put("Calumet", new Waypoint("Calumet", "41 44.1789", "-87 30.4317"));
        this.Waypoints.put("Crowleys", new Waypoint("Crowleys", "41 43.2972", "-87 32.5374"));
        this.Waypoints.put("O'BrianLocks", new Waypoint("O'Brian Locks", "41 39.1633", "-87 34.1116"));
        this.Waypoints.put("Clemson", new Waypoint("Clemson", "41 48.41", "-87 32.08","Clemson Shoal"));
        this.Waypoints.put("SouthBreakwater", new Waypoint("SouthBreakwater","41 52.8108", "-87 35.4322"));
        this.Waypoints.put("FourMileCrib", new Waypoint("FourMileCrib", "41 52.365", "-87 32.73"));
        this.Waypoints.put("MonroeHarbor", new Waypoint("MonroeHarbor", "41 52.549", "-87 36.608"));

        this.Waypoints.put("DM1", new Waypoint("DM1", "41 56.80", "-87 35.30"));
        this.Waypoints.put("DM2", new Waypoint("DM2", "41 53.90", "-87 31.63"));
        this.Waypoints.put("DM3", new Waypoint("DM3", "41 57.08", "-87 27.97"));
        this.Waypoints.put("DM4", new Waypoint("DM4", "41 54.75", "-87 27.70"));
        this.Waypoints.put("Dever", new Waypoint("Dever", "41 55.00", "-87 34.30"));
        this.Waypoints.put("Wilson", new Waypoint("Wilson", "41 57.97",  "-87 35.46"));
        this.Waypoints.put("VStart", new Waypoint("Vstart", "41 55.30", "-87 35.30"));
        this.Waypoints.put("VFinish", new Waypoint("Vfinish", "41 53.38", "-87 34.10"));
        this.Waypoints.put("Clemson", new Waypoint("Clemson", "41 48.41", "-87 32.08"));
        this.Waypoints.put("CCYCE2", new Waypoint("CCYCE2", "41 57.74", "-87 32.40"));
        this.Waypoints.put("CCYCSE2", new Waypoint("CCYCSE2", "41 55.82", "-87 31.61"));
        this.Waypoints.put("CCYCT", new Waypoint("CCYCT", "42 00.12", "-87 33.07"));
		
        this.Waypoints.put("TriStart",  new Waypoint("TriStart",  "41 52.80", "-87 34.46"));
        this.Waypoints.put("TriFinish", new Waypoint("TriFinish", "42 08.20", "-86 30.00"));

        this.Routes = new HashMap<String, Route>();
		String[] BC1 = {"SA7", "R1", "R8", "R6", "R5", "SA7"};
		String[] BC2 = {"SA7", "R2", "R1", "R7", "R6", "SA7"};
		String[] BC3 = {"SA7", "R3", "R2", "R8", "R7", "SA7"};
		String[] BC4 = {"SA7", "R4", "R3", "R1", "R8", "SA7"};
		String[] BC5 = {"SA7", "R5", "R4", "R2", "R1", "SA7"};
		String[] BC6 = {"SA7", "R6", "R5", "R3", "R2", "SA7"};
		String[] BC7 = {"SA7", "R7", "R6", "R4", "R3", "SA7"};
		String[] BC8 = {"SA7", "R8", "R7", "R5", "R4", "SA7"};
		
		String[] BS1 = {"SA7", "R1", "R8", "R6", "SA7"};
		String[] BS2 = {"SA7", "R2", "R1", "R7", "SA7"};
		String[] BS3 = {"SA7", "R3", "R2", "R8", "SA7"};
		String[] BS4 = {"SA7", "R4", "R3", "R1", "SA7"};
		String[] BS5 = {"SA7", "R5", "R4", "R2", "SA7"};
		String[] BS6 = {"SA7", "R6", "R5", "R3", "SA7"};
		String[] BS7 = {"SA7", "R7", "R6", "R4", "SA7"};
		String[] BS8 = {"SA7", "R8", "R7", "R5", "SA7"};
		
		String[] O1 =  {"SA7", "R1", "R7", "R5", "R1", "R5", "SA7"};
		String[] O2 =  {"SA7", "R2", "R8", "R6", "R2", "R6", "SA7"};
		String[] O3 =  {"SA7", "R3", "R1", "R7", "R3", "R7", "SA7"};
		String[] O4 =  {"SA7", "R4", "R2", "R8", "R4", "R8", "SA7"};
		String[] O5 =  {"SA7", "R5", "R3", "R1", "R5", "R1", "SA7"};
		String[] O6 =  {"SA7", "R6", "R4", "R2", "R6", "R2", "SA7"};
		String[] O7 =  {"SA7", "R7", "R5", "R3", "R7", "R3", "SA7"};
		String[] O8 =  {"SA7", "R8", "R6", "R4", "R8" , "R4", "SA7"};
		
		String[] P1 = {"SA7", "R1", "R8", "R6", "R8", "R6", "R5", "SA7"};
		String[] P2 = {"Sa7", "R2", "R1", "R7", "R1", "R7", "R6", "SA7"};
		String[] P3 = {"SA7", "R3", "R2", "R8", "R2", "R8", "R7", "SA7"};	
		String[] P4 = {"SA7", "R4", "R3", "R1", "R3", "R1", "R8", "SA7"};
		String[] P5 = {"SA7", "R5", "R4", "R2", "R4", "R2", "R1", "SA7"};
		String[] P6 = {"SA7", "R6", "R5", "R3", "R5", "R3", "R2", "SA7"};
		String[] P7 = {"SA7", "R7", "R6", "R4", "R6", "R4", "R3", "SA7"};
		String[] P8 = {"SA7", "R8", "R7", "R5", "R7", "R5", "R4", "SA7"};
		
		String[] Y1 = {"SA7", "R1", "R5", "SA7"};
		String[] Y2 = {"SA7", "R2", "R6", "SA7"};
		String[] Y3 = {"SA7", "R3", "R7", "SA7"};
		String[] Y4 = {"SA7", "R4", "R8", "SA7"};
		String[] Y5 = {"SA7", "R5", "R1", "SA7"};
		String[] Y6 = {"SA7", "R6", "R2", "SA7"};
		String[] Y7 = {"SA7", "R7", "R3", "SA7"};
		String[] Y8 = {"SA7", "R8", "R4", "SA7"};
		
		String[] S1 = {"SA7", "R1", "SA7", "R1", "SA7"};
		String[] S2 = {"SA7", "R2", "SA7", "R2", "SA7"};
		String[] S3 = {"SA7", "R3", "SA7", "R3", "SA7"};
		String[] S4 = {"SA7", "R4", "SA7", "R4", "SA7"};
		String[] S5 = {"SA7", "R5", "SA7", "R5", "SA7"};
		String[] S6 = {"SA7", "R6", "SA7", "R6", "SA7"};
		String[] S7 = {"SA7", "R7", "SA7", "R7", "SA7"};
		String[] S8 = {"SA7", "R8", "SA7", "R8", "SA7"};


		
		String[] WL1 = {"Start", "Windward", "Start"};		
		String[] WL2 = {"Start", "Windward", "Start", "Windward", "Start"};
		String[] WLGate = {"Start", "Windward", "Gate", "Windward", "Start"};
		String[] MonroeToSA7 = {"MonroeHarbor", "SA7"};
		String[] BurnhamToSA7 = {"Burnham", "SA7"};

		String[] VerveA = {"VStart", "DM1", "CCYCE2", "Dever", "DM2", "VFinish"};
		String[] VerveB = {"VStart", "DM1", "CCYCE2", "CCYCSE2", "Dever", "DM2", "VFinish"};
		String[] VerveC = {"VStart", "DM1", "CCYCSE2", "Dever", "FourMileCrib", "DM2", "VFinish"};
		String[] VerveD = {"VStart", "DM1", "CCYCE2", "DM3", "Dever", "DM2", "VFinish"};
		String[] VerveE = {"VStart", "DM1", "CCYCE2", "DM3", "DM4", "CCYCSE2", "Dever", "DM2", "VFinish"};
		String[] VerveF = {"VStart", "DM1", "CCYCE2", "DM3", "DM4", "Wilson", "Dever", "DM2", "VFinish"};
		String[] VerveG = {"VStart", "DM1", "CCYCE2", "DM3", "DM4", "Wilson", "Dever", "CCYCSE2", "DM2", "VFinish"};
		String[] VerveH = {"VStart", "DM1", "CCYCE2", "DM3", "DM4", "Wilson", "Dever", "FourMile", "CCYCSe2", "DM2", "VFinish"};
		
		
		this.Routes.put("BC1", new Route("BC1", "Beer can North", BC1, this.Waypoints));
		this.Routes.put("BC2", new Route("BC2", "Beer can NE", BC2, this.Waypoints));
		this.Routes.put("BC3", new Route("BC3", "Beer can East", BC3, this.Waypoints));
		this.Routes.put("BC4", new Route("BC4", "Beer can SE", BC4, this.Waypoints));
		this.Routes.put("BC5", new Route("BC5", "Beer can South", BC5, this.Waypoints));
		this.Routes.put("BC6", new Route("BC5", "Beer can SW", BC6, this.Waypoints));
		this.Routes.put("BC7", new Route("BC7", "Beer can West", BC7, this.Waypoints));
		this.Routes.put("BC8", new Route("BC8", "Beer can NW", BC8, this.Waypoints));
		
		// The Trapezoid courses are the same as the Beercan courses
		this.Routes.put("T1", new Route("T1", "Trap North", BC1, this.Waypoints));
		this.Routes.put("T2", new Route("T2", "Trap NE", BC2, this.Waypoints));
		this.Routes.put("T3", new Route("T3", "Trap East", BC3, this.Waypoints));
		this.Routes.put("T4", new Route("T4", "Trap SE", BC4, this.Waypoints));
		this.Routes.put("T5", new Route("T5", "Trap South", BC5, this.Waypoints));
		this.Routes.put("T6", new Route("T5", "Trap SW", BC6, this.Waypoints));
		this.Routes.put("T7", new Route("T7", "Trap West", BC7, this.Waypoints));
		this.Routes.put("T8", new Route("T8", "Trap NW", BC8, this.Waypoints));
		
		this.Routes.put("BS1", new Route("BS1", "Short Beer can North", BS1, this.Waypoints));
		this.Routes.put("BS2", new Route("BS2", "Short Beer can NE", BS2, this.Waypoints));
		this.Routes.put("BS3", new Route("BS3", "Short Beer can East", BS3, this.Waypoints));
		this.Routes.put("BS4", new Route("BS4", "Short Beer can SE", BS4, this.Waypoints));
		this.Routes.put("BS5", new Route("BS5", "Short Beer can South", BS5, this.Waypoints));
		this.Routes.put("BS6", new Route("BS5", "Short Beer can SW", BS6, this.Waypoints));
		this.Routes.put("BS7", new Route("BS7", "Short Beer can West", BS7, this.Waypoints));
		this.Routes.put("BS8", new Route("BS8", "Short Beer can NW", BS8, this.Waypoints));
		
		this.Routes.put("O1",  new Route("O1", "Olympic North", O1, this.Waypoints));
		this.Routes.put("O2",  new Route("O2", "Olympic NE", O2, this.Waypoints));
		this.Routes.put("O3",  new Route("O3", "Olympic East", O3, this.Waypoints));
		this.Routes.put("O4",  new Route("O4", "Olympic SE", O4, this.Waypoints));
		this.Routes.put("O5",  new Route("O5", "Olympic South", O5, this.Waypoints));
		this.Routes.put("O6",  new Route("O6", "Olympic SW", O6, this.Waypoints));
		this.Routes.put("O7",  new Route("O7", "Olympic West", O7, this.Waypoints));
		this.Routes.put("O8",  new Route("O8", "Olympic NW", O8, this.Waypoints));
		
		this.Routes.put("P1",  new Route("P1", "Outer w/l N", P1, this.Waypoints));
		this.Routes.put("P2",  new Route("P2", "Outer w/l NE", P2, this.Waypoints));
		this.Routes.put("P3",  new Route("P3", "Outer w/l E", P3, this.Waypoints));
		this.Routes.put("P4",  new Route("P4", "Outer w/l SE", P4, this.Waypoints));
		this.Routes.put("P5",  new Route("P5", "Outer w/l S", P5, this.Waypoints));
		this.Routes.put("P6",  new Route("P6", "Outer w/l SW", P6, this.Waypoints));
		this.Routes.put("P7",  new Route("P7", "Outer w/l W", P7, this.Waypoints));
		this.Routes.put("P8",  new Route("P8", "Outer w/l NW", P8, this.Waypoints));
		
		this.Routes.put("S1",  new Route("S1", "Short w/l N twice", S1, this.Waypoints));
		this.Routes.put("S2",  new Route("S2", "Short w/l NE twice", S2, this.Waypoints));
		this.Routes.put("S3",  new Route("S3", "Short w/l E twice", S3, this.Waypoints));
		this.Routes.put("S4",  new Route("S4", "Short w/l SE twice", S4, this.Waypoints));
		this.Routes.put("S5",  new Route("S5", "Short w/l S twice", S5, this.Waypoints));
		this.Routes.put("S6",  new Route("S6", "Short w/l SW twice", S6, this.Waypoints));
		this.Routes.put("S7",  new Route("S7", "Short w/l W twice", S7, this.Waypoints));
		this.Routes.put("S8",  new Route("S8", "Short w/l NW twice", S8, this.Waypoints));
		
		
		this.Routes.put("Y1",  new Route("Y1", "W/L N once", Y1, this.Waypoints));
		this.Routes.put("Y2",  new Route("Y2", "W/L NE once", Y2, this.Waypoints));
		this.Routes.put("Y3",  new Route("Y3", "W/L NE once", Y3, this.Waypoints));
		this.Routes.put("Y4",  new Route("Y4", "W/L SE once", Y4, this.Waypoints));
		this.Routes.put("Y5",  new Route("Y5", "W/L S once", Y5, this.Waypoints));
		this.Routes.put("Y6",  new Route("Y6", "W/L SW once", Y6, this.Waypoints));
		this.Routes.put("Y7",  new Route("Y7", "W/L W once", Y7, this.Waypoints));
		this.Routes.put("Y8",  new Route("Y8", "W/L NW once", Y8, this.Waypoints));
		
		this.Routes.put("VA", new Route("VA", "VerveA", VerveA, this.Waypoints));
		this.Routes.put("VB", new Route("VB", "VerveB", VerveB, this.Waypoints));
		this.Routes.put("VC", new Route("VC", "VerveC", VerveC, this.Waypoints));
		this.Routes.put("VD", new Route("VD", "VerveD", VerveD, this.Waypoints));
		this.Routes.put("VE", new Route("VE", "VerveE", VerveE, this.Waypoints));
		this.Routes.put("VF", new Route("VF", "VerveF", VerveF, this.Waypoints));
		this.Routes.put("VG", new Route("VG", "VerveG", VerveG, this.Waypoints));
		
		this.Routes.put("WL1", new Route("WL1", "W/L once around", WL1, this.Waypoints));
		this.Routes.put("WL2", new Route("WL2", "W/L twice around", WL2, this.Waypoints));
		this.Routes.put("WLGate", new Route("WLGate", "W/L with gate", WLGate, this.Waypoints));
		
		this.Routes.put("MonroeSA7", new Route("MonroeToSA7", "Monroe to Sa7", MonroeToSA7, this.Waypoints));
		this.Routes.put("BurnhamSA7", new Route("BurnhamToSA7", "Burnham to Sa7", BurnhamToSA7, this.Waypoints));


		
		String[] TriState = {"TriStart", "TriFinish"};
		this.Routes.put("TRISTATE", new Route("TriState", "TriState", TriState, this.Waypoints));
		
		this.Config = new HashMap<String, Object>();

		this.Config.put("markdelta", Double.valueOf(.016));
		this.Config.put("navsleep", 1000);
		this.Config.put("logSleep", 5000);
		this.Config.put("Version", "2.0.5");
		// 2024 declination: 4 degrees 5 minutes West
		this.Config.put("magdeclination", Double.valueOf(4.0833));
		this.Config.put("pitchoffset", Integer.valueOf(0));
		this.Config.put("heeloffset", Integer.valueOf(0));
		this.Config.put("compassoffset", Double.valueOf(0.0));
		this.Config.put("port", "80");
		this.Config.put("name", "Planxty");
		this.Config.put("title", "PlanxtyPI V2.0.5");
		this.Config.put("timezone", Integer.valueOf(-5));
		this.Config.put("GPSmodule", "LG290P");
		this.Config.put("GPSmodule", "UltimateGPS");
		this.Config.put("usecompassheading", (int)1);
		
		
		this.Status = new HashMap<String, Object>();
		this.Status.put("shutdown", "False");
		this.Status.put("navigating", "False");;
		this.Status.put("gpsdistancetomark", Double.valueOf(999.99));
		this.Status.put("gpsbearingtomark", Double.valueOf(-99.0));
		this.Status.put("gpsFirstFix", true);
		this.Status.put("navRoute", null);
		this.Status.put("waypoint", null);
		this.Status.put("waypointName", null);
		this.Status.put("navLeg", Integer.valueOf(-1));
		
		this.Status.put("gpslat", (double)42.0);
		this.Status.put("gpslong", (double)-87.0);
		this.Status.put("gpsspeed", (double)0.0);
		this.Status.put("gpsheading", (double)0.0);
		this.Status.put("gpsaltitude", (double)0.0);
		this.Status.put("gpsquality", (int)0);
		this.Status.put("compassTrue", (double)0.0);
		this.Status.put("compassMag", (double)0.0);
		this.Status.put("boatheading", (double)0.0);
		this.Status.put("heelangle", (int)0);
		this.Status.put("pitch", (int)0);
		this.Status.put("upwindstarboardheading", Double.valueOf(-1.0));
		this.Status.put("upwindportheading", Double.valueOf(-1.0));
		this.Status.put("compassactive", "False");
		
		// use the algorithm that uses trig functions for an exact mean calculation
		this.Headings = new CompassCircularList2(10);
		this.GpsSpeeds = new CircularList(10);
				
		
		this.logger = Logger.getLogger("Planxty");

		FileHandler fh;   
		try
		{
			fh = new FileHandler("Planxty.log");   
			this.logger.addHandler(fh);
		    SimpleFormatter formatter = new SimpleFormatter();  
		    fh.setFormatter(formatter);  
		}
		catch(Exception e)
		{
			System.out.println(e);	
		}
		 
		
	}
	
	
	public static Globals get_globals()
	{	
		if (global_instance == null)
		{
			global_instance = new Globals();
		}
		return global_instance;
	}
}