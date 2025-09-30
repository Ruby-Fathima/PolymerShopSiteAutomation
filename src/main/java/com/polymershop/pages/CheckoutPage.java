package com.polymershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
		}
	
	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	// --- Helper Method ---

	private SearchContext getPolymerShopShadowRoot() {
		return shopAppHost.getShadowRoot();
	}
	
	
	public boolean checkoutPageLoaded() {
		WebElement shopCheckout = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-checkout")));
		SearchContext shadowRoot1 = shopCheckout.getShadowRoot();
		
		WebElement checkOutpage = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#checkoutForm > form > header > h1")));
		return isElementDisplayed(checkOutpage,"Checkout Page loaded successfully!");
	}	
	
	public void personalDetails() {
		
		WebElement shopHome = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-checkout")));
		SearchContext shadowRoot1 = shopHome.getShadowRoot();
		
		WebElement email = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#accountEmail")));
		type(email, "Iqra@example.com", "Email Account");
		
		WebElement phoneNumber = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#accountPhone")));
		type(phoneNumber, "9876543210", "Phone Number");
		
		WebElement CardHoldername = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#ccName")));
		type(CardHoldername, "Iqra Ansari", "Email Account");
		
		WebElement cardNumber = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#ccNumber")));
		type(cardNumber, "12345678987654321", "Card Number is entered");

		WebElement Address = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#shipAddress")));
		type(Address, "Nehru Street", "Address");
		
		WebElement city = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#shipCity")));
		type(city, "Chennai", "City is entered");
		
		WebElement state = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#shipState")));
		type(state, "Tamil Nadu", "State is entered");
		
		WebElement zipCode = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#shipZip")));
		type(zipCode, "543210", "Zip Code is entered");
		
		WebElement cvvNumber = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#ccCVV")));
		type(cvvNumber, "210", "CVV number is entered");
				
		
}
	public String OrderSummary() {
		
		WebElement shopHome = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-checkout")));
		SearchContext shadowRoot1 = shopHome.getShadowRoot();
		
		WebElement summaryOfOrders = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#checkoutForm > form > div.subsection.grid > section:nth-child(2) > div.row.order-summary-row > div.flex")));
		return getText(summaryOfOrders , "Order Summary for the products");
	}
	
	public String TotalProductPrice() {
		WebElement shopHome = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-checkout")));
		SearchContext shadowRoot1 = shopHome.getShadowRoot();
		
		WebElement productPrice = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#checkoutForm > form > div.subsection.grid > section:nth-child(2) > div.row.order-summary-row > div.flex")));
		return getText(productPrice , "Total price for the products"); 
	}
	
	public void placeOrder() {
		WebElement shopHome = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-checkout")));
		SearchContext shadowRoot1 = shopHome.getShadowRoot();
		
		WebElement summaryOfOrders = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#submitBox > input[type=button]")));
		click(summaryOfOrders, "Order has placed");
		
	}
	public String orderConfirmation() {
		WebElement shopHome = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-checkout")));
		SearchContext shadowRoot1 = shopHome.getShadowRoot();
		
		WebElement summaryOfOrders = wait.until(driver -> shadowRoot1.findElement(By.cssSelector("#pages > header.iron-selected > h1")));
		return getText(summaryOfOrders , "Order confirmation message");
	}
	
	
}
