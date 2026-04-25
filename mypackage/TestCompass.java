package mypackage;

public class TestCompass {
	
	public static void main(String[] args)
	{		

	    CMPS12 compass = new CMPS14();
	    	
	    boolean rc = compass.initMagnetometer();
	    if (rc)
	    {
	    	System.out.println("Compass Initialized");
	    
	    	try
	    	{
		    	while (true)
		    	{
		    		int[] cal = compass.getCalibrationStatus();
		    		System.out.println(String.format("Sys %d Gyro %d Accel %d Mag %d", cal[0], cal[1], cal[2], cal[3]));
		    		
		    		int[] hph = compass.getHeadingPitchHeel();
		    		System.out.println(String.format("Heading %d pitch %d Heel %d", hph[0], hph[1], hph[2]));
		    		
		    		double bosch = compass.getBoschHeading();
		    		System.out.println(String.format("Bosch heading %f", bosch));
		    		
		    		int temp = compass.getTemperature();
		    		System.out.println(String.format("Temp %d", temp));
		    		
		    		System.out.println("\n______________________\n");	
		    		
			    	Thread.sleep(1000);
		    	}

	    	}
	    	catch(Exception e)
	    	{
	    		
	    	}
	    	

	    }
	 }
}