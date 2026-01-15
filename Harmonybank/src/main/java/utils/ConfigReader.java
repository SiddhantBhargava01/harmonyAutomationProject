package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties prop;
	
	static {
		
		try {
			
			FileInputStream file = new FileInputStream("src/test/resources/config.properties");
			
			prop = new Properties();     //Memory was allocated where the key–value pairs will be stored
			
			prop.load(file);
			
		}
		
		catch(IOException e){
			
			e.printStackTrace();
		}
	}
	
	 public static String getProperty(String key) {
	        return prop.getProperty(key);
	    }
	}