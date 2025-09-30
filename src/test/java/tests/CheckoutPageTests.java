package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.polymershop.pages.CartPage;
import com.polymershop.pages.CheckoutPage;
import com.polymershop.pages.HomePage;
import com.polymershop.pages.ProductDetailsPage;
import com.polymershop.pages.ProductListingPage;


public class CheckoutPageTests extends BaseTest {

	public HomePage homePage;
	public ProductListingPage productListingPage;
	public ProductDetailsPage productDetailsPage;
	public CartPage cartPage;
	public CheckoutPage checkoutPage;
	
	
	@BeforeClass
	public void setUp() {
		super.setUp();
		homePage = new HomePage(driver);
		productListingPage = new ProductListingPage(driver);
		productDetailsPage = new ProductDetailsPage(driver);
		cartPage = new CartPage(driver);
		checkoutPage= new CheckoutPage(driver);
		
		
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.clickProductTitle(5);
		
		productDetailsPage.selectQuantity(3);
		productDetailsPage.selectSize("L");
		productDetailsPage.addToCart();
		productDetailsPage.NavigateTocartbyCartIcon();
		
		cartPage.changeQuantity(7);
		cartPage.checkoutButton();
}
	
	@Test
	public void isCheckoutPageLoaded() {
		checkoutPage.checkoutPageLoaded();
	}
	@Test(priority=1)
	public void printPersonalDetails() {
		checkoutPage.personalDetails();
	}
	@Test(priority=1)
	public void getOrderSummary() {
		checkoutPage.OrderSummary();
	}
	@Test(priority=3)
	public void checkTotalProductPrice() {
		checkoutPage.TotalProductPrice();
		}
	@Test(priority=4)
	public void clickplaceOrder() {
		checkoutPage.placeOrder();
	}
	@Test(priority=5)
	public void getorderConfirmation() {
		checkoutPage.orderConfirmation();
	}
	@AfterClass
	   public void tearDown() {
		   if (driver != null) {
	   }
	           driver.quit();
	  }
}
