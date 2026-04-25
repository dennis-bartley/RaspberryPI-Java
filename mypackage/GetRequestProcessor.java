package mypackage;

import java.util.HashMap;
import java.util.logging.Level;
import java.util.ArrayList;
import java.util.Collections;
import mypackage.Logging;


public class GetRequestProcessor {
	
	private MagTag magtag;
	private DisplayRoutes displayRoutes;
	private AddWaypoint addWaypoint;
	private Course displayCourse;
	private Logging logging;
	private UpdateConfig updateConfig;
	
	public GetRequestProcessor()
	{
		this.magtag = new MagTag();
		this.displayRoutes = new DisplayRoutes();
		this.addWaypoint = new AddWaypoint();
		this.displayCourse = new Course();
		this.updateConfig = new UpdateConfig();
	}
	
	public aResult process(String url, String args , String hostname)
	{
		String result = "";
		// System.out.println("CMD " + url);
		
		HashMap<String, String> parameters = parseParms(args);
		String foo = url.replace("/", "");
		String[] pieces = foo.split("&");
		String cmd = pieces[0];
		

		switch(cmd)
		{
		case "help":
			result = onHelp(args, hostname);
			break;
			
		case "getConfig":
			result = onConfig(args);
			break;
			
		case "updateConfig":
			result = onUpdateConfig();
			break;
			
		case "setConfig":
			result = onSetConfig(pieces[1]);
			break;

		case "magtagDisplay":
			result = onMagtag(parameters);
			break;
			
		case "toNextWaypoint":
			result = onToNextWaypoint();
			break;
			
		case "showRoutes":
			result = onShowRoutes();
			break;
			
		case "addWaypoint":
			result = onAddWaypoint();
			break;
			
		case "displayCourse":
			result = onDisplayCourse();
			break;
			
		case "button97":
			result = onButton97();
			break;
			
		case "button96":
			result = onButton96();
			break;
			
		case "startLogging":
			result = onStartLogging();
			break;
			
		case "stopLogging":
			result = onStopLogging();
			break;
			
		case "saveCompassCalibration":
			result = onSaveCompassCalibration();
			break;
			
		case "resetCompassCalibration":
			result = onResetCompassCalibration();
			break;
			
		case "favocon.ico":
			result = onFavIcon();
			break;
			
		default:
			  new aResult(404, "Not Found");
		}
		
		System.out.println(result);
		return new aResult(200, result);

	}
	
	private HashMap<String, String> parseParms(String str)
	{
		HashMap<String, String> parameters = new HashMap<String, String>();
		if (str == null)
		{
			return parameters;
		}
	
		String[] pair = str.split(",");
		for (int i = 0; i < pair.length; i++)
		{
			String[] kv = pair[i].split("=");
			parameters.put(kv[0], kv[1]);
		}	
		return parameters;
	}
	
	private String onConfig(String args) 
	{
		Globals globals = Globals.get_globals();
		String rc = "<title>" + globals.Config.get("title") + " configuration/Status" + "</title>\n";
		
		rc += getGlobalValues(globals.Status) + " " + getGlobalValues(globals.Config);
		
		return rc;
	}
	
	String getGlobalValues(HashMap<String, Object> values)
	{
		String rc = "";
		// this may be a klunky way of getting the map sorted... but it works
		ArrayList<String> sortedKeys = new ArrayList<String>();
		for (String key : values.keySet())
		{
			sortedKeys.add(key);
		}
		Collections.sort(sortedKeys);
		
        for (String key :  sortedKeys) 
        {
        	try
        	{
        		String value = "null";
        		if (values.get(key) == null)
        		{
        			value = "null";
        		}
        		else
        		{
        			value = values.get(key).toString();
        		}
        		rc = rc + key + ": " + value + " ";
        	}
        	catch(Exception e)
        	{
        		System.out.println("Caught " + e);
        	}
        }
        return rc;
	}
	
