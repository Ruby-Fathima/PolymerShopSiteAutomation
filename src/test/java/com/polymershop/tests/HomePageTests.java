package com.polymershop.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.polymershop.enums.Category;
import com.polymershop.pages.HomePage;
import com.polymershop.utils.LoggerUtil;

@Listeners(com.polymershop.listeners.TestListener.class)
public class HomePageTests extends BaseTest {

	public HomePage homePage;

	@Parameters("browser")
	@BeforeMethod
	public void setUp() {
		homePage = new HomePage(driver);
	}

	@Test(priority = 1, description = "Verify homepage loads correctly")
	public void testHomePageLoaded() {

		homePage = new HomePage(driver);

		Assert.assertEquals(driver.getTitle(), "Home - SHOP", "HomePage title doesn't look right");
		LoggerUtil.info("Polymer Shop loaded successfully");
	}

	@Test(priority = 2, description = "verify the product categories are displayed ")
	public void displayCategory() {

		Assert.assertTrue(homePage.isCategoryDisplayed(), "Product categories are not displayed");
		LoggerUtil.info("Product categories verification completed");

	}

	@Test(priority = 3, description = "Verify Mens Outerwear navigation works")
	public void clickMensOuterwear() {

		homePage.clickCategoryTab("mens_outerwear");
		Assert.assertTrue(driver.getCurrentUrl().contains("mens_outerwear"), "Navigation to Men's Outerwear failed");
		LoggerUtil.info("Successfully navigated to Men's Outerwear category");
	}

	@Test(priority = 4, description = "Verify Men's T-shirts category displayed")
	public void displayMensTshirts() {

		String tabText = homePage.categoryTabDisplayed(3);
		Assert.assertNotNull(tabText, "Men's T-shirts category text is null");
		Assert.assertFalse(tabText.isEmpty(), "Men's T-shirts category text is empty");
		LoggerUtil.info("Men's T-shirts category display verified");
	}

	@Test(priority = 5, description = "Verify Shop Now works")
	public void testShopNowButton() {

		homePage.clickShopNow("mens_outerwear");
		Assert.assertTrue(driver.getCurrentUrl().contains("mens_outerwear"), "Navigation to ladies t-shirts failed");
		LoggerUtil.info("Shop Now navigation verified");

	}

	@Test(priority = 6, description = "verify navigation by clicking category Image works")
	public void testCategoryImage() {

		homePage.clickCategoryImage(Category.LADIES_OUTERWEAR);
		Assert.assertTrue(driver.getCurrentUrl().contains("ladies_outerwear"), "Category image navigation failed");
		LoggerUtil.info("Successfully clicked product Image");
	}

	@Test(priority = 7, description = "verify Cart Icon works")
	public void testClickCartIcon() {

		homePage.openCart();
		Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Cart page navigation failed");
		LoggerUtil.info("Cart icon click verified");
	}

	@Test(priority = 8, description = "verify Cart Icon is displayed")
	public void testCartIconDisplay() {

		Assert.assertTrue(homePage.cartIconDisplay(), "Cart icon is not visible");
		LoggerUtil.info("Cart icon visibility verified");
	}

	@Test(priority = 9, description = "Verify navigation to homepage")
	public void testNavigateToHomePage() {

		homePage.openCart();
		homePage.navigateToHomePage();
		Assert.assertTrue(driver.getTitle().contains("SHOP"), "Navigation to home page failed");
		LoggerUtil.info("Home page navigation verified");
	}
}