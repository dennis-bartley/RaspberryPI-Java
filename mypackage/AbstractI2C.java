package mypackage;

import java.util.HashMap;

public class AbstractI2C {
	
	static int BUS_1 = 1;
	HashMap i2cMap;
	
	public AbstractI2C()
	{
		i2cMap = new HashMap();
		i2cMap.put(0, 5);
		i2cMap.put(2, 10);
		i2cMap.put(3, 140);
		i2cMap.put(4, 1);
		i2cMap.put(5, 2);
	}
	
	public int read(int id)
	{
		int result = 0;
		result = (int)i2cMap.get(id);
		// System.out.println(String.format("I2c read %d : %d", id, result));
		return result;
	}
	
	public int write(int value)
	{
		int result = 0;
		System.out.println(String.format("I2x write %d : %d", value, result));
		return result;
	}
	
	public int write(int command, int value)
	{
		int result = -1;
		return result;
	}
	
	public AbstractI2C getDevice(int type)
	{
		return this;
	}

	static AbstractI2C getInstance(int type)
	{
		Console.println("AbstarctI2c get instance");
		return new ConcreteI2C(type);
	}
}
