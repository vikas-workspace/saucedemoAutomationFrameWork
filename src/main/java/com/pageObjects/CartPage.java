package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage{

	public CartPage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	// Page Objects
	
	@FindBy(xpath = "//div[@class='inventory_list']//div[1]//div[3]//button[1]")
	WebElement addToCartButton;
	
	@FindBy(xpath = "//*[name()='svg']")
	WebElement cartIcon;
	
	@FindBy(xpath= "//div[@class='inventory_item_name']")
	WebElement cartItemName;
	
	
	
	// Corresponding Methods 
	
	 public void addProductToCart() 
	 {
	    addToCartButton.click();
	 }

	 
	 public void openCart()
	 {
	    cartIcon.click();
	 }

	 
	 public boolean isProductInCart(String expectedProduct) 
	 {
	    return cartItemName.getText().equals(expectedProduct);
	 }

}
