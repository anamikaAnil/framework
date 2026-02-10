package stepdefinition;

import org.testng.Assert;

import org.openqa.selenium.WebDriver;

import com.Pages.ProductListPage;
import com.qa.factory.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductListPageSteps {
	
	private WebDriver driver = DriverFactory.getDriver();
	private ProductListPage Productlistpage = new ProductListPage(driver);
	
	@Given("user is on Product List page")
	public void user_is_on_product_list_page() 
	{
	
		System.out.print("hello");
	}

	@Then("product list should be displayed")
	public void product_list_should_be_displayed() {
	  
	}

	@When("user adds product to the cart")
	public void user_adds_product_to_the_cart() throws InterruptedException {
		Productlistpage.clickOnAddToCart();
		System.out.print("Hello1");
	}

	@Then("cart icon should display item count as {int}")
	public void cart_icon_should_display_item_count_as(Integer count) {
		Productlistpage.verifyCartCount(count);

	}

	@Then("Add to cart button should change to Remove")
	public void add_to_cart_button_should_change_to_remove() {
		Productlistpage.verifyAddToCartButtonChangedToRemove();

	}
	@When("user clicks on cart icon")
	public void user_clicks_on_cart_icon() throws InterruptedException {
		Productlistpage.clickCartIcon();
	}
	
	/*@Then("cart page should be displayed")
	public void cart_page_should_be_displayed() {
		Productlistpage.verifyCartPageDisplayed();

	}

	@When("user removes the product from the cart")
	public void user_removes_the_product_from_the_cart() {
		Productlistpage.removeProductFromCart();

	}

	@Then("Add to cart button should be displayed for the removed product")
	public void add_to_cart_button_should_be_displayed_for_the_removed_product() {
	   
	}
*/

}
