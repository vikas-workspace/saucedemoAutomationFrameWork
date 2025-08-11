package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage{

	public CheckoutPage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	// Page Objects
	
	@FindBy(xpath= "//a[text()='CHECKOUT']")
	WebElement checkoutButton;
	
	@FindBy(id = "first-name")
	WebElement firstNameField;

	@FindBy(id = "last-name")
	WebElement lastNameField;

	@FindBy(id = "postal-code")
	WebElement postalCodeField;
	
	@FindBy(xpath= "//input[@value='CONTINUE']")
    WebElement continueButton;
	
	@FindBy(xpath= "//a[text()='FINISH' and @class='btn_action cart_button']")
	WebElement finishButton;

	@FindBy(xpath= "//h2[normalize-space()='THANK YOU FOR YOUR ORDER']")
	WebElement successMessage;

	// Corresponding Methods
	
	public void proceedToCheckout(String firstName, String lastName, String postalCode) 
	{
       checkoutButton.click();
       firstNameField.sendKeys(firstName);
       lastNameField.sendKeys(lastName);
       postalCodeField.sendKeys(postalCode);
       continueButton.click();
       finishButton.click();
    }
	
	public boolean isOrderSuccessful() 
	{
      return successMessage.isDisplayed();
    }

}
