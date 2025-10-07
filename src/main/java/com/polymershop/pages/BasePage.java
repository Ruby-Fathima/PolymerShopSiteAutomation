package com.polymershop.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.polymershop.managers.DriverManager;
import com.polymershop.utils.ConfigReader;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.SearchContext;

import com.polymershop.utils.LoggerUtil;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait wait;

	public BasePage(WebDriver driver) {
		this.driver = DriverManager.getDriver();
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(ConfigReader.getExplicitWait())));
		PageFactory.initElements(driver, this);
	}

	protected void click(WebElement element, String elementName) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
			element.click();
			LoggerUtil.info("Clicked element: " + elementName);
		} catch (Exception e) {
			LoggerUtil.error("Failed to click element: " + elementName);
			throw e;
		}
	}

	protected void type(WebElement element, String text, String elementName) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			element.clear();
			element.sendKeys(text);
			LoggerUtil.info("Successfully typed value as: " + text + " to element" + elementName);
		} catch (Exception e) {
			LoggerUtil.error("Failed to type " + text + " to element " + elementName);
			throw e;
		}
	}

	protected String getText(WebElement element, String elementName) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			String text = element.getText();
			LoggerUtil.info("Successfully read value as: " + text + " to element" + elementName);
			return text;
		} catch (Exception e) {
			LoggerUtil.error("Failed to read the value from element " + elementName);
			throw e;
		}
	}

	protected boolean isElementDisplayed(WebElement element, String elementName) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			boolean isDisplayed = element.isDisplayed();
			LoggerUtil.info("Successfully displayed element: " + elementName);
			return isDisplayed;
		} catch (Exception e) {
			LoggerUtil.error("Element not displayed " + elementName);
			throw e;
		}
	}

	protected void selectByVisibleText(WebElement element, String text, String elementName) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			new Select(element).selectByVisibleText(text);

			LoggerUtil.info("Selected Value: " + text + " from dropdown" + elementName);
		} catch (Exception e) {
			LoggerUtil.error("Failed to select: " + text + " from dropdown" + elementName);
			throw e;
		}
	}

	protected void scrollIntoView(WebElement element, String elementName) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true); ", element);

			LoggerUtil.info("Scrolled into view: " + elementName);

		} catch (Exception e) {
			LoggerUtil.error("Failed to scroll into view " + elementName);
			throw e;
		}
	}

	public SearchContext getPolymerShopShadowRoot() {
		int maxRetries = 3;
		int retryCount = 0;

		while (retryCount < maxRetries) {
			try {
				WebElement shopApp = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("shop-app")));
				return shopApp.getShadowRoot();
			} catch (NoSuchWindowException e) {
				retryCount++;
				if (retryCount == maxRetries) {
					LoggerUtil.error("Browser window lost after " + maxRetries + " retries");
					throw e;
				}
				LoggerUtil.warn("Browser window lost, retrying... Attempt " + retryCount);
				try {
					Thread.sleep(1000); // Wait 1 second before retry
				} catch (InterruptedException ie) {
					Thread.currentThread().interrupt();
				}
			}
		}
		throw new NoSuchWindowException("Failed to get shadow root after " + maxRetries + " attempts");
	}

}
