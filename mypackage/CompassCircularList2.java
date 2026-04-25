package mypackage;

import java.util.Deque;


public class CompassCircularList2 extends CompassCircularList {
	
	CompassCircularList2(int size)
	{
		super(size);
	}
	
	/*
	 * This algorithm converts an angle into X and Y components on a unit circle. 
	 * It averages these x/y values, and converts back to an angle. It is mathematically
	 * accurate if a bit slow
	 */
	float mean()
	{
		double n = this.size();
		double sumX = 0.0;
		double sumY = 0.0;
		double result = 0;
		

		for (Double angle : (Deque<Double>)this.getList())
		{
			
			double z = Math.toRadians(angle.floatValue());
			double x = Math.sin(z);
			double y = Math.cos(z);
			// System.out.println(String.format("Angle %f, radians %f, x %f y %f", angle, z, x, y));
			
			sumX += x;
			sumY += y;
		}

		
		result = Math.atan2(sumX/n, sumY/n);
		// System.out.println(String.format("Mean x %f Mean y %f result radians %f, result degrees %f", sumX/n, sumY/n, result, Math.toDegrees(result)));
		return normalize((float)Math.toDegrees(result));
	}

}
