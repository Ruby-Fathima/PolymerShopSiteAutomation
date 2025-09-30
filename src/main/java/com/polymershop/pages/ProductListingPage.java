package com.polymershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductListingPage extends BasePage {

	JavascriptExecutor js = (JavascriptExecutor) driver;

	public ProductListingPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	// --- Helper Method ---

	private SearchContext getPolymerShopShadowRoot() {
		return shopAppHost.getShadowRoot();
	}
	public String availableItems() {

		try {
			WebElement shopList = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-list")));
			SearchContext shadowRoot1 = shopList.getShadowRoot();
			
			WebElement NumberofItems = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("header > span")));

			return getText(NumberofItems, "The number of items Present");
		} 
		
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public String getProductTitle(int index) {

		try {
			Thread.sleep(1000);

			String productTitle = String.format("return document.querySelector(\"body > shop-app\")"
					+ ".shadowRoot.querySelector(\"iron-pages > shop-list\")"
					+ ".shadowRoot.querySelector(\"ul > li:nth-child(%d) > a > shop-list-item\")."
					+ "shadowRoot.querySelector(\"div\")", index);

			WebElement getProduct = (WebElement) js.executeScript(productTitle);
			return getText(getProduct, " is the Product name");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return null;
	}

	public double getProductPrice(int price) {

		try {
			Thread.sleep(1000);
			String priceValue = String.format("return document.querySelector(\"body > shop-app\")."
					+ "shadowRoot.querySelector(\"iron-pages > shop-list\")."
					+ "shadowRoot.querySelector(\"ul > li:nth-child(%d) > a > shop-list-item\")."
					+ "shadowRoot.querySelector(\"span\")", price);

			WebElement productPrice = (WebElement) js.executeScript(priceValue);
			
			String priceInString=getText(productPrice," Price of the Product");
			String cleanPrice= priceInString.replaceAll("[^0-9.]", "");
			Double.parseDouble(cleanPrice);
			
		} catch (InterruptedException e) {
			System.err.println("Error converting price from String to Double" + e.getMessage());
			 e.printStackTrace();
		}
		return 0.0;
	}

	public void scrollIntoViewProducts() {

		try {
			Thread.sleep(1000);

			WebElement scrollProductPage = (WebElement) js
					.executeScript("return document.querySelector(\"body > shop-app\")"
							+ ".shadowRoot.querySelector(\"iron-pages > shop-list\")"
							+ ".shadowRoot.querySelector(\"ul\")");

			scrollIntoView(scrollProductPage, " scroll the items");
			js.executeScript("window.scrollBy(0,10000)");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public void clickProductImage(int index) {

		try {
			Thread.sleep(1000);
			String Image = String.format(
					"return document.querySelector(\"body > shop-app\")"
							+ ".shadowRoot.querySelector(\"iron-pages > shop-list\")"
							+ ".shadowRoot.querySelector(\"ul > li:nth-child(%d) > a > shop-list-item\")"
							+ ".shadowRoot.querySelector(\"shop-image\")." + "shadowRoot.querySelector(\"#img\")",
					index);

			WebElement productImage = (WebElement) js.executeScript(Image);
			click(productImage, "Navigate to Product Detail Page");

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public void clickProductTitle(int index) {

		try {
			Thread.sleep(1000);
			String productName = String.format("return document.querySelector(\"body > shop-app\")"
					+ ".shadowRoot.querySelector(\"iron-pages > shop-list\")"
					+ ".shadowRoot.querySelector(\"ul > li:nth-child(1) > a > shop-list-item\")."
					+ "shadowRoot.querySelector(\"div\")", index);

			WebElement productTitle = (WebElement) js.executeScript(productName);
			click(productTitle, "Navigate to Product Detail Page");

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
