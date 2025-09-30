package tests;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.polymershop.pages.Category;
import com.polymershop.pages.HomePage;

import utilities.LoggerUtil;

public class HomePageTests extends BaseTest {

	public HomePage homePage;

	@BeforeMethod
	public void setupTest() {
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

		homePage.isCategoryDisplayed();	
	}
	
	
	@Test(priority = 3, description = "Verify Mens Outerwear navigation works ")
	public void clickMensOuterwear() {
		
		homePage.clickCategoryTab("mens_outerwear");
		
	}

	@Test(priority = 4, description = "Verify Men's T-shirts navigation works")
	public void displayMensTshirts() {

		homePage.categoryTabDisplayed(3);
	}
	
	@Test(priority = 5, description = "Verify category tab diaplay")
	public void displayTabCategory() {
		
		homePage.categoryTabDisplayed(1);
	}

	

	@Test(priority = 6, description = "Verify Shop Now works")
	public void testShopNowButton() {

		homePage.ShopNowButton("ladies_tshirts");
		

	}

	@Test(priority = 7, description = "verify Image navigation works")
	public void testCategoryImage() {

		homePage.clickCategoryImage(Category.LADIES_OUTERWEAR);
		LoggerUtil.info("Successfully clicked product Image");
	}


	@Test(priority = 8, description = "verify  Cart Icon works")
	public void testClickCartIcon() {

		homePage.clickCartIcon();
		
	}

	@Test(priority = 9, description = "verify Cart Icon is diaplyed")
	public void testCartIconDisplay() {
		homePage.displayCartIcon();
	}
	
	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
