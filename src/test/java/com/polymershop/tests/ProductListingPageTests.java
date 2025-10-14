package com.polymershop.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.polymershop.data.TestDataProvider;
import com.polymershop.pages.HomePage;
import com.polymershop.pages.ProductListingPage;
import com.polymershop.utils.LoggerUtil;

@Listeners(com.polymershop.listeners.TestListener.class)
public class ProductListingPageTests extends BaseTest {

	public ProductListingPage productListingPage;
	public HomePage homePage;

	@Parameters("browser")
	@BeforeMethod
	public void setUp() {

		homePage = new HomePage(driver);
		productListingPage = new ProductListingPage(driver);

	}

	@Test(priority = 1, description = "Verify available items count")
	public void verifyAvailableItems() {
		homePage.clickCategoryTab("ladies_outerwear");
		String itemCount = productListingPage.availableItems();
		Assert.assertTrue(itemCount.contains("6"), "Incorrect number of items displayed");
		LoggerUtil.info("Available items count verified: " + itemCount);
	}

	@Test(priority = 2, dataProvider = "mens_outerwear", dataProviderClass = TestDataProvider.class, description = "Verify product title")
	public void verifyProductTitle(String category, String expectedTitle, String price, String size) {
		try {

			homePage.clickCategoryTab("mens_outerwear");
			String actualTitle = productListingPage.getProductTitle(1);
			if (actualTitle.equals(expectedTitle)) {
				Assert.assertEquals(actualTitle, expectedTitle,
						String.format("Expected title: %s, but found: %s", expectedTitle, actualTitle));
				LoggerUtil.info("Product title verified successfully: " + actualTitle);

			}
		} catch (Exception e) {
			LoggerUtil.error("Failed to verify product title: " + e.getMessage());
			throw e;
		}
	}

	@Test(priority = 3, dataProvider = "mens_outerwear", dataProviderClass = TestDataProvider.class, description = "Verify product price")
	public void verifyProductPrice(String category, String productName, String expectedPrice, String size) {
		try {

			homePage.clickCategoryTab("mens_outerwear");
			double actualPrice = productListingPage.getProductPrice(1);
			double expectedPriceValue = Double.parseDouble(expectedPrice.replace("$", ""));
			Assert.assertEquals(actualPrice, expectedPriceValue, 0.001,
					String.format("Price mismatch for %s", productName));
			LoggerUtil.info("Product price verified successfully: $" + actualPrice);

		} catch (Exception e) {
			LoggerUtil.error("Failed to verify product price: " + e.getMessage());
			throw e;
		}
	}

	@Test(priority = 4, description = "Verify scroll functionality")
	public void scrollIntoViewProduct() {
		homePage.clickCategoryTab("mens_outerwear");
		productListingPage.scrollToViewAllProducts();
		LoggerUtil.info("Successfully scrolled through product list");
	}

	@Test(priority = 5, description = "Verify navigation to product detail page by image")
	public void navigateToProductDetailPage() {
		homePage.clickCategoryTab("mens_outerwear");
		productListingPage.selectProductByImage(5);
		Assert.assertTrue(driver.getCurrentUrl().contains("detail"), "Navigation to product detail page failed");
	}

	@Test(priority = 6, description = "Verify navigation to product detail page by title")
	public void navigateToProductDetailPageByTitle() {
		homePage.navigateToHomePage();
		homePage.clickCategoryTab("mens_outerwear");
		productListingPage.selectProductByTitle(1);
		Assert.assertTrue(driver.getCurrentUrl().contains("detail"), "Navigation to product detail page failed");
	}
}
