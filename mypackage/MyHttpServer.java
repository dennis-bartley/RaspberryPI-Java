package mypackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import com.sun.net.httpserver.*;
import java.util.Map.Entry;

public class MyHttpServer extends Thread
{
	public void start()
	{
		Globals globals = Globals.get_globals();
		try
		{
			int port = 8500;
			String urlPort = (String)globals.Config.get("port"); 
			if (urlPort != null)
			{
				port = Integer.valueOf(urlPort);
			}
			
			System.out.println(String.format("Starting HTTP Server on port %d", port));
			
			HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
			HttpContext context = server.createContext("/");
		    context.setHandler(MyHttpServer::handleRequest);
		    
		    server.start();
		}
		catch (Exception e)
		{
			System.out.println("Cannot start HTTP server: " + e);
			System.exit(-1);
		}
	}


	public static void handleRequest(HttpExchange exchange)
	{
		String method = exchange.getRequestMethod();
		Headers headers = exchange.getRequestHeaders();
		
		/*
		for (Entry<String, List<String>> entry : headers.entrySet())
		{
			System.out.println("Entry " + entry.getKey() + " : " + entry.getValue());
		}
		*/
		
		
		URI uri  = exchange.getRequestURI();		
		String host = headers.getFirst("Host");
		aResult response;
		switch(method)
		{
		case "GET":
			GetRequestProcessor getProcessor = new GetRequestProcessor();
			response = getProcessor.process(uri.getPath(), uri.getQuery(), host);
			break;
			
		case "POST":
			try
			{
				InputStream is = exchange.getRequestBody();
				byte[] bytes = is.readAllBytes();
				String str = new String(bytes, StandardCharsets.UTF_8);
				
				// str is in the form of: arg=value&formName<name of form>
				// construct a map of key/value pairs
				String[] pairs = str.split("&");
				HashMap<String, String> form = new HashMap<String, String>();
				for  (String pair : pairs)
				{
					String[] kv = pair.split("=");
					if (kv.length > 1)
					{
						form.put(kv[0],  kv[1]);
					}
					else
					{
						form.put(kv[0],  null);
					}
					
				}
				
				PostRequestProcessor postProcessor = new PostRequestProcessor(); 
				response = postProcessor.process(form, host);
			}
			catch(Exception e)
			{
				System.out.println("MyHttpServer caught: " + e);
				e.printStackTrace();
				response = new aResult(500, "Internal error");
			}

			
			break;
			
		default:
			response = new aResult(404, "Not found");
		}
		
	    OutputStream out = exchange.getResponseBody();
		
		int responseLength = response.getResponse().length();
		try
		{
			// System.out.println("Sending response");
			Headers responseHeaders = exchange.getResponseHeaders();
			responseHeaders.set("Content-Type", "text/html");
			exchange.sendResponseHeaders(200, 0);
			
	        out.write(response.getResponse().getBytes());
	        out.close();
		}
		catch (Exception e)
		{
			System.out.println("MyHttpServer handleRequest caught: " + e);
		}
	}
}
