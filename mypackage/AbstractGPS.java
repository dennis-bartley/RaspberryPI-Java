package mypackage;

public class AbstractGPS {
	
	AbstractGPS(String type)
	{
		
	}
	
	static AbstractGPS getInstance(String type)
	{
		return new AbstractGPS(type);
	}
	
	String readLine()
	{
		return "";
	}
}
