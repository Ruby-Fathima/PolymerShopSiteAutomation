package com.polymershop.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.polymershop.pages.CartPage;
import com.polymershop.pages.HomePage;
import com.polymershop.pages.ProductDetailsPage;
import com.polymershop.pages.ProductListingPage;

@Listeners(com.polymershop.listeners.TestListener.class)
public class CartPageTests extends BaseTest {

	public HomePage homePage;
	public ProductListingPage productListingPage;
	public ProductDetailsPage productDetailsPage;
	public CartPage cartPage;
	private SoftAssert softAssert;

	@Parameters("browser")
	@BeforeMethod
	public void setUp() {
		
		homePage = new HomePage(driver);
		productListingPage = new ProductListingPage(driver);
		productDetailsPage = new ProductDetailsPage(driver);
		cartPage = new CartPage(driver);
		softAssert = new SoftAssert();

	}
	
	@Test(priority = 1, description = "Verify empty cart message")
	public void verifyCartEmptyText() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.selectQuantity(3);
		productDetailsPage.selectSize("M");
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");
		cartPage.removeCartItem();

		String emptyMessage = cartPage.getEmptyCartMessage();
		softAssert.assertTrue(emptyMessage.toLowerCase().contains("empty"),
				"Empty cart message should match expected text");
		softAssert.assertAll();
		
	}
		
	@Test(priority = 2, description = "Verify product details visibility in cart")
	public void checkProductDetailsVisible() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.selectQuantity(3);
		productDetailsPage.selectSize("M");
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");
		String details = cartPage.productDetailsVisibleInCart();
		softAssert.assertNotNull(details, "Product details should not be null");
		softAssert.assertFalse(details.isEmpty(), "Product details should not be empty");
		softAssert.assertAll();
	}

	@Test(priority = 3, description = "Verify quantity update in cart")
	public void changeQuantityInCartPage() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.selectQuantity(3);
		productDetailsPage.selectSize("M");
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");
		cartPage.updateQuantity(7);
		// Verify quantity was updated
		softAssert.assertEquals(cartPage.getProductQuantity(), "7", "Quantity should be updated to 7");
		softAssert.assertAll();

	}

	@Test(priority = 4, description = "Verify product price")
	public void checkProductPrice() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.selectQuantity(1);
		productDetailsPage.selectSize("M");
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");
		double price = cartPage.getProductPrice();
		softAssert.assertTrue(price > 0, "Product price should be greater than 0");
		softAssert.assertAll();

	}

	@Test(priority = 5, description = "Verify cart total price")
	public void checkCartTotalPrice() {

		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.selectQuantity(1);
		productDetailsPage.selectSize("M");
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");

		double totalPrice = cartPage.getCartTotal();
		double productPrice = cartPage.getProductPrice();
		softAssert.assertTrue(totalPrice >= productPrice,
				"Cart total should be greater than or equal to product price");
		softAssert.assertAll();

	}

	@Test(priority = 6, description = "Verify checkout navigation")
	public void clickCheckoutButton() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.selectQuantity(3);
		productDetailsPage.selectSize("M");
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");
		cartPage.proceedToCheckout();
		softAssert.assertTrue(driver.getCurrentUrl().contains("checkout"), "Should navigate to checkout page");
		driver.navigate().back();
		softAssert.assertAll();

	}

	@Test(priority = 7, description = "Verify item removal")
	public void clickRemoveItem() {
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.selectProductByTitle(1);
		productDetailsPage.selectQuantity(3);
		productDetailsPage.selectSize("M");
		productDetailsPage.addToCart();
		productDetailsPage.selectCartOrCheckout("view cart");
		cartPage.removeCartItem();
		String emptyMessage = cartPage.getEmptyCartMessage();
		softAssert.assertNotNull(emptyMessage, "Empty cart message should be displayed");
		softAssert.assertAll();

	}

}

