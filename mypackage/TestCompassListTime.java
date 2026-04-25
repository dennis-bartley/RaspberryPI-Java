package mypackage;
import java.time.Instant;
import java.time.Duration;

public class TestCompassListTime {
	
	public static void main(String[] args)
	{		
		CompassCircularList alist = new CompassCircularList2(5);
		
		alist.add(350);
		alist.add(340);
		alist.add(10);
		alist.add(20);
		alist.add(350);
		
		long startTime = System.currentTimeMillis();
		float m = -1;
		for (int i = 0; i < 1000; i++)
		{
			m = alist.mean();
		}
		long delta = System.currentTimeMillis() - startTime;
		
		System.out.println(delta);
		System.out.println(m);
	}
}
