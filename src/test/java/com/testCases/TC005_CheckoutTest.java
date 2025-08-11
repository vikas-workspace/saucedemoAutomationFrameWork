package com.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjects.CartPage;
import com.pageObjects.CheckoutPage;
import com.pageObjects.LoginPage;
import com.pageObjects.ProductsPage;
import com.testBase.BaseClass;

public class TC005_CheckoutTest extends BaseClass{
	
	@Test
	public void verifyCheckoutProcess()
	{
		 logger.info("**** Starting  TC005_CheckoutTest ****");
		
		// Login Page
		LoginPage lp= new LoginPage(driver);
		logger.info("Navigating to Login Page and entering credentials.");
		lp.setUserName(prop.getProperty("userName"));
		lp.setPassword(prop.getProperty("password"));
		lp.clickLogin();
		
		
		// Product Page
		logger.info("Navigating to Products Page.");
	    logger.info("Sorting products by price: Low to High.");
		ProductsPage productPage= new ProductsPage(driver);
		productPage.sortByLowToHigh();
		
		
		// Cart Page
		logger.info("Navigate to cart.....");
		
		CartPage cp= new CartPage(driver); 
		cp.addProductToCart();
		
		logger.info("Opening cart to verify product.");
		cp.openCart();
		Assert.assertTrue(cp.isProductInCart("Sauce Labs Onesie"), "Product not found in cart");
		
		logger.info("'Sauce Labs Onesie' successfully verified in cart.");
		
		// Checkout Page
	    logger.info("Proceeding to checkout with FirstName, LastName, Postal Code");

		CheckoutPage ckp= new CheckoutPage(driver);
		ckp.proceedToCheckout( randomString() ,  randomString() , randomNumber() );
		logger.info("Validating order completion.");
		Assert.assertTrue(ckp.isOrderSuccessful(), "Order not completed successfully");
		
		logger.info("**** Finished TC005_CheckoutTest  ****");
	}

}
