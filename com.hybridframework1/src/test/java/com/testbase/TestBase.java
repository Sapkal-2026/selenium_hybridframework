package com.testbase;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.utility.ConfigDataProvider;
import com.utility.ExcelDataProvider;

public class TestBase {
	
	
	protected static WebDriver  driver;
	public static ConfigDataProvider configdataprov;
	public static ExcelDataProvider excelDataProvider;
	
	@BeforeSuite
	public void init() {
		configdataprov=new ConfigDataProvider("config");
		excelDataProvider=new ExcelDataProvider("OrangeHrm");
	}
	
	@BeforeTest
	@Parameters("browser") 
	public void setUp(@Optional ("chrome") String BrowserType){
		
		switch(BrowserType.toLowerCase())
		{
		case "chrome" : driver=new ChromeDriver();
		break;
	//	case "edge" : driver=new EdgeDriver();
	//	break;
	//	case "firefox" : driver=new FirefoxDriver();
//		break;
		}
		
		driver=new ChromeDriver();
	//	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.get(configdataprov.getUrl());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}	
/*	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	*/	
	@Test
	public void test() {
	}
}
