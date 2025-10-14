package com.polymershop.tests;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.polymershop.managers.DriverManager;
import com.polymershop.utils.ConfigReader;
import com.polymershop.utils.LoggerUtil;
import com.polymershop.utils.TestUtil;

import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {

	protected WebDriver driver;
    private long startTime;
    public WebDriverWait wait;

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        LoggerUtil.info("Test Class Setup: " + this.getClass().getSimpleName());
       
    }
    
    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void setUp(@Optional ("firefox")String browser) {
        try {
        	
        	 DriverManager.setDriver(browser);
    		 
            startTime = System.currentTimeMillis();
            LoggerUtil.info("Setting up test.....");
            driver = DriverManager.getDriver();
            
          //   Set timeouts
            TestUtil.setTimeouts(driver);
          
     		driver.get(ConfigReader.getUrl());
    		driver.manage().window().maximize();
    		driver.manage().deleteAllCookies();
             
            LoggerUtil.info("Browser launched and navigated to: " + ConfigReader.getUrl());
        } catch (Exception e) {
            LoggerUtil.error("Failed to set up test: " + e.getMessage());
           
        }
    }
    
  
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            // Log test result
            logTestResult(result);
            
            // Capture screenshot on failure
            if (result.getStatus() == ITestResult.FAILURE) {
                TestUtil.captureScreenshot(driver, result.getName());
            }
            
            
            // Log test duration
            long duration = System.currentTimeMillis() - startTime;
            LoggerUtil.info("Test duration: " + duration + "ms");
            
        } catch (Exception e) {
            LoggerUtil.error("Error in tearDown: " + e.getMessage());
        }
    }
    
    @AfterMethod(alwaysRun = true)
    public void tearDownClass() {
        try {
        	if (driver == null) {
    			DriverManager.quitDriver();
    			LoggerUtil.info("Browser Closed");
            }
        } catch (Exception e) {
            LoggerUtil.error("Error closing browser: " + e.getMessage());
        } finally {
            LoggerUtil.info("Test Class Cleanup: " + this.getClass().getSimpleName());
        }
    }
    


    private void logTestResult(ITestResult result) {
        String testName = result.getName();
        String status;
        switch (result.getStatus()) {
            case ITestResult.SUCCESS:
                status = "PASSED";
                break;
            case ITestResult.FAILURE:
                status = "FAILED";
                break;
            case ITestResult.SKIP:
                status = "SKIPPED";
                break;
            default:
                status = "UNKNOWN";
        }
        LoggerUtil.info("Test " + testName + " " + status);
        if (result.getStatus() == ITestResult.FAILURE) {
	        TestUtil.captureScreenshot(driver, result.getName());
	    }
	        driver.manage().deleteAllCookies();
	    
        if (result.getThrowable() != null) {
            LoggerUtil.error("Test failed with exception: " + result.getThrowable().getMessage());
        }
}


    // Helper method to refresh page if needed
    protected void refreshPage() {
        try {
            driver.navigate().refresh();
            TestUtil.waitForPageLoad(driver);
        } catch (Exception e) {
            LoggerUtil.error("Error refreshing page: " + e.getMessage());
        }
    }
}
	
	