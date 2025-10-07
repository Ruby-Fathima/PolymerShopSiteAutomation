package com.polymershop.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.polymershop.utils.ConfigReader;
import com.polymershop.utils.LoggerUtil;

public class ProductDetailsPage extends BasePage {
	private static final String SHOP_DETAIL_SELECTOR = "iron-pages > shop-detail";
	private static final String PRODUCT_DETAILS_SELECTOR = "#content > div";
	private static final String PRODUCT_DESCRIPTION_SELECTOR = "#desc";
	private static final String PRODUCT_PRICE_SELECTOR = "#content > div > div.price";
	private static final String PRODUCT_SIZE_SELECTOR = "#sizeSelect";
	private static final String PRODUCT_QUANTITY_SELECTOR = "#quantitySelect";
	private static final String ADD_TO_CART_SELECTOR = "#content > div > shop-button > button";

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	private JavascriptExecutor js;

	public ProductDetailsPage(WebDriver driver) {
		super(driver);
		this.js = (JavascriptExecutor) driver;
	}

	public boolean isProductDetailsVisible() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
		WebElement shopDetail = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_DETAIL_SELECTOR)));
		SearchContext detailRoot = shopDetail.getShadowRoot();

		WebElement productDetail = wait
				.until(driver -> detailRoot.findElement(By.cssSelector(PRODUCT_DETAILS_SELECTOR)));
		return isElementDisplayed(productDetail, "Product Details Section");
	}

	public boolean IsImageVisible() {
		try {
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));

			Thread.sleep(1000);
			WebElement ProductImage = (WebElement) js.executeScript("return document.querySelector(\"body > shop-app\")"
					+ ".shadowRoot.querySelector(\"iron-pages > shop-detail\")"
					+ ".shadowRoot.querySelector(\"#content > shop-image\")" + ".shadowRoot.querySelector(\"#img\")");

			return isElementDisplayed(ProductImage, "Image is visible");

		} catch (InterruptedException e) {
			System.err.println("Imqge is not visible " + e.getMessage());
		}
		return false;

	}

	public String getProductDescription() {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		WebElement shopDetail = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_DETAIL_SELECTOR)));
		SearchContext detailRoot = shopDetail.getShadowRoot();

		WebElement description = wait
				.until(driver -> detailRoot.findElement(By.cssSelector(PRODUCT_DESCRIPTION_SELECTOR)));

		return getText(description, "Product Description");
	}

	public double getProductPriceInDetailPage(int price) {

		try {
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));

			WebElement shopDetail = wait
					.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_DETAIL_SELECTOR)));
			SearchContext detailRoot = shopDetail.getShadowRoot();

			WebElement priceElement = wait
					.until(driver -> detailRoot.findElement(By.cssSelector(PRODUCT_PRICE_SELECTOR)));

			String priceText = getText(priceElement, "Product Price");
			String cleanPrice = priceText.replaceAll("[^0-9.]", "");
			return Double.parseDouble(cleanPrice);
		} catch (Exception e) {
			LoggerUtil.error("Failed to get product price: " + e.getMessage());

		}
		return price;
	}

	public String selectSize(String size) {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		WebElement shopDetail = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_DETAIL_SELECTOR)));
		SearchContext detailRoot = shopDetail.getShadowRoot();
		WebElement sizeSelect = wait.until(driver -> detailRoot.findElement(By.cssSelector(PRODUCT_SIZE_SELECTOR)));
		WebElement option = sizeSelect.findElement(By.cssSelector("option[value='" + size + "']"));

		click(option, "Size " + size);
		return getText(option, "Selected Size: " + size);
	}

	public String selectQuantity(int quantity) {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		WebElement shopDetail = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_DETAIL_SELECTOR)));
		SearchContext detailRoot = shopDetail.getShadowRoot();
		WebElement quantitySelect = wait
				.until(driver -> detailRoot.findElement(By.cssSelector(PRODUCT_QUANTITY_SELECTOR)));

		WebElement option = quantitySelect.findElement(By.cssSelector("option[value='" + quantity + "']"));

		click(option, "Quantity " + quantity);
		return getText(option, "Selected Quantity: " + quantity);

	}

	public void addToCart() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		WebElement shopDetail = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_DETAIL_SELECTOR)));
		SearchContext detailRoot = shopDetail.getShadowRoot();
		WebElement addToCartButton = wait.until(driver -> detailRoot.findElement(By.cssSelector(ADD_TO_CART_SELECTOR)));

		click(addToCartButton, "Add to Cart Button");
	}

	public void selectCartOrCheckout(String option) {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		String buttonSelector = option.equalsIgnoreCase("VIEW CART") ? "div:nth-child(3) > shop-button:nth-child(1)"
				: "div:nth-child(3) > shop-button:nth-child(2)";

		WebElement button = (WebElement) js.executeScript(
				"return document.querySelector('body > shop-app')" + ".shadowRoot.querySelector('shop-cart-modal')"
						+ ".shadowRoot.querySelector('" + buttonSelector + "')");

		click(button, option + " Button");
	}

	public void closeModal() {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
		wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
		try {
			Thread.sleep(1000);
			WebElement closeButton = (WebElement) js
					.executeScript(String.format("return document.querySelector(\"body > shop-app\")"
							+ ".shadowRoot.querySelector(\"shop-cart-modal\")"
							+ ".shadowRoot.querySelector(\"#closeBtn\")" + ".shadowRoot.querySelector(\"#icon\")"));

			click(closeButton, "Close Modal Button");
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}
}
