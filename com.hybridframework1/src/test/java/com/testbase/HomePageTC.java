package com.testbase;

import org.testng.annotations.Test;

import com.pageobjects.HomePage;
import com.pageobjects.LoginPage;

public class HomePageTC extends TestBase {

	HomePage hm;
	
	@Test
	public void logout() {
	hm=new LoginPage(driver).login(configdataprov.getusername(), configdataprov.getpassword());
	hm.logout();
	}
}
