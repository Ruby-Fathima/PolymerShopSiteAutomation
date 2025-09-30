package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.polymershop.pages.HomePage;
import com.polymershop.pages.ProductListingPage;

public class ProductListingPageTests extends BaseTest {

    public ProductListingPage productListingPage;
    public HomePage homePage;
  
   
    @BeforeClass
    public void setUp() {
    	super.setUp();
    	homePage= new HomePage(driver);
        productListingPage = new ProductListingPage(driver);
        homePage.clickCategoryTab("ladies_outerwear");
    }

    @Test(priority=1)
    public void verifyAvailableItems() {
    	productListingPage.availableItems();
    }
    
    @Test(priority=2)
    public void verifyProductTitle()  {
    	
        productListingPage.getProductTitle(5);    
       
    }
    
    @Test(priority=3)
    public void VerifygetProductPrice()  {
    	
    	productListingPage.getProductPrice(5); 
    	
    }
    
    @Test(priority=4)
    public void scrollIntoViewProduct()  {
    	
        productListingPage.scrollIntoViewProducts();    
    }
    
    
    @Test(priority=5)
    public void NavigateToProductDetailPage()  {
    	
        productListingPage.clickProductTitle(5);    
        driver.navigate().back();
    }
    
    @Test(priority=6)
    public void NavigateToProductDetailPageByImage() {
    	
        productListingPage.clickProductImage(3);    
    }
    
 
   @AfterClass
   public void tearDown() {
	   if (driver != null) {
   }
           driver.quit();
  }
   
}

