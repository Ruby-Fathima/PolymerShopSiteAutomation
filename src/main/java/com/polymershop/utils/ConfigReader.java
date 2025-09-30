package com.polymershop.utils;

import java.io.FileInputStream;
import java.util.Properties;


public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE = "src\\main\\resources\\config.properties";

    //block runs once when program starts to 
	static {
		properties = new Properties();

		try {
			FileInputStream file = new FileInputStream(CONFIG_FILE);
			properties.load(file);
			file.close();
		} catch (Exception e) {
			throw new RuntimeException("Failed to read config properties file");
		}
	}

	//method to get any property from config properties
   public static String getProperty(String key) {
		String value=properties.getProperty(key);
		
		if(value==null) {
		  throw new RuntimeException("Property not found: " + key);
		}
		return value;
   }
	
	public static void main(String[] args) {
		System.out.println(ConfigReader.getBrowser());
	}

   
	//convenience methods
	public static String getUrl() {
		return properties.getProperty("url");
	}

	public static String getBrowser() {
		return properties.getProperty("browser");
	}

	public static String getImplicitWait() {
		return properties.getProperty("implicit.wait");
	}

	public static String getExplicitWait() {
		return properties.getProperty("explicit.wait");
	}
	public static String getScreenshotPath() {
		return properties.getProperty("screenshot.path");
	}
}
