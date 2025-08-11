package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	// Page Objects
	
	 @FindBy(xpath = "//div[@class='peek']")
	  WebElement homePageLogo;
	 
	 @FindBy(xpath= "//button[normalize-space()='Open Menu']")
	 WebElement menuBtn;
	 
	 @FindBy(xpath ="//a[@id='logout_sidebar_link']")
	 WebElement lnkLogout;
	

	 
	 
	 
	 public boolean isHomePageExists()
		{
			try 
			{
			return	(homePageLogo.isDisplayed());
		    } 
			catch (Exception e) 
			{
				return false;
			}
		}
	 
	 public void clickLogout()
	 {
		 menuBtn.click();
		 
		 lnkLogout.click();
		 
	 }
	 
	
}
