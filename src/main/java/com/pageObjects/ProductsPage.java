package com.pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage extends BasePage {

	public ProductsPage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	// Page Objects
	
	@FindBy(xpath= "//select[@class='product_sort_container']")
	WebElement sortDropdown;
	
	@FindBy(xpath ="//div[@class=\"inventory_item_name\"]")
	List<WebElement> productNames;
	
	
	// Corresponding Methods 
	
	 public void sortByLowToHigh() 
	 {
	   Select select = new Select(sortDropdown);
	   select.selectByValue("lohi"); // Price (low to high)
	 }
	 
	// Captured the options from the dropDown
	 public List<String> getProductNames() 
	 {
		 
		 List<String> names = new ArrayList<>();
		 
	        for (WebElement product : productNames) {
	            names.add(product.getText());
	        }
	        return names;
	    }
	 
	 
	 }

