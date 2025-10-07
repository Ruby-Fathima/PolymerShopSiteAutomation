package com.polymershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.polymershop.enums.Category;
import com.polymershop.utils.LoggerUtil;

public class HomePage extends BasePage {

	JavascriptExecutor js;
	private final String[] tabs = { "mens_outerwear", "ladies_outerwear", "mens_tshirts", "ladies_tshirts" };
	private static final String TAB_CONTAINER_SELECTOR = "#tabContainer > shop-tabs";
	private static final String TAB_SELECTOR = "#tabContainer > shop-tabs > shop-tab:nth-child(%d) > a";
	private static final String SHOP_HOME_SELECTOR = "iron-pages > shop-home";
	private static final String CART_ICON_SELECTOR = "#header > app-toolbar > div.cart-btn-container > a > paper-icon-button";
	private static final String HOME_SHOP_LOGO_SELECTOR = "#header > app-toolbar > div.logo > a";

	public HomePage(WebDriver driver) {
		super(driver);
		this.js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	// --- Helper Method ---

	public SearchContext getPolymerShopShadowRoot() {
		return shopAppHost.getShadowRoot();
	}

	// ----CategoryDisplay---

	public boolean isCategoryDisplayed() {

		WebElement shopTabs = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(TAB_CONTAINER_SELECTOR)));
		return isElementDisplayed(shopTabs, "Category Tabs");
	}

	// ---- Tabs ----

	public WebElement categoryTab(int tabIndex) {

		String category = String.format(TAB_SELECTOR, tabIndex);

		WebElement tab = wait.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(category)));
		scrollIntoView(tab, "Category Tab " + tabIndex);
		LoggerUtil.info("Found category tab at index: " + tabIndex);
		return tab;
	}

	public void clickCategoryTab(String tabName) {

		for (int i = 0; i < tabs.length; i++) {
			if (tabs[i].equalsIgnoreCase(tabName)) {
				int tabIndex = i + 1;
				WebElement tab = categoryTab(tabIndex);
				click(tab, "Tab with Name: " + tabName);
				LoggerUtil.info("Successfully clicked category tab: " + tabName);
				return;
			}
		}
		LoggerUtil.warn("Tab not found: " + tabName);
		throw new NoSuchElementException("Category tab not found: " + tabName);
	}

	public String categoryTabDisplayed(int index) {
		try {
			String tabText = getText(categoryTab(index), "Tab is displayed");
			LoggerUtil.info("Category tab text at index " + index + ": " + tabText);
			return tabText;
		} catch (Exception e) {
			LoggerUtil.error("Failed to get text from category tab at index: " + index);
			throw e;
		}
	}

	/// ------ shopNowButton ----

	// Get Shop Now button by index
	public WebElement getShopNowButton(int buttonIndex) {

		WebElement shopHome = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(SHOP_HOME_SELECTOR)));
		SearchContext shopHomeRoot = shopHome.getShadowRoot();

		// Find the button using index
		String buttonPath = String.format("div:nth-child(%d) > shop-button > a", buttonIndex + 1); // %d starts from 2 -
																									// mens_outerwear,
																									// 3-ladies_outerwear
		WebElement shopNow = wait.until(driver -> shopHomeRoot.findElement(By.cssSelector(buttonPath)));
		return shopNow;
	}

	// Click Shop Now button for a category
	public void clickShopNow(String categoryName) {

		for (int i = 0; i < tabs.length; i++) {
			if (tabs[i].equalsIgnoreCase(categoryName)) {
				int shopNowIndex = i + 1;
				WebElement tab = getShopNowButton(shopNowIndex);
				click(tab, "Tab with Name" + categoryName);
				return;

			}
		}
		LoggerUtil.warn("Shop Now button not found for: " + categoryName);
	}

	//// -----Images-----
	// Click category image

	public void clickCategoryImage(Category category) {

		try {
			Thread.sleep(1000);
			WebElement shopApp = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("shop-app")));
			String categoryPath = category.getCategoryName();

			// JavaScript to find and click the image in shadow DOM
			String shadowDomScript = String.format(
					"const root = arguments[0].shadowRoot;"
							+ "const image = root.querySelector('iron-pages > shop-home').shadowRoot"
							+ ".querySelector('a[href=\"/list/%s\"]');" + "if (image) { image.click(); }",
					categoryPath);

			js.executeScript(shadowDomScript, shopApp);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
	}

	// Check if cart icon is visible
	public boolean cartIconDisplay() {
		try {
			Thread.sleep(1000);
			WebElement cartIcon = wait
					.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(CART_ICON_SELECTOR)));
			return isElementDisplayed(cartIcon, "Shopping Cart Icon");
		} catch (InterruptedException e) {

			e.printStackTrace();
		}
		return false;

	}

	// Click on cart icon
	public void openCart() {
		try {
			Thread.sleep(1000);
			WebElement cartIcon = wait
					.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(CART_ICON_SELECTOR)));
			click(cartIcon, "Shopping Cart Icon");

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	public void navigateToHomePage() {

		try {
			Thread.sleep(1000);
			WebElement shopText = wait
					.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector(HOME_SHOP_LOGO_SELECTOR)));
			click(shopText, "Navigate back to homePage");
		} catch (InterruptedException e) {
			LoggerUtil.error("Can't able to navigate to home page" + e.getMessage());

		}

	}
}
