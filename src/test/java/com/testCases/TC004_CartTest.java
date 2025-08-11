package com.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjects.CartPage;
import com.pageObjects.LoginPage;
import com.pageObjects.ProductsPage;
import com.testBase.BaseClass;

public class TC004_CartTest extends BaseClass{

	
	@Test
	 public void verifyAddToCart()
	 {
		
		 logger.info("**** Starting TC004_CartTest  ****");
		 
		// Login Page
		LoginPage lp= new LoginPage(driver);
		logger.info("Providing customer details...");
		lp.setUserName(prop.getProperty("userName"));
		lp.setPassword(prop.getProperty("password"));
		lp.clickLogin();
		
		// Product Page
		ProductsPage productPage= new ProductsPage(driver);
		logger.info("Sorting products by price: Low to High.");
		productPage.sortByLowToHigh();
		logger.info("Products after sorting (Low to High): {}", productPage.getProductNames());
		
		
		
		// Cart Page
		CartPage cp= new CartPage(driver); 
		logger.info("Navigating to Cart Page.");
		
		logger.info("Adding product to cart.");
		cp.addProductToCart();
		
		logger.info("Opening cart to verify product.");
		cp.openCart();
		Assert.assertTrue(cp.isProductInCart("Sauce Labs Onesie"), "Product not found in cart");
		
		logger.info("**** Finished TC004_CartTest  ****");
	 }

}
