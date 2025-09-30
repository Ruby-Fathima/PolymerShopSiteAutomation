package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.polymershop.pages.HomePage;
import com.polymershop.pages.ProductDetailsPage;
import com.polymershop.pages.ProductListingPage;

public class ProductDetailsPageTests extends BaseTest {

	public HomePage homePage;
	public ProductListingPage productListingPage;
	public ProductDetailsPage productDetailsPage;

	@BeforeClass
	public void setUp() {
		super.setUp();
		homePage = new HomePage(driver);
		productListingPage = new ProductListingPage(driver);
		productDetailsPage = new ProductDetailsPage(driver);

		homePage.clickCategoryTab("mens_tshirts");
		productListingPage.clickProductTitle(5);
		
	}

	@Test(priority =1)
	public void checkProductDetailsVisible() {
		productDetailsPage.productDetails();
	}
	@Test(priority =2)
	public void checkProductDescription() {
		productDetailsPage.productDescription();
	}

	@Test(priority =3)
	public void testProductSize() {
		productDetailsPage.selectSize("XL");
	}
	@Test(priority =4)
	public void testSelectQuantity() {
		productDetailsPage.selectQuantity(5);
	}
	@Test(priority =5)
	public void clickaddTocartButton() {
		productDetailsPage.addToCart();
	}
	@Test(priority =6)
	public void verfiyImageVisible() {
		productDetailsPage.IsImageVisible();
	}
	@Test(priority =7)
	public void verfiyNavigatToCartByPopup() {
		productDetailsPage.selectCartorCheckout("checkout");
		driver.navigate().back();
	}
	@Test(priority =8)
	public void NavigateToCartPage() {
		productDetailsPage.NavigateTocartbyCartIcon();
	}
	
	  @AfterClass
	   public void tearDown() {
		   if (driver != null) {
	   }
	           driver.quit();
	  }
	   
}
	