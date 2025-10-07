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

public class ProductListingPage extends BasePage {

	JavascriptExecutor js = (JavascriptExecutor) driver;

	private static final String SHOP_LIST_SELECTOR = "iron-pages > shop-list";
	private static final String ITEMS_COUNT_SELECTOR = "header > span";
	private static final String PRODUCT_TITLE_SCRIPT = "return document.querySelector(\"body > shop-app\")."
			+ "shadowRoot.querySelector(\"iron-pages > shop-list\")."
			+ "shadowRoot.querySelector(\"ul > li:nth-child(%d) > a > shop-list-item\")."
			+ "shadowRoot.querySelector(\"div\")";
	private static final String PRODUCT_PRICE_SCRIPT = "return document.querySelector(\"body > shop-app\")."
			+ "shadowRoot.querySelector(\"iron-pages > shop-list\")."
			+ "shadowRoot.querySelector(\"ul > li:nth-child(%d) > a > shop-list-item\")."
			+ "shadowRoot.querySelector(\"span\")";
	private static final String SCROLL_PAGE = "return document.querySelector(\"body > shop-app\")."
			+ "shadowRoot.querySelector(\"iron-pages > shop-list\")." + "shadowRoot.querySelector(\"ul\")";
	private static final String PRODUCT_IMAGE_SCRIPT = "return document.querySelector(\"body > shop-app\")"
			+ ".shadowRoot.querySelector(\"iron-pages > shop-list\")"
			+ ".shadowRoot.querySelector(\"ul > li:nth-child(%d) > a > shop-list-item\")"
			+ ".shadowRoot.querySelector(\"shop-image\")." + "shadowRoot.querySelector(\"#img\")";

	public ProductListingPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	// --- Helper Method ---

	public String availableItems() {

		try {
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));

			Thread.sleep(1000);
			WebElement shopList = wait
					.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_LIST_SELECTOR)));
			SearchContext shadowRoot = shopList.getShadowRoot();

			WebElement itemsCount = wait.until(driver -> shadowRoot.findElement(By.cssSelector(ITEMS_COUNT_SELECTOR)));

			return getText(itemsCount, "The number of items Present");
		}

		catch (InterruptedException e) {
			LoggerUtil.error("Failed to get available items count: " + e.getMessage());
		}
		return null;
	}

	public String getProductTitle(int index) {

		try {
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));
			Thread.sleep(1000);
			WebElement productElement = (WebElement) js.executeScript(String.format(PRODUCT_TITLE_SCRIPT, index));
			return getText(productElement, "Product Title at index " + index);
		} catch (InterruptedException e) {
			LoggerUtil.error("Failed to get product title: " + e.getMessage());

		}
		return null;
	}

	public double getProductPrice(int price) {

		try {
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));

			Thread.sleep(1000);
			WebElement priceElement = (WebElement) js.executeScript(String.format(PRODUCT_PRICE_SCRIPT, price));
			String priceText = getText(priceElement, "Product Price");
			String cleanPrice = priceText.replaceAll("[^0-9.]", "");
			return Double.parseDouble(cleanPrice);
		} catch (InterruptedException e) {
			LoggerUtil.error("Failed to get product price: " + e.getMessage());

		}
		return price;
	}

	public void scrollToViewAllProducts() {

		try {
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));

			WebElement scrollProductPage = (WebElement) js.executeScript(String.format(SCROLL_PAGE));
			scrollIntoView(scrollProductPage, " Product List");
			js.executeScript("window.scrollBy(0,1000)");
		} catch (Exception e) {
			LoggerUtil.error("Failed to scroll product list: " + e.getMessage());
		}
	}

	public void selectProductByImage(int index) {
		try {
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));

			Thread.sleep(1000);
			WebElement productImage = (WebElement) js.executeScript(String.format(PRODUCT_IMAGE_SCRIPT, index));
			click(productImage, "Product Image at index " + index);
		} catch (InterruptedException e) {
			LoggerUtil.error("Failed to click product image: " + e.getMessage());

		}
	}

	public void selectProductByTitle(int index) {
		try {
			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getImplicitWait())));
			wait.until(driver -> js.executeScript("return document.readyState").equals("complete"));

			Thread.sleep(1000);

			WebElement productTitle = (WebElement) js.executeScript(String.format(PRODUCT_TITLE_SCRIPT, index));
			click(productTitle, "Product Title at index " + index);
		} catch (InterruptedException e) {
			LoggerUtil.error("Failed to click product title: " + e.getMessage());
		}
	}
}

