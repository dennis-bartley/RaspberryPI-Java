package mypackage;

import java.util.logging.Level;

public class Compass  extends Thread 
{
	Globals globals;
	CMPS12 aCompass;
	static Compass compass;
	
	public Compass()
	{
		globals = Globals.get_globals();
		aCompass = new CMPS14();	
		compass = this;
	}
	
	static Compass getCompass()
	{
		return compass;
	}

	
	
	// Save the current calibration
	public int setCalibrationStatus()
	{
		int rc = this.aCompass.saveCalibrationStatus();
		globals.logger.log(Level.INFO, "Compass calibration saved");
		return rc;
	}
	
	// reset the calibration to default
	public int resetCalibrationStatus()
	{
		int rc = this.aCompass.resetCalibrationStatus();
		globals.logger.log(Level.INFO, "Compass calibration reset to default");
		return rc;
	}
	
	public void run()
	{
		System.out.println("Starting Compass");
		globals.logger.log(Level.INFO, "Starting Compass");
		int i = 1;
		while (globals.Status.get("shutdown") == "False")
		{	
			i += 1;
			int[] headingPitchHeel = aCompass.getHeadingPitchHeel();
			double aHeading = Utils.fixHeading(aCompass.getHeading() + (double)globals.Config.get("compassoffset"));
			int pitch = headingPitchHeel[1];
			int heel = headingPitchHeel[2];
			//Console.println(String.format("Heading %d pitch %d heel %d",  aHeading, pitch, heel));
            int[] cal = aCompass.getCalibrationStatus();
            globals.Status.put("compasscalibration", String.format("sys=%d gyro=%d accel=%d mag=%d", cal[0], cal[1], cal[2], cal[3]));
            globals.Status.put("compassMag", aHeading);
            globals.Status.put("compassTrue", Utils.fixHeading(aHeading + (double)globals.Config.get("magdeclination")));
            globals.Status.put("heelangle", heel);
            globals.Status.put("pitch", pitch);      
			try
			{
				Thread.sleep(1000);
			}
			catch(Exception e)
			{
				System.out.println("Compass caught " + e);
			}
		}
	}
}
