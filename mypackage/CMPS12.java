package mypackage;

public class CMPS12 extends Thread 
{
	/*
	# Driver for a Devantech CMPS12 tilt compensating compass
	#
	# The beauty of the CMPS12 is that compensation for tilt and roll is already done!
	#
	# raw values for the magnetometer and accelerometer are also available
	#
	# For documentation, see: http://www.robot-electronics.co.uk/files/cmps12.pdf
	# and smbus protocol: https://git.kernel.org/pub/scm/linux/kernel/git/torvalds/linux.git/plain/Documentation/i2c/smbus-protocol
	#
	# Updates of the tilt compensated heading occur at 75hz with the data filtered 
	# by means of a 45 sample buffer, this means a complete refresh of the buffer 
	# is achieved every 640ms. Raw data from the magnetometer and accelerometer 
	# is available every 13.3ms.
	*/
	
	public String name;
	public boolean compassEnabled = false;
	private AbstractI2C bus;
	private AbstractI2C device;

	int I2C_BUS_ADDRESS = 96; // (default x60)

	// registers for the CMPS12
	// 
	static final int command = 0;
	static final int software_version = 0;
	static final int bearing_8bit = 1;
	static final int bearing_16bit_high = 2;
	static final int bearing_16bit_low = 3;
	static final int pitch = 4;
	static final int roll = 5;
	static final int tempcelsius_high = 24;
	static final int tempcelsius_low = 25;
	static final int bearing_16bit_bosch_high = 26;
	static final int bearing_16bit_bosch_low = 27;
	static final int pitch_16bit_high = 28;
	static final int pitch_16bit_low = 29;
	static final int calibration_state = 30;
	
	Globals globals;
	




	/*
	# Reads the compass values 
	# and updates the STATUS 
	#
	*/
	    
    public CMPS12()
    {
        globals = Globals.get_globals();
        initMagnetometer();
    }
        
                	                
	// Initialize the compass
	public boolean initMagnetometer()
	{
	    boolean rc = true;
	    
	    try
	    {
	        // get the I2C bus to communicate on
	        bus = new ConcreteI2C(I2C_BUS_ADDRESS);
	 
	        device = bus.getDevice(I2C_BUS_ADDRESS);
	        int version = device.read(software_version);
	        System.out.println(String.format("CMPS12 Version = %d Bus Address %d", version, I2C_BUS_ADDRESS));

	        if (version >= 0)
	        {
	        	globals.Status.put("compassactive", "True");
	        }
	        else
	        {
		    	System.out.println("Compass init failed");
	        }
	    }
	    catch (Exception e)
	    {
	    	System.out.println("Compass init failed");
	        System.out.println("init magnetometer Caught " + e);
	        rc = false;
	    }
	    return rc;   		
	}

	public int read_word(int high_address, int low_address)
	{
	    int high = device.read(high_address);
	    int low  = device.read(low_address);
	    return ((high & 127) << 8) + low;
	}

	public int write_byte(int value)
	{
	    device.write(value);
	    int response = device.read(I2C_BUS_ADDRESS);
	    return response;
	}

	public int toInt(int highByte, int lowByte)
	{
	    int result = ((highByte & 127) << 8) + lowByte;
	    // Console.println(String.format("Toint High %d Low %d result %d",  highByte, lowByte, result));
	    return result;
	}

	public int[] getCalibrationStatus()
	{
		/*
	    # The status byte contains calibration data for the system, 
	    # as well as gyro, accelerometer, and magnetometer
	    #
	    # a value of 3 is calibrated, 0 is not calibrated, 1 or 2 is ??
	    #
	    */
	    int status = device.read(calibration_state);
	    int system = status >> 6;
	    int gyro = (status >> 4) & 3;
	    int accel = (status >> 2) & 3;
	    int mag = (status & 3);
	    
	    int[] result = new int[] {system, gyro, accel, mag};
	    return result;
	}

	
	
