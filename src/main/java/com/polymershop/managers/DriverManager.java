package com.polymershop.managers;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.polymershop.utils.ConfigReader;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverManager {

	public static WebDriver driver;

	private DriverManager() {
	};

	public static WebDriver getDriver() {
		if (driver == null) {
			String browser = ConfigReader.getBrowser();

			switch (browser.toLowerCase()) {

			case "chrome":
				WebDriverManager.chromedriver().setup();
				ChromeOptions chromeOptions = new ChromeOptions();
				chromeOptions.addArguments("--disable-notification");
				chromeOptions.addArguments("--start-minimized");
				driver = new ChromeDriver(chromeOptions);
				break;

			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				FirefoxOptions firefoxOptions = new FirefoxOptions();
				firefoxOptions.addArguments("--start--maximized");
				firefoxOptions.addArguments("--disable-notification");
				firefoxOptions.addArguments("--disable-extensions");
				
				firefoxOptions.addPreference("dom.ipc.processCOunt", 1);
				driver = new FirefoxDriver(firefoxOptions);
				break;

			case "edge":
				WebDriverManager.edgedriver().setup();
				EdgeOptions edgeOptions = new EdgeOptions();
				edgeOptions.addArguments("--disable-notification");
				edgeOptions.addArguments("--start-minimized");
				driver = new EdgeDriver(edgeOptions);
				break;

			default:
				throw new IllegalArgumentException("Unsupported browser: " + browser);
			}
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			driver.manage().window().maximize();
			driver.manage().deleteAllCookies();
		}
		return driver;
	}

	public static void quitDriver() {
		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}