	public String onSetConfig(String parms)
	{
		System.out.println("Set Config)");
		Globals globals = Globals.get_globals();
		String[] keyValue = parms.split("=");
		
		try
		{
			Object currentValue = globals.Config.get(keyValue[0]);
			if (currentValue == null)
			{
				return keyValue[0] + " is not defined"; 
			}
			
			if (currentValue instanceof String)
			{
				globals.Config.put(keyValue[0], keyValue[1]);
			}
			else if (currentValue instanceof Integer)
			{
				globals.Config.put(keyValue[0], Integer.valueOf(keyValue[1]));
			}
			else if (currentValue instanceof Double)
			{
				globals.Config.put(keyValue[0], Double.valueOf(keyValue[1]));
			}
			else
			{
				return "Don't understand the type of " + keyValue[0]; 
			}
			
			return keyValue[0] + " set to " + keyValue[1];
		}
		catch(Exception e)
		{
			return "Invalid format for " + parms;
		}
	}
	
	public String onUpdateConfig()
	{
		String result = this.updateConfig.update();
		return result;
	}

	
	public String onMagtag(HashMap<String,String> parms)
	{	
		String id = parms.get("page");
		String result = this.magtag.getMagTagData(id);
		return result;
	}
	
	public String onToNextWaypoint()
	{
		Globals globals = Globals.get_globals();
		if (globals.Status.get("navigating") == "True")
		{
			String navRoute = (String)globals.Status.get("navRoute");
			if (navRoute == null)
			{
				return "not on a route";
			}
			int leg = (int)globals.Status.get("navLeg");
			
			Route route = globals.Routes.get(navRoute);
			String waypointName = route.getWaypoint(leg);
			leg += 1;
			if (leg < route.getLength())
			{
				String nextWptname = route.getWaypoint(leg);
				String rc = String.format("Switching from %s to %s", waypointName, nextWptname);
				System.out.println("leg " + leg);
				globals.Status.put("navLeg", leg);
				globals.Status.put("waypointName", nextWptname);
				Waypoint newWaypoint = (Waypoint)globals.Waypoints.get(nextWptname);
				globals.Status.put("waypoint", newWaypoint);
				return rc;
			}
			else
			{
				globals.Status.put("navigating", "False");
				return String.format("Finished route %s", route.getName());
			}
		}
			
		else
		{
			return "not navigating";
		}
	}
	
	public String onShowRoutes()
	{
		return displayRoutes.showRoutes();
	}
	
	public String onAddWaypoint()
	{
		System.out.println("onAddWaypoint");
		return addWaypoint.addWaypoint();
	}
	
	public String onButton96()
	{
		String result = "|||";
		// a programmable button... set starboard tack upwind
		try
		{
			Globals globals = Globals.get_globals();
			double heading = (double)globals.Status.get("boatheading");
			globals.Status.put("upwindstarboardheading", heading);
			globals.logger.log(Level.INFO, "Set upwind starboard " + heading);
			result = String.format("|Set upwind|Stbd: %3.0f| ", heading);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		return result;
	}
	
	String onButton97()
	{
		// programmable button... set port tack upwind
		Globals globals = Globals.get_globals();
		double heading = (double)globals.Status.get("boatheading");
		globals.Status.put("upwindportheading", heading);
		globals.logger.log(Level.INFO, "Set upwind port " + heading);
		return String.format("|Set upwind|Port %3.0f| ", heading);
	}
	
	String onSaveCompassCalibration()
	{
		Compass compass = Compass.getCompass();
		compass.setCalibrationStatus();
		return "Compass Calibration saved";
	}
	
	String onResetCompassCalibration()
	{
		Compass compass = Compass.getCompass();
		compass.resetCalibrationStatus();
		return "Compass Calibration reset to default";
	}



	public String onHelp(String args, String hostname)
	{
		Globals globals = Globals.get_globals();
		String[]  commands = {"getConfig", "updateConfig", "magtagDisplay", "toNextWaypoint", "displayCourse", "showRoutes", "addWaypoint", 
				              "startLogging", "stopLogging", "saveCompassCalibration", "resetCompassCalibration"};
		
		String html = "<title>" + globals.Config.get("title") + "</title>\n <br><br>Commands are:<br> ";
		for (int i =  0; i < commands.length; i++)
		{
			String command = commands[i];
			html = html + "<br>&nbsp;&nbsp;&nbsp; <a href='http://" + hostname + "/" + command + "'>" + command + "</a>";
		}
		return html;
	}
	
	public String onDisplayCourse()
	{
		return displayCourse.displayCourse();
	}
	
	public String onStartLogging()
	{
		return Logging.get_logging().startLogging();
	}
	
	public String onStopLogging()
	{
		return Logging.get_logging().stopLogging();
	}
	
	public String onFavIcon()
	{
		return "";
	}
}