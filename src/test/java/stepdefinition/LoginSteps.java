package stepdefinition;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.Pages.LoginPage;
import com.qa.factory.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	private WebDriver driver = DriverFactory.getDriver();
	private LoginPage loginPage = new LoginPage(driver);
	
	//private LoginPage loginPage = new LoginPage(driver);
	
	private String title;
	
	@Given("user is on login page")
	public void user_is_on_login_page() {
		driver.get("https://www.saucedemo.com/");
	}

	@When("user gets the title of the home page")
	public void user_gets_the_title_of_the_home_page() {
		title = loginPage.getLoginpageTitle();
	    System.out.println(title);
	}

	@Then("page title should be {string}")
	public void page_title_should_be(String expectedTitle) {
		Assert.assertTrue(title.contains(expectedTitle));
	    
	}

	@When("user enters username {string}")
	public void user_enters_username(String username) {
	   loginPage.enterUserName(username);
	}

	@When("user enters password {string}")
	public void user_enters_password(String password) {
		loginPage.enterPassword(password);
	}

	@When("click on login button")
	public void click_on_login_button() {
	    loginPage.clickOnLogin();
	}

}
