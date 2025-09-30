package com.polymershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utilities.LoggerUtil;;

public class HomePage extends BasePage {

	JavascriptExecutor js;
	private final String[] tabs = { "mens_outerwear", "ladies_outerwear", "mens_tshirts", "ladies_tshirts" };

	public HomePage(WebDriver driver) {
		super(driver);
		this.js = (JavascriptExecutor) driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(tagName = "shop-app")
	private WebElement shopAppHost;

	// --- Helper Method ---

	private SearchContext getPolymerShopShadowRoot() {
		return shopAppHost.getShadowRoot();
	}

	// ----CategoryDisplay---
	public String isCategoryDisplayed() {

		WebElement shopTabs = getPolymerShopShadowRoot().findElement(By.cssSelector("#tabContainer > shop-tabs"));
		return getText(shopTabs, "shop Tabs");

	}

	// ---- Tabs ----

	public WebElement categoryTab(int tabIndex) {

		String category = String.format("#tabContainer > shop-tabs > shop-tab:nth-child(%d) > a", tabIndex);
		return getPolymerShopShadowRoot().findElement(By.cssSelector(category));
	}

	public void clickCategoryTab(String tabName) {
		for (int i = 0; i < tabs.length; i++) {
			if (tabs[i].equalsIgnoreCase(tabName)) {
				int tabIndex = i + 1;
				WebElement tab = categoryTab(tabIndex);
				click(tab, "Tab with Name" + tabName);
				return;

			}
		}
		LoggerUtil.warn(tabName);
	}

	public String categoryTabDisplayed(int index) {
		return getText(categoryTab(index), "Tab is displayed");
	}

	/// ------ shopNowButton ----

	public WebElement getShopNowButton(int shopNowIndex) {

		WebElement shopHome = wait
				.until(driver -> getPolymerShopShadowRoot().findElement(By.cssSelector("iron-pages > shop-home")));
		SearchContext shadowRoot1 = shopHome.getShadowRoot();

		String buttonSelector = String.format("div:nth-child(%d) > shop-button > a", shopNowIndex + 1);
		WebElement button = wait.until(driver -> shadowRoot1.findElement(By.cssSelector(buttonSelector)));
		return button;
	}

	public void ShopNowButton(String ShopNowCategory) {
		for (int i = 0; i < tabs.length; i++) {
			if (tabs[i].equalsIgnoreCase(ShopNowCategory)) {
				int shopNowIndex = i + 1;
				WebElement tab = getShopNowButton(shopNowIndex);
				click(tab, "Tab with Name" + ShopNowCategory);
				return;

			}
		}
		LoggerUtil.warn(ShopNowCategory);
	}

	
	
	////-----Images-----
	public void clickCategoryImage(Category category) {

		WebElement shopApp = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("shop-app")));

		String imageHref = category.getCategoryName();

		String script = String.format("const shadowRoot = arguments[0].shadowRoot;"
				+ "const image = shadowRoot.querySelector('iron-pages > shop-home').shadowRoot.querySelector('a[href=\"/list/%s\"]');"
				+ "if (image) { image.click(); }", imageHref);

		js.executeScript(script, shopApp);
	}


	// --- display cart Icon
	public boolean displayCartIcon() {

		SearchContext shadowRoot = shopAppHost.getShadowRoot();
		WebElement cartIcon = shadowRoot
				.findElement(By.cssSelector("#header > app-toolbar > div.cart-btn-container > a > paper-icon-button"));

		return isElementDisplayed(cartIcon, "cart Icon displayed");
	}

	// ----cart icon ----
	public void clickCartIcon() {

		WebElement cartIcon = getPolymerShopShadowRoot()
				.findElement(By.cssSelector("#header > app-toolbar > div.cart-btn-container > a > paper-icon-button"));

		click(cartIcon, "cart Icon displayed");
	}
}


