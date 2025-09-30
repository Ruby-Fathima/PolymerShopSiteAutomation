package tests;


import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.polymershop.pages.CartPage;
import com.polymershop.pages.HomePage;
import com.polymershop.pages.ProductDetailsPage;
import com.polymershop.pages.ProductListingPage;

public class CartPageTests extends BaseTest {

	private  int Product_quntity =7;
	
	public HomePage homePage;
	public ProductListingPage productListingPage;
	public ProductDetailsPage productDetailsPage;
	public CartPage cartPage;
	
	
	@BeforeClass
	public void setUp() {
		super.setUp();
		super.tearDown();
		homePage = new HomePage(driver);
		productListingPage = new ProductListingPage(driver);
		productDetailsPage = new ProductDetailsPage(driver);
		cartPage = new CartPage(driver);
		
		
		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.clickProductTitle(5);
		
		productDetailsPage.selectQuantity(3);
		productDetailsPage.selectSize("M");
		productDetailsPage.addToCart();
		productDetailsPage.NavigateTocartbyCartIcon();
		
	}
	
	@Test(priority =1)
	public void checkProductDetailsVisible() {
		cartPage.productDetailsVisible();
	}
	
	@Test(priority =2)
	public void changequantityInCartPage() {
		cartPage.changeQuantity(Product_quntity);
	}

	@Test(priority =3)
	public void checkProductSize() {
		cartPage.productPrice();
	}
	@Test(priority =4)
	public void checkCartTotalPrice() {
		cartPage.cartTotalPrice();
		
	}
	@Test(priority =5)
	public void clickCheckoutButton() {
		cartPage.checkoutButton();
		driver.navigate().back();
	}
	@Test(priority =6)
	public void clickRemoveItem() {
		cartPage.removeItem();
	}
	@Test(priority =6)
	public void verifyCartEmptyText() {
		cartPage.cartEmptyText();
	}
	 @AfterClass
	   public void tearDown() {
		   if (driver != null) {
	   }
	           driver.quit();
	  }
}
