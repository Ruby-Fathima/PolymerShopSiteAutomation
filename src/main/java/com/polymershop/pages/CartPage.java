package com.polymershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.polymershop.utils.LoggerUtil;

public class CartPage extends BasePage {

	private JavascriptExecutor js;
	private static final String SHOP_CART_SELECTOR = "iron-pages > shop-cart";
	private static final String PRODUCT_LIST_SELECTOR = "div > div:nth-child(2) > div.list";
	private static final String TOTAL_PRICE_SELECTOR = "div > div:nth-child(2) > div.checkout-box > span";
	private static final String CHECKOUT_BUTTON_SELECTOR = "div > div:nth-child(2) > div.checkout-box > shop-button > a";
	private static final String EMPTY_CART_TEXT_SELECTOR = "div > div:nth-child(1) > p";

	public CartPage(WebDriver driver) {
		super(driver);
		this.js = (JavascriptExecutor) driver;
	}

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	// --- Helper Method ---

	public SearchContext getPolymerShopShadowRoot() {
		return shopAppHost.getShadowRoot();
	}

	public String productDetailsVisibleInCart() {
		WebElement shopCart = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CART_SELECTOR)));
		SearchContext cartRoot = shopCart.getShadowRoot();
		WebElement productDetail = wait.until(driver -> cartRoot.findElement(By.cssSelector(PRODUCT_LIST_SELECTOR)));
		return getText(productDetail, "Cart Product Details");
	}

	public void updateQuantity(int quantity) {
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		WebElement quantitySelect = (WebElement) js.executeScript("return document.querySelector(\"body > shop-app\")"
				+ ".shadowRoot.querySelector(\"iron-pages > shop-cart\")"
				+ ".shadowRoot.querySelector(\"div > div:nth-child(2) > div.list > shop-cart-item\")"
				+ ".shadowRoot.querySelector(\"#quantitySelect\")");

		quantitySelect.click();

		// WebElement option =
		// quantitySelect.findElement(By.cssSelector("option[value='" + quantity +
		// "']"));
		// click(option, "Quantity " + quantity);

		selectByVisibleText(quantitySelect, String.valueOf(quantity), "quantity updated");
		LoggerUtil.info("Updated quantity to: " + quantity);
	}

	public String getProductQuantity() {
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		WebElement quantitySelect = (WebElement) js.executeScript("return document.querySelector(\"body > shop-app\")"
				+ ".shadowRoot.querySelector(\"iron-pages > shop-cart\")"
				+ ".shadowRoot.querySelector(\"div > div:nth-child(2) > div.list > shop-cart-item\")"
				+ ".shadowRoot.querySelector(\"#quantitySelect\")");

		return quantitySelect.getAttribute("value");
	}

	public double getProductPrice() {
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		WebElement priceElement = (WebElement) js.executeScript("return document.querySelector(\"body > shop-app\")"
				+ ".shadowRoot.querySelector(\"iron-pages > shop-cart\")"
				+ ".shadowRoot.querySelector(\"div > div:nth-child(2) > div.list > shop-cart-item\")"
				+ ".shadowRoot.querySelector(\"div > div.detail > div.price\")");

		String priceText = getText(priceElement, "Product Price");
		return Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));
	}

	public double getCartTotal() {
		WebElement shopCart = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CART_SELECTOR)));
		SearchContext cartRoot = shopCart.getShadowRoot();
		WebElement totalPrice = cartRoot.findElement(By.cssSelector(TOTAL_PRICE_SELECTOR));

		String priceText = getText(totalPrice, "Cart Total");
		return Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));
	}

	public void proceedToCheckout() {
		WebElement shopCart = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CART_SELECTOR)));
		SearchContext cartRoot = shopCart.getShadowRoot();
		WebElement checkout = cartRoot.findElement(By.cssSelector(CHECKOUT_BUTTON_SELECTOR));
		click(checkout, "Checkout Button");
	}

	public void removeCartItem() {
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		WebElement removeButton = (WebElement) js.executeScript("return document.querySelector(\"body > shop-app\")"
				+ ".shadowRoot.querySelector(\"iron-pages > shop-cart\")"
				+ ".shadowRoot.querySelector(\"div > div:nth-child(2) > div.list > shop-cart-item\")"
				+ ".shadowRoot.querySelector(\"div > div.detail > paper-icon-button\")"
				+ ".shadowRoot.querySelector(\"#icon\")");
		click(removeButton, "Remove Item Button");
	}

	public String getEmptyCartMessage() {
		WebElement shopCart = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CART_SELECTOR)));
		SearchContext cartRoot = shopCart.getShadowRoot();
		WebElement emptyMessage = cartRoot.findElement(By.cssSelector(EMPTY_CART_TEXT_SELECTOR));
		return getText(emptyMessage, "Empty Cart Message");
	}
}

