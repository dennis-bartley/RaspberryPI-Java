package mypackage;

public class CMPS14 extends CMPS12 
{
	public double	getBoschHeading()
	{
		// The CMPS14 does not have the Bosch heading feature, so simply return the heading in 10ths of a degree
		double heading = this.getHeading();
		return heading;
	}
}
