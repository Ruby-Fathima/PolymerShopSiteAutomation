package com.polymershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

	JavascriptExecutor js = (JavascriptExecutor) driver;

	public CartPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	// --- Helper Method ---

	private SearchContext getPolymerShopShadowRoot() {
		return shopAppHost.getShadowRoot();
	}

	public String productDetailsVisible() {
		try {

			WebElement shopcart = wait
					.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-cart")));
			SearchContext shadowRoot1 = shopcart.getShadowRoot();

			WebElement productDetail = wait
					.until(driver -> shadowRoot1.findElement(By.cssSelector("div > div:nth-child(2) > div.list")));
			return getText(productDetail, "Product Details is visible");
		}

		catch (Exception e) {
			System.err.println("Product Details is not visible " + e.getMessage());
		}
		return null;
	}

	public void changeQuantity(int quantity) {

		try {

			WebElement quantitySelect = (WebElement) js
					.executeScript("return document.querySelector(\"body > shop-app\")"
							+ ".shadowRoot.querySelector(\"iron-pages > shop-cart\")"
							+ ".shadowRoot.querySelector(\"div > div:nth-child(2) > div.list > shop-cart-item\")"
							+ ".shadowRoot.querySelector(\"#quantitySelect\")");

			WebElement option = quantitySelect.findElement(By.cssSelector("option[value='" + quantity + "']"));
			click(option, "quantity " + quantity);

			click(option, "Number of product selected");
			System.out.println("Set quantity to: " + quantity);

		} catch (Exception e) {
			System.err.println("Could not set quantity to " + quantity + ". " + e.getMessage());
		}
	}

	public double productPrice() {

		try {
			Thread.sleep(500);

			WebElement price = (WebElement) js.executeScript("return document.querySelector(\"body > shop-app\")"
					+ ".shadowRoot.querySelector(\"iron-pages > shop-cart\")"
					+ ".shadowRoot.querySelector(\"div > div:nth-child(2) > div.list > shop-cart-item\")"
					+ ".shadowRoot.querySelector(\"div > div.detail > div.price\") ");

			String priceInString = getText(price, " Price of the Product");
			String cleanPrice = priceInString.replaceAll("[^0-9.]", "");
			Double.parseDouble(cleanPrice);

		} catch (InterruptedException e) {
			System.err.println("Error converting price from String to Double" + e.getMessage());
			e.printStackTrace();
		}
		return 0.0;
	}

	public double cartTotalPrice() {

		try {

			WebElement shopcart = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-cart")));
			SearchContext shadowRoot1 = shopcart.getShadowRoot();

			WebElement totalPrice = shadowRoot1
					.findElement(By.cssSelector("div > div:nth-child(2) > div.checkout-box > span"));

			String priceInString = getText(totalPrice, " Price of the Product");
			String cleanPrice = priceInString.replaceAll("[^0-9.]", "");
			Double.parseDouble(cleanPrice);

		}

		catch (Exception e) {
			System.err.println("Error converting price from String to Double" + e.getMessage());
			e.printStackTrace();
		}
		return 0.0;
	}

	public void checkoutButton() {

		try {
			WebElement shopcart = wait
					.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-cart")));
			SearchContext shadowRoot1 = shopcart.getShadowRoot();

			WebElement checkout = shadowRoot1
					.findElement(By.cssSelector("div > div:nth-child(2) > div.checkout-box > shop-button > a"));

			click(checkout, "Navigate to checkout page");
		}

		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void removeItem() {

		try {
			Thread.sleep(500);

			WebElement itemRemove = (WebElement) js.executeScript("return document.querySelector(\"body > shop-app\")"
					+ ".shadowRoot.querySelector(\"iron-pages > shop-cart\")"
					+ ".shadowRoot.querySelector(\"div > div:nth-child(2) > div.list > shop-cart-item\")"
					+ ".shadowRoot.querySelector(\"div > div.detail > paper-icon-button\")"
					+ ".shadowRoot.querySelector(\"#icon\")");

			click(itemRemove, "Product is removed");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public String cartEmptyText() {

		try {
			WebElement shopcart = wait
					.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-cart")));
			SearchContext shadowRoot1 = shopcart.getShadowRoot();

			WebElement cartEmpty = shadowRoot1.findElement(By.cssSelector("div > div:nth-child(1) > p"));

			return getText(cartEmpty, "Product Details is visible");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
