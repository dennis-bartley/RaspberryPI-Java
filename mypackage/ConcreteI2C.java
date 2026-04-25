
 /*
   This code needs PI4J installed for I2C access. PI4J requires wiringpi.
 
   to install Pi4J: apt=get install PI4J. the product lives in /opt/pi4j/lob, and CLASSPATH needs to point to that
   
   wiringpi is a bit trickier. 
 */

package mypackage;

import com.pi4j.io.i2c.I2CBus;
import com.pi4j.io.i2c.I2CDevice;
import com.pi4j.io.i2c.I2CFactory;
// import com.pi4j.io.i2c.I2CFactory.UnsupportedBusNumberException;
// import com.pi4j.platform.PlatformAlreadyAssignedException;

public class ConcreteI2C extends AbstractI2C {
	
	static final int BUS_1 = 1;
	
	I2CBus bus;
	I2CDevice device;
	boolean quiet = false;
	
	public ConcreteI2C(int busAddr)
	{
		try
		{
			bus = I2CFactory.getInstance(1);
		}
		catch(Exception e)
		{
			System.out.println(String.format("Concrecte I2C caught %s", e));
		}
	}
	
	public static ConcreteI2C getInsstance(int addr)
	{
		return new ConcreteI2C(addr);
	}
	
	public ConcreteI2C getDevice(int addr)
	{
		try
		{
			device = bus.getDevice(addr);
		}
		catch(Exception e)
		{
			Console.println("concrete I2C getDevice caught " + e);
		}
		return this;
	}
	
	public int read(int addr)
	{
		try
		{
			int result = device.read(addr);
			// Console.println(String.format("ConcreteI2c read %d %d", addr, result));
			return result;
		}
		catch(Exception e)
		{
			if (!quiet)
			{
				Console.println("concrete I2c read cuaght: " + e);
				quiet = true;
			}
			return(-1);
		}
		
	}
	
	public int write(int value)
	{
		int result = 0;
		try
		{
			//result = device.write((byte)value);
			result = 1;
		}
		catch(Exception e)
		{
			Console.println("concrete I2c write caught: " + e);
		}
		return result;
	}
}
