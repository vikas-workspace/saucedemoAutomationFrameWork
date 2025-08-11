package com.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjects.HomePage;
import com.pageObjects.LoginPage;
import com.testBase.BaseClass;

public class TC001_LoginTest extends BaseClass{
	
	@Test
	public void verify_login()
	{
		logger.info("****  Starting TC001_LoginTest  ****");
		try {
		
		// Login Page	
		LoginPage lp= new LoginPage(driver);
		
		lp.setUserName(prop.getProperty("userName"));
		lp.setPassword(prop.getProperty("password"));
		lp.clickLogin();
		
		// Home Page
		HomePage homePage = new HomePage(driver);
   
		 boolean targetpage = homePage.isHomePageExists();
		 
		 Assert.assertTrue(targetpage);
	    }
	    catch(Exception e)
	    {
		   Assert.fail();
	    }
		
		logger.info("****  Finished TC001_LoginTest  ****");
	}

} 
