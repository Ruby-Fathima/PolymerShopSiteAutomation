package com.polymershop.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.polymershop.data.TestDataProvider;
import com.polymershop.pages.CartPage;
import com.polymershop.pages.CheckoutPage;
import com.polymershop.pages.HomePage;
import com.polymershop.pages.ProductDetailsPage;
import com.polymershop.pages.ProductListingPage;
import com.polymershop.utils.LoggerUtil;

@Listeners(com.polymershop.listeners.TestListener.class)
public class CheckoutPageTests extends BaseTest {
    private HomePage homePage;
    private ProductListingPage productListingPage;
    private ProductDetailsPage productDetailsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
  
    @Parameters("browser")
    @BeforeMethod
    public void setUp() {
      
        homePage = new HomePage(driver);
        productListingPage = new ProductListingPage(driver);
        productDetailsPage = new ProductDetailsPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        
    }
    
    @Test(priority = 1, description = "Verify checkout page loads correctly")
    public void verifyCheckoutPageLoaded() {
        homePage.clickCategoryTab("mens_outerwear");
        productListingPage.selectProductByTitle(3);
        
        productDetailsPage.selectQuantity(3);
        productDetailsPage.selectSize("L");
        productDetailsPage.addToCart();
        productDetailsPage.selectCartOrCheckout("view cart");
        
        cartPage.proceedToCheckout();
        
        Assert.assertTrue(checkoutPage.isCheckoutPageLoaded(), 
            "Checkout page should be loaded");
        
    }
    
    
    @Test(priority = 2, description = "Verify order summary")
    public void verifyOrderSummary() {
    	homePage.clickCategoryTab("mens_outerwear");
        productListingPage.selectProductByTitle(3);
        
        productDetailsPage.selectQuantity(3);
        productDetailsPage.selectSize("L");
        productDetailsPage.addToCart();
        productDetailsPage.selectCartOrCheckout("view cart");
        
        cartPage.proceedToCheckout();
        
        String summary = checkoutPage.getOrderSummary();
        Assert.assertNotNull(summary, "Order summary should not be null");
        Assert.assertFalse(summary.isEmpty(), "Order summary should not be empty");
        
    }
    
    @Test(priority = 3, description = "Verify total price")
    public void verifyTotalPrice() {
    	homePage.clickCategoryTab("mens_outerwear");
        productListingPage.selectProductByTitle(3);
        
        productDetailsPage.selectQuantity(3);
        productDetailsPage.selectSize("L");
        productDetailsPage.addToCart();
        productDetailsPage.selectCartOrCheckout("view cart");
        
        cartPage.proceedToCheckout();
        
        double totalPrice = checkoutPage.getTotalPrice();
        Assert.assertTrue(totalPrice > 0, "Total price should be greater than 0");
        
        
    }
    
    @Test(priority = 4, dataProvider = "CheckoutData", dataProviderClass = TestDataProvider.class)
    public void verifyCheckoutProcess(String email, String phoneNumber, String address, 
            String city, String state, String zipCode, 
            String cardHolderName, String cardNumber, String cvvNumber, String country, String expMonth, String expYear) {
    		
        try {
            // Setup product for checkout
            homePage.clickCategoryTab("ladies_outerwear");
            productListingPage.selectProductByTitle(3);
            productDetailsPage.selectQuantity(3);
            productDetailsPage.selectSize("L");
            productDetailsPage.addToCart();
            productDetailsPage.selectCartOrCheckout("view cart");
            cartPage.proceedToCheckout();
            
            // Fill checkout form
            checkoutPage.fillCheckoutForm(email, phoneNumber, address, city, state, zipCode, cardHolderName, cardNumber, 
            		cvvNumber, country, expMonth, expYear);
            
            // Verify order summary before placing order
            String orderSummary = checkoutPage.getOrderSummary();
            Assert.assertNotNull(orderSummary, "Order summary should not be null");
            Assert.assertFalse(orderSummary.isEmpty(), "Order summary should not be empty");
            
            // Place order and verify confirmation
            checkoutPage.submitOrder();
            String confirmationMessage = checkoutPage.getOrderConfirmationMessage();
            Assert.assertTrue(confirmationMessage.contains("Thank you"), 
                "Should show order confirmation message");
            
            
        } catch (Exception e) {
            LoggerUtil.error("Checkout process failed: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(priority = 5, description = "Verify order confirmation")
    public void verifyOrderConfirmation() {
    	homePage.clickCategoryTab("ladies_outerwear");
        productListingPage.selectProductByTitle(3);
        productDetailsPage.selectQuantity(3);
        productDetailsPage.selectSize("L");
        productDetailsPage.addToCart();
        productDetailsPage.selectCartOrCheckout("view cart");
        cartPage.proceedToCheckout();
        
        checkoutPage.fillCheckoutForm(
        		"Ruby@example.com", 
        		"9876543210", 
        		"catholine street", 
        		"Chennai", 
        		"TN", 
        		"638300", 
        		"Ruby Fathima", 
        		"1234567887654321", 
        		"321",
        		"Canada",
        		"Mar",
        		"2025");
        checkoutPage.submitOrder();
        
        String confirmationMessage = checkoutPage.getOrderConfirmationMessage();
        Assert.assertNotNull(confirmationMessage, "Confirmation message should not be null");
        Assert.assertTrue(confirmationMessage.contains("Thank you"), 
            "Should show thank you message");
        
    }
}
