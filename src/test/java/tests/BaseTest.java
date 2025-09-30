package tests;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.polymershop.managers.DriverManager;
import com.polymershop.utils.ConfigReader;
import com.polymershop.utils.LoggerUtil;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void setUp() {
		LoggerUtil.info("Setting up test.....");

		driver = DriverManager.getDriver();
		driver.get(ConfigReader.getUrl());
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	
		LoggerUtil.info("Browser launched and navigated to: " + ConfigReader.getUrl());
		
	}

	@AfterMethod
	public void tearDown() {
		if (driver == null) {
			DriverManager.quitDriver();
			LoggerUtil.info("Browser Closed");

		}
		
	}
}