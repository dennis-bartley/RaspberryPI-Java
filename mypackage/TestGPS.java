package mypackage;

import com.pi4j.io.serial.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;

import mypackage.concreteGPS;

public class TestGPS 
{
	
	public static void main(String[] args)
	{
		int BAUD_RATE = 9600;
		Serial serial;
		BufferedReader breader = null;
		
	  serial = SerialFactory.createInstance();
	            
      try
      {
    	  serial.open("/dev/ttyUSB0", 9600);
    	  breader = new BufferedReader(new InputStreamReader(serial.getInputStream()), 128);
      }
      catch(IOException e)
      {
    	  System.out.println("Caught io" + e);
      }
      
      while(true)
      {
    	  String sentence = readLine(breader);
    	  System.out.println(sentence);
      }
	}
      
	            
	static String readLine(BufferedReader breader)
	{
		String result = " ";		
		try
		{
			result = breader.readLine();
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
	

