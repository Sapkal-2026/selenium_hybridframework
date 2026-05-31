package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ConfigDataProvider {
	
	//+"\\src\\test\\resources\\config\\confin.properties";
	Properties prop;
	public ConfigDataProvider(String filename) {
		
		String currentworkdir=System.getProperty("user.dir")+"\\src\\test\\resources\\config\\";
	
		System.out.println(currentworkdir);
	
		
		
		try {
			File fs=new File(currentworkdir+filename+".properties");
			FileInputStream fins=new FileInputStream(fs);
			prop =new Properties();
			prop.load(fins);
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	
	
	public String getValue(String key) {
		return prop.getProperty(key);
	}

	public String getusername() {
		return prop.getProperty("Username");
	}
	
	public String getpassword() {
		return prop.getProperty("Password");
	}
	
	public String getUrl() {
		return prop.getProperty("url");
	}
	
	
	
public static void main(String[] args) {
	ConfigDataProvider configdataprov=new ConfigDataProvider("config");
	System.out.println(configdataprov.getusername());
	System.out.println(configdataprov.getpassword());
	System.out.println(configdataprov.getUrl() );
	
	
	System.out.println(configdataprov.getValue("Username") );
	System.out.println(configdataprov.getValue("Password") );
	System.out.println(configdataprov.getValue("url") );
	
	
//	System.out.println(currentworkdir);
	
}
	
	
	}
	
	


