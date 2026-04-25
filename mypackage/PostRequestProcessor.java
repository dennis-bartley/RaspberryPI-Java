package mypackage;
import java.util.HashMap;


public class PostRequestProcessor
{
	private Globals globals;
	private DisplayRoutes displayRoutes;
	private AddWaypoint addWaypoint;
	private Course courseDisplay;
	private UpdateConfig updateConfig;
	
	public PostRequestProcessor()
	{
		this.globals = Globals.get_globals();
		this.displayRoutes = new DisplayRoutes();
		this.addWaypoint = new AddWaypoint();
		this.courseDisplay = new Course();
		this.updateConfig = new UpdateConfig();
	}
	
	public aResult process(HashMap<String, String> form , String hostname)
	{
		System.out.println("Post request process");
		String result;
		if (form.containsKey("formName"))
		{
			String formName = form.get("formName");
			
			switch (formName)
			{
			case "ActivateRoute":
				result = onActivateRoute(form, hostname);
				break;
				
			case "GotoWaypoint":
				result = onGotoWaypoint(form, hostname);
				break;
				
			case "addWaypoint":
				result = addWaypoint.onAddWaypoint(form, hostname);
				break;
				
			case "projectWaypoint":
				result = addWaypoint.onProjectWaypoint(form,  hostname);
				break;
				
			case "mark":
				result = addWaypoint.onMark(form, hostname);
				break;
				
			case "DisplayCourse":
				result = courseDisplay.displayCoursePost(form, hostname);
				break;
				
			case "UpdateConfig":
				result = updateConfig.setConfigValue(form, hostname);
				break;
				
			default:
				result = formName + " not yet implemented";	
			}
		}
		else
		{
			result = "Not yet implemented";
		}
		return new aResult(200, result);
	}
	
	public String onActivateRoute(HashMap<String, String> form, String hostname)
	{
		String routeName = form.get("ActivateRoute");
		System.out.println("onActivateRoute " + routeName);
		globals.Status.put("navRoute", routeName);
		globals.Status.put("navigating", "True");
		globals.Status.put("navLeg", 0);
		Route route = globals.Routes.get(routeName);
		String waypointName = route.getWaypoint(0);
		globals.Status.put("waypointName", waypointName);
		Waypoint waypoint = (Waypoint)globals.Waypoints.get(waypointName);
		globals.Status.put("waypoint", waypoint);
		return displayRoutes.showRoutes();
	}
	
	public String onGotoWaypoint(HashMap<String, String> form, String hostname)
	{
		String waypointName = form.get("Waypoint");
		Waypoint waypoint = globals.Waypoints.get(waypointName);
		globals.Status.put("waypoint", waypoint);
		globals.Status.put("navRoute", null);
		globals.Status.put("waypointName", waypoint.getName());
		globals.Status.put("navigating", "True");
		
		return displayRoutes.showRoutes();
	}
}
