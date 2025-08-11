package com.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjects.LoginPage;
import com.pageObjects.ProductsPage;
import com.testBase.BaseClass;

public class TC003_ProductFilterTest extends BaseClass {
	
	
	@Test
	public void verifyProductFilterLowToHigh() 
	{
		logger.info("****  Starting TC003_ProductFilterTest  ****");
		
		// Login Page
		LoginPage lp= new LoginPage(driver);
		logger.info("Providing customer details...");
		lp.setUserName(prop.getProperty("userName"));		
		lp.setPassword(prop.getProperty("password"));
		
		logger.info("Click on login button...");
		lp.clickLogin();
		
		
		// Product Page
		ProductsPage productPage= new ProductsPage(driver);
		logger.info("Sorting products by price: Low to High.");
		productPage.sortByLowToHigh();
		
		logger.info("Products after sorting (Low to High): {}", productPage.getProductNames());
		
        Assert.assertTrue(productPage.getProductNames().size() > 0, "Product list should not be empty.");
        logger.info("Verified: Product list is not empty after sorting.");
        
        
        
        logger.info("****  Finished TC003_ProductFilterTest  ****");
    
	}


}
