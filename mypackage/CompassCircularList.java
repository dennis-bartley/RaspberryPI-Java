package mypackage;

import java.util.ArrayDeque;
import java.util.Deque;

public class CompassCircularList extends CircularList
{
	CompassCircularList(int size)
	{
		super(size);
	}
	
	/*
	 * The mean of compass headings is problematic when the values go between
	 * NW and NE... crossing from 300 to 020 for instance.
	 * 
	 * There are several ways to deal with this problem. One is to use their polar
	 * values... but that requires using sin, cos, and arctan which is relatively slow
	 * 
	 * For our application, if the values are between 270 and 090, we will rotate them
	 * 180 degrees, perform the calculation, then rotate the result back. It may not be perfect, 
	 * but good enough.
	 */
	float mean()
	{
		float n = this.size();
		float sum0 = 0;
		float sum1 = 0;
		boolean greaterThan270 = false;
		boolean lessThan90 = false;
		float result = 0;
		

		for (Double x : (Deque<Double>)this.getList())
		{
			float z = x.floatValue();
			
			if (z >= 270.0)
			{
				greaterThan270 = true;
			}
			if (z <= 90.0)
			{
				lessThan90 = true;
			}
			sum0 = sum0 + z;
			sum1 = sum1 + rotate(z, 180);
		}

		if (greaterThan270 & lessThan90)
		{
			/*
			 * This is the case where some values are between 270 and 090. Calculate the mean,
			 * and then rotate back
			 */
			
			float z = sum1/n;
			z  = rotate(sum1/n, -180);
			result = z;
			
		}
		else
		{
			result = sum0/n;
		}
		return normalize(result);
	}
	
	/*
	 * Rotate a heading 
	 */
	private float rotate(float x, float degrees)
	{
		float result = x + degrees;
		
		if (x < 0.0)
		{
			result = result + 360;
		}
		else if (result > 360)
		{
			result = result -360;
		}
		
		return result;
	}
	
	/*
	 * fix compass values less than 0 or greater than 360
	 */
	float normalize(float x)
	{
		float rc = x;
		if (x < 0)
		{
			rc = x + 360;
		}
		else if(x > 360)
		{
			rc = x - 360;
		}
		return rc;
	}
}