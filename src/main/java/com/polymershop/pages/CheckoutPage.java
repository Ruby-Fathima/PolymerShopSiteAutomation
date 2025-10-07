package com.polymershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

	private static final String SHOP_CHECKOUT_SELECTOR = "iron-pages > shop-checkout";
	private static final String CHECKOUT_FORM_HEADER = "#checkoutForm > form > header > h1";
	private static final String ORDER_SUMMARY_SELECTOR = "#checkoutForm > form > div.subsection.grid > section:nth-child(2) > div.row.order-summary-row > div.flex";
	private static final String TOTAL_PRICE_SELECTOR = "#checkoutForm > form > div.subsection.grid > section:nth-child(2) > div.row.total-row > div:nth-child(2)";
	private static final String PLACE_ORDER_BUTTON = "#submitBox > input[type=button]";
	private static final String ORDER_CONFIRMATION = "#pages > header.iron-selected > h1";

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	public CheckoutPage(WebDriver driver) {
		super(driver);
	}

	public boolean isCheckoutPageLoaded() {
		WebElement shopCheckout = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CHECKOUT_SELECTOR)));
		SearchContext checkoutRoot = shopCheckout.getShadowRoot();

		WebElement checkoutPage = wait.until(driver -> checkoutRoot.findElement(By.cssSelector(CHECKOUT_FORM_HEADER)));
		return isElementDisplayed(checkoutPage, "Checkout Page");
	}

	public void fillCheckoutForm(String email, String phoneNumber, String address, String city, String state,
			String zipCode, String cardHolderName, String cardNumber, String cvvNumber, String country, String expMonth, String expYear) {

		WebElement shopCheckout = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CHECKOUT_SELECTOR)));
		SearchContext checkoutRoot = shopCheckout.getShadowRoot();

		// Personal Information
		type(checkoutRoot.findElement(By.cssSelector("#accountEmail")), email, "Email");
		type(checkoutRoot.findElement(By.cssSelector("#accountPhone")), phoneNumber, "Phone");

		// Shipping Address
		type(checkoutRoot.findElement(By.cssSelector("#shipAddress")), address, "Address");
		type(checkoutRoot.findElement(By.cssSelector("#shipCity")), city, "City");
		type(checkoutRoot.findElement(By.cssSelector("#shipState")), state, "State");
		type(checkoutRoot.findElement(By.cssSelector("#shipZip")), zipCode, "Zip Code");

		// Payment Information
		type(checkoutRoot.findElement(By.cssSelector("#ccName")), cardHolderName, "Card Holder Name");
		type(checkoutRoot.findElement(By.cssSelector("#ccNumber")), cardNumber, "Card Number");
		type(checkoutRoot.findElement(By.cssSelector("#ccCVV")), cvvNumber, "CVV");
		
		 WebElement countryDropdown = checkoutRoot.findElement(By.cssSelector("#shipCountry"));
		    selectByVisibleText(countryDropdown, country, "Country");
		    
		 WebElement expMonthDropdown = checkoutRoot.findElement(By.cssSelector("#ccExpMonth"));
		    selectByVisibleText(expMonthDropdown, expMonth, "Expiration Month");

		 WebElement expYearDropdown = checkoutRoot.findElement(By.cssSelector("#ccExpYear"));
		    selectByVisibleText(expYearDropdown, expYear, "Expiration Year");
		}
		

	public String getOrderSummary() {
		WebElement shopCheckout = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CHECKOUT_SELECTOR)));
		SearchContext checkoutRoot = shopCheckout.getShadowRoot();

		WebElement summary = wait.until(driver -> checkoutRoot.findElement(By.cssSelector(ORDER_SUMMARY_SELECTOR)));
		return getText(summary, "Order Summary");
	}

	public double getTotalPrice() {
		WebElement shopCheckout = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CHECKOUT_SELECTOR)));
		SearchContext checkoutRoot = shopCheckout.getShadowRoot();

		WebElement priceElement = wait.until(driver -> checkoutRoot.findElement(By.cssSelector(TOTAL_PRICE_SELECTOR)));
		String priceText = getText(priceElement, "Total Price");
		return Double.parseDouble(priceText.replaceAll("[^0-9.]", ""));
	}

	public void submitOrder() {
		WebElement shopCheckout = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CHECKOUT_SELECTOR)));
		SearchContext checkoutRoot = shopCheckout.getShadowRoot();

		WebElement placeOrderButton = wait
				.until(driver -> checkoutRoot.findElement(By.cssSelector(PLACE_ORDER_BUTTON)));
		click(placeOrderButton, "Place Order Button");
	}

	public String getOrderConfirmationMessage() {
		WebElement shopCheckout = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_CHECKOUT_SELECTOR)));
		SearchContext checkoutRoot = shopCheckout.getShadowRoot();

		WebElement confirmation = wait.until(driver -> checkoutRoot.findElement(By.cssSelector(ORDER_CONFIRMATION)));
		return getText(confirmation, "Order Confirmation Message");
	}
}

