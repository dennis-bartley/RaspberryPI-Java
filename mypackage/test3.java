package mypackage;

public class test3 
{
	public static void main(String[] args) throws Exception 
	{
		Globals globals = Globals.get_globals();
		
		// WebServer server = new WebServer();
		MyHttpServer server = new MyHttpServer();
		GPS gps = new GPS();
		Navigator navigator = new Navigator();
		
		server.start();
		gps.start();
		navigator.start();
				
	}
}

	