package com.Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Then;

public class CartPage {

	private WebDriver driver;
	WebDriverWait wait;
	
	private By cartListItems = By.xpath("//div[@class='cart_item']");
	private By productListPrices  = By.xpath("//div[@class='item_pricebar']");
	private By productListQty = By.xpath("//div[@class='cart_quantity']");
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
        new WebDriverWait(driver, Duration.ofSeconds(10));

	}
	public boolean isProductDisplayedInCart() throws InterruptedException
	{
		 	List<WebElement> cartItems = driver.findElements(cartListItems);
	        return cartItems.size() > 0;
		  
	}
	
	public void printCartItems() {
	    List<WebElement> items = driver.findElements(cartListItems);

	    System.out.println("---- CART ITEMS ----");
	    for (WebElement item : items) {
	        System.out.println("Product Name: " + item.getText());
	    }
	}


    // ✅ price visible
    public boolean isProductPriceDisplayed() {
    	List<WebElement> productPrices = driver.findElements(productListPrices);

    	return productPrices.size() > 0 && productPrices.get(0).isDisplayed();

    }
    
    public void printProductPrices() {
        List<WebElement> prices = driver.findElements(productListPrices);

        System.out.println("---- PRODUCT PRICES ----");
        for (WebElement price : prices) {
            System.out.println("Price: " + price.getText());
        }
    }

    // ✅ quantity validation
    public boolean isProductQuantityCorrect(int expectedQty) {
    	List<WebElement> productQty = driver.findElements(productListQty);
    	  for (WebElement qty : productQty) {
    	        int actualQty = Integer.parseInt(qty.getText());
    	        if (actualQty == expectedQty) {
    	            return true;
    	        }
    	    }
    	    return false;
    	
  
    }
    public void printProductQuantities() {
        List<WebElement> quantities = driver.findElements(productListQty);

        System.out.println("---- PRODUCT QUANTITIES ----");
        for (WebElement qty : quantities) {
            System.out.println("Quantity: " + qty.getText());
        }
    }
}
