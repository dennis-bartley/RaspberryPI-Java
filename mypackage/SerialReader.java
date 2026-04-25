package mypackage;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SerialReader extends Thread {
	
	boolean continueReading = false;
	Serial serial;
	
	public boolean init()
	{
		boolean rc = false;
		/*
		var console = new Console();
		var pi4j = Pi4J.newAutoContext();
		String SERIAL_ADDRESS = "/dev/serial0";
		
		var serial = pi4j.create(Serial.newConfigBuilder(pi4j)
		        .use_9600_N81()
		        .dataBits_8()
		        .parity(Parity.NONE)
		        .stopBits(StopBits._1)
		        .flowControl(FlowControl.NONE)
		        .id("my-serial")
		        .device(SERIAL_ADDRESS)
		        .provider("pigpio-serial")
		        .build());
		serial.open();
		
		// Wait till the serial port is open
		console.print("Waiting till serial port is open");
		while (!serial.isOpen()) {
		    Thread.sleep(250);
		}
		 */
		
		return rc;
	}
	
	private String readLine()
	{
        // We use a buffered reader to handle the data received from the serial port
        BufferedReader br = new BufferedReader(new InputStreamReader(serial.getInputStream()));

        String line = "";
        try {
            // Data from the GPS is received in lines


            // Read data until the flag is false
            while (continueReading) {
                // First we need to check if there is data available to read.
                // The read() command for pigio-serial is a NON-BLOCKING call, 
                // in contrast to typical java input streams.
                int available = serial.available();
                if (available > 0) {
                    for (int i = 0; i < available; i++) {
                        byte b = (byte) br.read();
                        if (b < 32) {
                            // All non-string bytes are handled as line breaks
                            if (!line.isEmpty()) {
                                // Here we should add code to parse the data to a GPS data object
                                System.out.println("Data: '" + line + "'");
                                return line;
                            }
                        } else {
                            line += (char) b;
                        }
                    } 
                } else {
                    Thread.sleep(10);
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading data from serial: " + e.getMessage());
            System.out.println(e.getStackTrace());
        }
        return line;
	}

}
