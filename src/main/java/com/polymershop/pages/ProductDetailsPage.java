package com.polymershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends BasePage {

	JavascriptExecutor js = (JavascriptExecutor) driver;

	public ProductDetailsPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	// --- Helper Method ---

	private SearchContext getPolymerShopShadowRoot() {
		return shopAppHost.getShadowRoot();
	}

	public boolean productDetails() {

		try {
			WebElement shopDetail = wait.until(
					driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-detail")));
			SearchContext shadowRoot1 = shopDetail.getShadowRoot();

			WebElement productDetail = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#content > div")));

			return isElementDisplayed(productDetail, "Product Details is visible");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public String productDescription() {

		try {
			WebElement shopDetail = wait.until(
					driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-detail")));
			SearchContext shadowRoot1 = shopDetail.getShadowRoot();

			WebElement description = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#desc")));

			return getText(description, "Product Description");
		} catch (Exception e) {
			System.err.println("Product Description is not available " + e.getMessage());
		}
		return null;
	}

	public String selectSize(String size) {

		try {
			WebElement shopDetail = wait.until(
					driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-detail")));
			SearchContext shadowRoot1 = shopDetail.getShadowRoot();

			WebElement sizeSelect = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#sizeSelect")));

			WebElement option = sizeSelect.findElement(By.cssSelector("option[value='" + size + "']"));
			click(option, "Size " + size);
			return getText(option, "Selected size");
		} catch (Exception e) {
			System.err.println("Could not select size " + size + ". " + e.getMessage());
		}
		return size;
	}

	public void selectQuantity(int quantity) {

		try {
			WebElement shopDetail = wait.until(
					driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-detail")));
			SearchContext shadowRoot1 = shopDetail.getShadowRoot();

			WebElement quantitySelect = wait
					.until(driver -> shadowRoot1.findElement(By.cssSelector("#quantitySelect")));

			WebElement option = quantitySelect.findElement(By.cssSelector("option[value='" + quantity + "']"));
			click(option, "quantity " + quantity);

			click(option, "Number of product is selected");
			System.out.println("Set quantity to: " + quantity);
		} catch (Exception e) {
			System.err.println("Could not set quantity to " + quantity + ". " + e.getMessage());
		}
	}

	public void addToCart() {

		try {
			WebElement shopDetail = wait.until(
					driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-detail")));
			SearchContext shadowRoot1 = shopDetail.getShadowRoot();

			WebElement addToCartButton = wait
					.until(driver -> shadowRoot1.findElement(By.cssSelector("#content > div > shop-button > button")));

			click(addToCartButton, "Added to cart");

		} catch (Exception e) {
			System.err.println("Could not add to cart " + e.getMessage());
		}
	}

	public boolean IsImageVisible() {
		try {

			Thread.sleep(1000);

			WebElement ProductImage = (WebElement) js.executeScript("return document.querySelector(\"body > shop-app\")"
					+ ".shadowRoot.querySelector(\"iron-pages > shop-detail\")"
					+ ".shadowRoot.querySelector(\"#content > shop-image\")" + ".shadowRoot.querySelector(\"#img\")");

			isElementDisplayed(ProductImage, "Image is visible");

		} catch (Exception e) {
			System.err.println("Imqge is not visible " + e.getMessage());
		}
		return false;
	}

	public void selectCartorCheckout(String buttonToClick) {

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}

		switch (buttonToClick.toUpperCase()) {

		case "VIEW CART":
			try {

				WebElement viewCartButton = (WebElement) js
						.executeScript(" return document.querySelector(\"body > shop-app\")"
								+ ".shadowRoot.querySelector(\"shop-cart-modal\")"
								+ ".shadowRoot.querySelector(\"#viewCartAnchor > a\")");

				if (viewCartButton != null) {
					click(viewCartButton, "Navigate to cart Page");
				} else {
					System.out.println("VIEW CART button not found");
				}
			} catch (Exception e) {
				System.err.println("Error Clicking VIEW CART: " + e.getMessage());
			}
			break;

		case "CHECKOUT":
			try {

				WebElement CheckoutButton = (WebElement) js
						.executeScript("return document.querySelector(\"body > shop-app\")"
								+ ".shadowRoot.querySelector(\"shop-cart-modal\")"
								+ ".shadowRoot.querySelector(\"div:nth-child(3) > shop-button:nth-child(2) > a\")");

				if (CheckoutButton != null) {
					click(CheckoutButton, "Navigate to checkout Page");
				} else {
					System.err.println("CHECKOUT button not found");
				}
			} catch (Exception e) {
				System.err.println("Error CLicking CHECKOUT button: " + e.getMessage());
			}

			break;

		default:
			System.err.println("Invalid button specified: " + buttonToClick + "Must be VIEW CART or CHECKOUT");
			break;
		}
	}

	public void NavigateTocartbyCartIcon() {

		try {

			Thread.sleep(500);

			WebElement clickCartIcon = (WebElement) js
					.executeScript("return document.querySelector(\"body > shop-app\")"
							+ ".shadowRoot.querySelector(\"#header > app-toolbar > div.cart-btn-container > a > paper-icon-button\")"
							+ ".shadowRoot.querySelector(\"#icon\")");

			click(clickCartIcon, "Navigate to cart Page");

		} catch (Exception e) {
			System.err.println("Could not navigate to cart Page " + e.getMessage());
		}
	}

}
