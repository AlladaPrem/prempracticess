package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	 private static Properties properties;

	    static {
	        try {
	            properties = new Properties();

	            String path = System.getProperty("user.dir") 
	                    + "/config.properties";

	            FileInputStream file = new FileInputStream(path);
	            properties.load(file);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    public static String getProperty(String key) {
	        return properties.getProperty(key);

	    }
}
