package mypackage;
 
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestDistanceToLayline 
{
	
	public static void main(String[] args)
	{
		Globals globals = Globals.get_globals();
		MagTag magTag = new MagTag();
		
		globals.Status.put("navigating", "True");
		
		
        double distanceToWaypoint = 1.0;
        double stbdTackMeanAngle = 315.0;
        double portTackMeanAngle = 45.0;
        globals.Status.put("upwindstarboardheading", stbdTackMeanAngle);
        globals.Status.put("upwindportheading", portTackMeanAngle);
        double speed = 1.0;
        double bearingToWaypoint = 0.0;
        globals.Status.put("gpsbearingtomark", bearingToWaypoint);
        globals.Status.put("gpsdistancetomark", distanceToWaypoint);
        globals.Status.put("gpsspeed", speed);
        try
        {
        	String result = magTag.laylines();
        	System.out.println(result);
        	
        }
        catch(Exception e)
        {
        	System.out.println(e);
        }
	}
}
        