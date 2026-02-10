package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;

public class LoginPage 
{
	private WebDriver driver;
	private By emailID = By.id("user-name");
	private By password = By.id("password");
	private By signInButton = By.id("login-button");
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	public String getLoginpageTitle()
	{
		return driver.getTitle();
	}
	public void enterUserName(String username)
	{
		driver.findElement(emailID).sendKeys(username);
	}
	public void enterPassword(String pwd)
	{
		driver.findElement(password).sendKeys(pwd);
	}
	public void clickOnLogin()
	{
		driver.findElement(signInButton).click();
	}
}
