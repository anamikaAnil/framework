package com.qa.factory;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverFactory 
{
//	public WebDriver driver;
//	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
//	public WebDriver init_driver(String browser)
//	{
//		if(browser.equals("chrome"))
//		{
//			tlDriver.set(new ChromeDriver());
//		}
//		else if(browser.equals("firefox"))
//		{
//			tlDriver.set(new FirefoxDriver());
//		}
//		else if(browser.equals("safari"))
//		{
//			tlDriver.set(new SafariDriver());
//		}
//		else
//		{
//			System.out.println("Give correct browser name");
//		}
//		getDriver().manage().deleteAllCookies();
//		getDriver().manage().window().maximize();
//		return getDriver();
//		
//	}
//	
//	public static WebDriver getDriver()
//	{
//		return tlDriver.get();
//	}
	 	private static WebDriver driver;
	 	
	    public static WebDriver initDriver() {
	    	ChromeOptions options = new ChromeOptions();

	    	Map<String, Object> prefs = new HashMap<String, Object>();

	    	// This is the key setting to stop the "Data Breach" pop-up
	    	prefs.put("profile.password_manager_leak_detection", false); 

	    	// Additional settings to disable the password manager entirely
	    	prefs.put("credentials_enable_service", false); 
	    	prefs.put("profile.password_manager_enabled", false);

	    	options.setExperimentalOption("prefs", prefs);

	    	return driver = new ChromeDriver(options);
	    }

	    public static WebDriver getDriver() {
	        return driver;
	    }
	

}
