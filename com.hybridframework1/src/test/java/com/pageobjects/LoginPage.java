package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	 WebDriver driver;
	
	
    @FindBy(name="username") 
    @CacheLookup
    WebElement txt_username;	
    @FindBy(name="password") 
    @CacheLookup
    WebElement txt_password;	
    @FindBy(xpath="//button[@type='submit']")
    @CacheLookup
    WebElement btn_login;
	
    @FindBy(xpath="//*[@alt='company-branding']")WebElement logo;
    
    
    public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
    
    public boolean verifylogo() {
    	try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	return logo.isDisplayed();
    }
    
    public HomePage login(String username,String password) {
    	try {
    	txt_username.clear();  
    	txt_username.sendKeys(username);
    	txt_password.clear();
    	txt_password.sendKeys(password);
    	btn_login.click();
    	return new HomePage(driver);
    	
    	}catch(Exception e)
    	{
    		e.printStackTrace();
    		return null;
    	}
    }
	
}