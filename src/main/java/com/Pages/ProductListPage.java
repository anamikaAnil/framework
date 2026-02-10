package com.Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductListPage {

	private WebDriver driver;
	WebDriverWait wait;

    private By addToCart = By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']");
	private By cartIcon = By.xpath("//a[@class='shopping_cart_link']");
	private By cartPageTitle = By.xpath("//span[@class='title']");
	private By removeCartButton = By.xpath("//button[@id='remove-sauce-labs-backpack']");

	public ProductListPage(WebDriver driver)
	{
		this.driver=driver;
        new WebDriverWait(driver, Duration.ofSeconds(10));

	}
	public String getProductListTitle()
	{
		return driver.getTitle();
	}
	public void clickOnAddToCart() throws InterruptedException
	{
//		wait.until(ExpectedConditions.visibilityOfElementLocated(addToCart));
//        List<WebElement> buttons = driver.findElements(addToCart);
//        driver.findElements(addToCart).get(0).click();
////        //buttons.get(0).click();
		Thread.sleep(10000);
        driver.findElement(addToCart).click();
	}
	public int getCartCount() {

	    // If badge is not present → count is 0
	    if (driver.findElements(cartIcon).isEmpty()) {
	        return 0;
	    }

	    // Read text from badge
	    String countText = driver.findElement(cartIcon).getText();
	    return Integer.parseInt(countText);
	}

	    public void verifyCartCount(int expectedCount) {
	        int actualCount = getCartCount();
	        Assert.assertEquals(actualCount, expectedCount,
	                "Cart count mismatch");
	    }
	    
  /*  public void verifyAddToCartDisplayed() {
    	 Assert.assertTrue(driver.findElement(addToCart).isDisplayed(),
                 "Add to cart button is not displayed");
    	 }
    	 */
	public void verifyAddToCartButtonChangedToRemove()
    {
        // Add to cart button should NOT be visible
        boolean isAddButtonPresent = driver.findElements(addToCart).size() > 0;

        // Remove button SHOULD be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeCartButton));
        boolean isRemoveButtonPresent = driver.findElement(removeCartButton).isDisplayed();

        Assert.assertFalse(isAddButtonPresent,
                "Add to cart button is still visible");

        Assert.assertTrue(isRemoveButtonPresent,
                "Remove button is not visible");
        System.out.print("hello");
    }
    
    public void clickCartIcon() throws InterruptedException {
        driver.findElement(cartIcon).click();
        Thread.sleep(5000);
    }
    

  /*  public void verifyCartPageDisplayed() {
        Assert.assertTrue(driver.findElement(cartPageTitle).isDisplayed(),
                "Cart page is not displayed");
    }

	public void removeProductFromCart()
	{
		driver.findElement(removeCartButton).click();
	}
    public void verifyRemoveButtonDisplayed() {
    	Assert.assertTrue(driver.findElement(removeCartButton).isDisplayed(),
                "Remove button is not displayed");    }
    */
}

