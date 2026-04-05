package com.amazon.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configReader {
	private static Properties prop;
	public configReader() {
		 prop= new Properties();
		 try {
			 FileInputStream fis = new FileInputStream("src/test/resources/Configuration/config.properties");
			 prop.load(fis);
		 }
		 catch(IOException io){
			 io.printStackTrace();
			 
		 }
		
	}
	
	public String getUrl() {
		return prop.getProperty("URL");
		}

	public String getBrowser() {
	
		return prop.getProperty("BROWSER");
	}
	
	public static long getGlobalWaitValue() {
		
		return Long.parseLong(prop.getProperty("GLOBALWAIT"));
	}
	public String getFieldsVerificationExcelName() {
		return prop.getProperty("FIELDS_VERIFICATION_EXCEL");
	}

}
