/*
 * 
 * If the USB port can't be opened, perhaps the user needs to be added to the dialout group?
 */
package mypackage;

import com.pi4j.io.serial.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;


public class concreteGPS
{
	static final int BAUD_RATE = 9600;
	Serial serial;
	BufferedReader breader;
	
	concreteGPS(String serialPort) 
    {
		  Globals globals = Globals.get_globals();
		  String GPSModule = (String)globals.Config.get("GPSmodule");
		  System.out.println("*** gps module = " + GPSModule);
		  serial = SerialFactory.createInstance();
		            
	      try
	      {
	    	  if (GPSModule == "LG290P")
	    	  {
	    		  System.out.println("*** Using LG290P");
	    		  // serial.open("dev'ttyAMA0", 23400, DataBits._8, Parity.NONE, StopBits._1, FlowControl.NONE);
	    		  serial.open("/dev/ttyAMA0", 460800); 
	    	  }
	    	  else
	    	  {
	    		  System.out.println("*** Using Ultimate GPS");
	    		  serial.open(serialPort, 9600);
	    	  }
	    	  breader = new BufferedReader(new InputStreamReader(serial.getInputStream()), 128);
	      }
	      catch(IOException e)
	      {
	    	  System.out.println("Caught io" + e);
	      }
    }
              

	String readLine()
	{
		String result = " ";		
		try
		{
			result = this.breader.readLine();
			// System.out.println(result);
		}
		catch(NullPointerException e)
		{
			// no data from GPS, simply return null
		}
		catch(Exception e)
		{
			System.out.println("concreteGPS read caught: " + e);
		}
		
		return result;
	}
}
