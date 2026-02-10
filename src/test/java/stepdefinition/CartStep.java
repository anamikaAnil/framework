package stepdefinition;

import org.openqa.selenium.WebDriver;
import com.Pages.CartPage;
import com.qa.factory.DriverFactory;
import org.testng.Assert;

import io.cucumber.java.en.Then;

public class CartStep {
	
	private WebDriver driver = DriverFactory.getDriver();
	private CartPage cartpage = new CartPage(driver);
	
	@Then("user should be redirected to cart page")
	public void user_should_be_redirected_to_cart_page() {

	    String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("cart.html"), "User is not redirected to Cart page");	
	}

	@Then("cart page should display added product")
    public void cart_page_should_display_added_product() throws InterruptedException {
        Assert.assertTrue(
            cartpage.isProductDisplayedInCart(),
            "Added product is not displayed in Cart page"
        );
    }

	@Then("product price should be correct")
	public void product_price_should_be_correct() {
		Assert.assertTrue(
	            cartpage.isProductPriceDisplayed(),
	            "Product price is not displayed correctly"
	        );
	}

	@Then("product quantity should be {int}")
	public void product_quantity_should_be(Integer expectedQty) {
		 Assert.assertTrue(
		            cartpage.isProductQuantityCorrect(expectedQty),
		            "Product quantity is incorrect"
		        );
		    }
}

