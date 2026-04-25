package mypackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class UpdateConfig
{
// update config values

	String HTMLTemplate = "";
	Globals globals;

  public UpdateConfig()
  {
	  this.globals = globals.get_globals();
 
      try
      {
          File file = new File("updateConfig.html");
          FileReader fr = new FileReader(file);
          BufferedReader br = new BufferedReader(fr);
          String line;
          while ((line = br.readLine()) != null)
          {
          	this.HTMLTemplate += line;
          }
          br.close();
      }
      catch(Exception e)
      {
      	System.out.println(e);
          HTMLTemplate = "<br>Welcome to PlanxtyPI 1<br>";
       }
  }
  
  String update()
  {
	String html = this.HTMLTemplate;  
	ArrayList<String> sortedEntries = new ArrayList<String>();
	for (String key : globals.Config.keySet())
	{
		sortedEntries.add(key);
	}
	Collections.sort(sortedEntries);
      
      String entryList = "";
      for (String entryName : sortedEntries)
      {
      	String selected = "";
      	entryList += String.format("<option%s>%s</option>",  selected, entryName);
      }
      
      html = html.replace("%entries", entryList);
      
      return html;
  }
  
  String setConfigValue(HashMap<String, String> form, String hostname)
  {
	  String name = form.get("configName");
	  String value = form.get("value");
	  String type = "";
	  
		try
		{
			Object currentValue = globals.Config.get(name);
			if (currentValue == null)
			{
				return name + " is not defined"; 
			}
			
			if (currentValue instanceof String)
			{
				type = "String";
				globals.Config.put(name, value);
			}
			else if (currentValue instanceof Integer)
			{
				type = "Integer";
				globals.Config.put(name, Integer.valueOf(value));
			}
			else if (currentValue instanceof Double)
			{
				type = "Double";
				globals.Config.put(name, Double.valueOf(value));
			}
			else
			{
				return "Don't understand the type of " + name; 
			}
			
			return name + " set to " + value;
		}
		catch(Exception e)
		{
			return value + " is invalid format for " + type + " " + name;
		}
  }
      
      
  }
      