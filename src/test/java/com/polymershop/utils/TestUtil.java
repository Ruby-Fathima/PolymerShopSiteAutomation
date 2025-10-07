package com.polymershop.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;


import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestUtil {
	public static void captureScreenshot(WebDriver driver, String testName) {
		try {
			String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
			String screenshotName = testName + "_" + timestamp + ".png";

			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenshot, new File(ConfigReader.getProperty("screenshot.path") + screenshotName));

			LoggerUtil.info("Screenshot captured: " + screenshotName);
		} catch (IOException e) {
			LoggerUtil.error("Failed to capture screenshot: " + e.getMessage());
		}
	}
	 public static void setTimeouts(WebDriver driver) {
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(ConfigReader.getImplicitWait())));
	        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(ConfigReader.getImplicitWait())));
	        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(20));
	    }

	    public static void waitForPageLoad(WebDriver driver) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
	    }
	}

