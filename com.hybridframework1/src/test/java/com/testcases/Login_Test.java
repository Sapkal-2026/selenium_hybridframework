package com.testcases;

import static org.testng.Assert.assertEquals;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageobjects.HomePage;
import com.pageobjects.LoginPage;
import com.testbase.TestBase;

public class Login_Test extends TestBase {

	
	LoginPage lp;
	HomePage hm;
	
	@Test (priority = 1)
	public void verifyloginPagetitleTC() {
		lp=new LoginPage(driver);
		@Nullable
		String act_title = driver.getTitle();
		String exp_title = "OrangeHRM";
		
		Assert.assertEquals(act_title, exp_title);	
	}
	
	@Test (priority = 2)
	public void verifylogoTC() {
		Assert.assertTrue(lp.verifylogo());
		
	}
	
	
	@Test (priority = 3)
	public void login_TC() {
		
		LoginPage lp=new LoginPage(driver);
		
	//	lp.login("Admin","Admin@123" );
	hm=	lp.login(configdataprov.getusername(), configdataprov.getpassword());
	Assert.assertTrue(hm.dashboardDisplayed());	
	
	//driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
	
		
	}
}
