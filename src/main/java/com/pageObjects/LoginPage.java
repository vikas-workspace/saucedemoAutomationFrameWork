package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	// Page Objects
	
	 @FindBy(id = "user-name")
	  WebElement username;

	 @FindBy(id = "password")
	 WebElement password;

	 @FindBy(id = "login-button")
	 WebElement loginBtn;
	
	// Corresponding Methods 
	 
	 public void setUserName(String userName) 
	 {

		 username.sendKeys(userName);
	 }

	 public void setPassword(String pwd)
	{
			password.sendKeys(pwd);
	}
			
	public void clickLogin()
	{
			loginBtn.click();
	}
	 

}
