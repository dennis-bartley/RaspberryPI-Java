package mypackage;

public class aResult
{
	int code;
	String response;
	
	public aResult(int aCode, String str)
	{
		this.code = aCode;
		this.response = str;
	}
	
	public int getCode()
	{
		return this.code;
	}
	
	public String getResponse()
	{
		return this.response;
	}
}

