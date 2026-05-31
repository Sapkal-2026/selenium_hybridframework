package com.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageobjects.HomePage;
import com.pageobjects.LoginPage;
import com.testbase.TestBase;
import com.utility.ExcelDataProvider;

public class LoginTC01 extends TestBase {

	@Test
	public void login() {
		
		LoginPage lp=new LoginPage(driver);
		HomePage hm= lp.login(ExcelDataProvider.getStringCellData("login", 1, 0), ExcelDataProvider.getStringCellData("login", 1, 1));
		
		Assert.assertTrue(hm.dashboardDisplayed());
		
		hm.logout();
	}
	
}