	public int saveCalibrationStatus()
	{
		System.out.println("Save Calibration Status");
		// Save the current calibration status
	    int values[] = {0xF0, 0xF5, 0xF6};
	    // print(values)
	    int result = 0;
	    try
	    {
		    for (int value : values)
		    {
		        // print(value)
		        result = device.write(command, value);
		        System.out.println(result);
		        // documentation says to wait for 20 ms.
		        Thread.sleep(30);
		        //result = device.read(command);
		        // print("Result 2", result);
		        // #result = bus.read_byte_data(I2C_BUS_ADDRESS, )    
		    }
		    result = 1;
	    }
	    catch(InterruptedException e)
	    {
	    	System.out.println(e);
	    }
	    return result;
	}

	public int resetCalibrationStatus()
	{
	    int[] values = {0xE0, 0xE5, 0xE2};
	    // print(values)
	    int result = 0;
	    try
	    {
		    for (int value : values)
		    {
		        // print(value)
		        result = device.write(command, value);
		        System.out.println(result);
		        Thread.sleep(30);
		        // print(result)    
		    }
		    result = 1;
	    }
	    catch(InterruptedException e)
	    {
	    	System.out.println("CMPS interrupted");
	    }
	    return result;
	}
	

	public int[] getHeadingPitchHeel()
	{
	    // abuffer = bus.read_i2c_block_data(I2C_BUS_ADDRESS, bearing_16bit_high, 4)
	    // heading = get16BitValue(abuffer, 0)
	    int bearingHigh = device.read(bearing_16bit_high );
	    int bearingLow = device.read(bearing_16bit_low );
	    int xPitch = device.read(pitch);
	    int xHeel   = device.read(roll); 
	    
	    if (xHeel > 100)
	        xHeel = xHeel - 255;
	    xHeel = xHeel + (Integer)this.globals.Config.get("heeloffset");
	    
	    if (xPitch > 100)
	        xPitch = xPitch - 255;
	    xPitch = xPitch + (Integer)this.globals.Config.get("pitchoffset");
	       
	    double heading = toInt(bearingHigh, bearingLow)/10.0;
	    Double compassoffset = (Double)this.globals.Config.get("compassoffset");
	    heading = Utils.fixHeading(heading + compassoffset.intValue());

	    int [] results = new int[] { (int)heading, xPitch, xHeel};
	    return results;
	}
	
	// CMPS14 doesn't have a Bosch heading, so return a double rather than an int
	public double getHeading()
	{
	    int bearingHigh = device.read(bearing_16bit_high );
	    int bearingLow = device.read(bearing_16bit_low );
	    
	    double heading = toInt(bearingHigh, bearingLow)/10.0;
	    return heading;
	}

	/*
	# Return the heading from the Bosch BNO055 sensor
	# should be a value between 0 and 5759. Divide by 16 to get degrees
	#
	*/
	public double getBoschHeading()
	{
	    int boschHigh = device.read(bearing_16bit_bosch_high);
	    int boschLow = device.read(bearing_16bit_bosch_low);
	    Double compassoffset = (Double)this.globals.Config.get("compassoffset");
	    
	    double boschHeading = (((double)toInt(boschHigh, boschLow)/16.0));                          
	    double result = (boschHeading + compassoffset);
	    if (result < 0)
	    {
	    	result = result + 360.0;
	    }
	    return result;
	}

	public int getTemperature()
	{
	    int tempHigh = device.read(tempcelsius_high);
	    int tempLow = device.read(tempcelsius_low) & 127;
	    
	    int result = toInt(tempHigh, tempLow);
	    return result;
	}
	                    
	/*
	# Test the Compass               
	if __name__ == "__main__":
	    
	    rc = initMagnetometer()
	    
	    if (rc == True):
	        i = 1
	        while True:
	            print("***")
	            print (i, "Calibration", getCalibrationStatus())
	            print (i, "Heading    ", getHeadingPitchHeel(), getBoschHeading())
	            print (i, "Temperature",getTemperature())
	            i += 1
	            time.sleep(2)
	            #print "heading: %d pitch: %d heel: %d bosch: %d" % (getHeadingPitchHeel(), getBoschHeading())
	    
	    else:
	        print ("Can't initialaize magnetometer... check wires")
	*/
}
