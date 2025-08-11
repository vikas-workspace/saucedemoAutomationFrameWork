package com.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjects.HomePage;
import com.pageObjects.LoginPage;
import com.testBase.BaseClass;
import com.utilites.DataProviders;

public class TC002_LoginDDT extends BaseClass{
	
	 @Test(dataProvider = "LoginData", dataProviderClass=DataProviders.class )
	 public void verify_login(String username, String password, String exp) 
	 {
	     logger.info("****  Starting TC002_LoginDDT  ****");
		 try {
		 LoginPage lp = new LoginPage(driver);
	        lp.setUserName(username);
	        lp.setPassword(password);
	        lp.clickLogin();
	       
	       

	    // HomePage
	     HomePage homePage = new HomePage(driver);
	     boolean targetPage= homePage.isHomePageExists();
	        
	        if(exp.equalsIgnoreCase("Valid"))
	        {
	        	if(targetPage==true)
	        	{
	        		homePage.clickLogout();
	        		Assert.assertTrue(true);
	        		
	        	}
	        	else
	        	{
	        		Assert.assertTrue(false);
	        	}
	        }
	        
	        if(exp.equalsIgnoreCase("Invalid"))
	        {
	        	if(targetPage==true)
	        	{
	        		homePage.clickLogout();
	        		Assert.assertTrue(false);
	        	}
	        	else
	        	{
	        		Assert.assertTrue(true);
	        	}
	        }
	        
		 }
		 catch(Exception e)
	     {
	       Assert.fail();
	     }
		 
		   logger.info("****  Finished TC002_LoginDDT  ****");
		 }

	    
	    }


