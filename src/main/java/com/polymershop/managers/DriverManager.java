package com.polymershop.managers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverManager {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	private DriverManager() {
	};

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static WebDriver setDriver(String browser) {
		if (driver.get() == null) {

			switch (browser.toLowerCase()) {

			case "chrome":
				WebDriverManager.chromedriver().setup();
				ChromeOptions chromeOptions = new ChromeOptions();
				chromeOptions.addArguments("--disable-notification");
				chromeOptions.addArguments("--start-minimized");
				driver.set(new ChromeDriver(chromeOptions));
				break;

			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				FirefoxOptions firefoxOptions = new FirefoxOptions();
				firefoxOptions.addArguments("--start--minimized");
				firefoxOptions.addArguments("--disable-notification");
				firefoxOptions.addArguments("--disable-extensions");

				driver.set(new FirefoxDriver(firefoxOptions));
				break;

			case "edge":
				WebDriverManager.edgedriver().setup();
				EdgeOptions edgeOptions = new EdgeOptions();
				edgeOptions.addArguments("--disable-notification");
				edgeOptions.addArguments("--start-minimized");
				driver.set(new EdgeDriver(edgeOptions));
				break;

			default:
				throw new IllegalArgumentException("Unsupported browser: " + browser);
			}

		}
		return driver.get();
	}

	public static void quitDriver() {
		if (driver.get() != null) {
			driver.get().quit();
			driver.remove();

		}
	}
}
