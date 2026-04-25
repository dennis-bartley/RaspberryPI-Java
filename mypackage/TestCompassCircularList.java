package mypackage;


public class TestCompassCircularList {
	
	public static void main(String[] args)
	{		
		CompassCircularList<Integer> alist = new CompassCircularList<>(5);
		
		alist.add(350);
		alist.add(340);
		alist.add(10);
		alist.add(20);
		alist.add(350);
		
		float m = alist.mean();
		System.out.println(m);
	}
}
		