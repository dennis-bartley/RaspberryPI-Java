package mypackage;

public class Server {
	
	public static void main(String[] args)
	{
		Globals globals = Globals.get_globals();
		
		// Add any command line arguments to globals (e.g. port=8500)
		for (int i=0; i < args.length; i++)
		{
			String[] kv = args[i].split("=");
			if (kv.length == 2)
			{
				globals.Config.put(kv[0], kv[1]); 
			}
		}
		
		Logging logging = Logging.get_logging();
		logging.start();
			
		MyHttpServer server = new MyHttpServer();
		server.start();
		
		GPS gps = new GPS();
		gps.start();
		
		Navigator navigator = new Navigator();
		navigator.start();
		
		Compass compass = new Compass();
		compass.start();
	}
}
