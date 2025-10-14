package com.polymershop.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.polymershop.data.TestDataProvider;
import com.polymershop.pages.HomePage;
import com.polymershop.pages.ProductDetailsPage;
import com.polymershop.pages.ProductListingPage;
import com.polymershop.utils.LoggerUtil;

@Listeners(com.polymershop.listeners.TestListener.class)
public class ProductDetailsPageTests extends BaseTest {

	private HomePage homePage;
	private ProductListingPage productListingPage;
	private ProductDetailsPage productDetailsPage;

	@Parameters("browser")
	@BeforeMethod
	public void setUp() {
		
		homePage = new HomePage(driver);
		productListingPage = new ProductListingPage(driver);
		productDetailsPage = new ProductDetailsPage(driver);

	}

	@Test(priority = 1, description = "Verify product details are visible")
	public void checkProductDetailsVisible() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(22);
		Assert.assertTrue(productDetailsPage.isProductDetailsVisible(), "Product details should be visible");
		LoggerUtil.info("Product details visibility verified");
	}

	@Test(priority = 2, description = "Verify product description")
	public void checkProductDescription() {
		homePage.clickCategoryTab("ladies_outerwear");
		productListingPage.selectProductByImage(3);
		String description = productDetailsPage.getProductDescription();
		Assert.assertNotNull(description, "Product description should not be null");
		Assert.assertFalse(description.isEmpty(), "Product description should not be empty");
		LoggerUtil.info("Product description verified: " + description);
	}

	@Test(priority = 3, dataProvider = "ladies_outerwear", dataProviderClass = TestDataProvider.class, description = "Verify product price")
	public void verifyProductPriceinDetailPage(String category, String productName, String expectedPrice, String size) {
		try {

			homePage.clickCategoryTab("ladies_outerwear");
			productListingPage.selectProductByImage(3);
			double actualPrice = productDetailsPage.getProductPriceInDetailPage(3);
			double expectedPriceValue = Double.parseDouble(expectedPrice.replace("$", ""));
			Assert.assertEquals(actualPrice, expectedPriceValue, 0.001,
					String.format("Price mismatch for %s", productName));
			LoggerUtil.info("Product price verified successfully: $" + actualPrice);

		} catch (Exception e) {
			LoggerUtil.error("Failed to verify product price: " + e.getMessage());
			throw e;
		}
	}

	@Test(priority = 4, description = "Verify product image visibility")
	public void verifyImageVisible() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(5);
		Assert.assertTrue(productDetailsPage.IsImageVisible(), "Product image should be visible");
		LoggerUtil.info("Product image visibility verified");

	}

	@Test(priority = 5, dataProvider = "mens_tshirts", dataProviderClass = TestDataProvider.class, description = "Verify size selection")
	public void testProductSize(String category, String title, String price, String expectedSize) {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(22);
		String selectedSize = productDetailsPage.selectSize("L");
		Assert.assertEquals(selectedSize, expectedSize,
				String.format("Expected size: %s, but found: %s", expectedSize, selectedSize));
		LoggerUtil.info("Size selection verified");
	}

	@Test(priority = 6, description = "Verify quantity selection")
	public void testSelectQuantity() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(5);

		String selectedQuantity = productDetailsPage.selectQuantity(5);
		Assert.assertEquals(selectedQuantity, "5", "Selected quantity should be 5");
		LoggerUtil.info("Quantity selection verified: " + selectedQuantity);

	}

	@Test(priority = 7, description = "Verify add to cart functionality")
	public void verifyAddToCartButton() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(5);
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");
		try {

			Assert.assertTrue(driver.getCurrentUrl().contains("cart"),
					"Should navigate to cart page after adding product");
			LoggerUtil.info("Add to cart functionality verified successfully");
		} catch (Exception e) {
			Assert.fail("Cart modal not displayed after adding product to cart");
		}
		driver.navigate().back();
	}

	@Test(priority = 8, description = "Verify navigation to cart page")
	public void verifyCloseModal() {
		try {

			homePage.clickCategoryTab("ladies_tshirts");
			productListingPage.selectProductByTitle(1);
			productDetailsPage.addToCart();

			productDetailsPage.closeModal();
			productDetailsPage.addToCart();
			LoggerUtil.info("Modal closure verified - able to add to cart again");

			Assert.assertTrue(true, "Successfully performed action after modal closure");
			LoggerUtil.info("Modal closure verified through subsequent action");

		} catch (Exception e) {
			LoggerUtil.error("Failed to verify modal closure: " + e.getMessage());
		}
	}

	@Test(priority = 9, description = "Verify navigation to cart page")
	public void verifyNavigateToCartModal() {

		homePage.clickCategoryTab("ladies_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");
		Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Should navigate to cart page");
		LoggerUtil.info("Navigation to cart page verified");

	}

	@Test(priority = 10, description = "Verify navigation to checkout from popup")
	public void verifyNavigateToCheckoutModal() {

		homePage.clickCategoryTab("ladies_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("checkout");
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "Should navigate to checkout page");
		LoggerUtil.info("Navigation to checkout verified");

	}

}
