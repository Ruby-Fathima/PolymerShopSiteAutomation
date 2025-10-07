package com.polymershop.suites;

import org.testng.TestNG;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;
import org.testng.xml.XmlClass;

import java.util.ArrayList;
import java.util.List;

public class TestNGRunner {
    
    public static void main(String[] args) {
        TestNG testng = new TestNG();
        
        // Create suite
        XmlSuite suite = new XmlSuite();
        suite.setName("Polymer Shop Test Suite");
        suite.setParallel(XmlSuite.ParallelMode.TESTS);
        suite.setThreadCount(1);
        
        // Firefox Tests
        XmlTest firefoxTest = new XmlTest(suite);
        firefoxTest.setName("Firefox Tests");
        firefoxTest.addParameter("browser", "firefox");
        
        List<XmlClass> firefoxClasses = new ArrayList<>();
        firefoxClasses.add(new XmlClass("com.polymershop.tests.HomePageTests"));
        firefoxClasses.add(new XmlClass("com.polymershop.tests.ProductListingPageTests"));
        firefoxClasses.add(new XmlClass("com.polymershop.tests.ProductDetailsPageTests"));
        firefoxClasses.add(new XmlClass("com.polymershop.tests.CheckoutPageTests"));
        firefoxClasses.add(new XmlClass("com.polymershop.tests.CartPageTests"));
        firefoxTest.setXmlClasses(firefoxClasses);
        
        
        // Chrome Tests
        XmlTest chromeTest = new XmlTest(suite);
        chromeTest.setName("Chrome Tests");
        chromeTest.addParameter("browser", "chrome");
        
        List<XmlClass> chromeClasses = new ArrayList<>();
        chromeClasses.add(new XmlClass("com.polymershop.tests.HomePageTests"));
        chromeClasses.add(new XmlClass("com.polymershop.tests.ProductListingPageTests"));
        chromeClasses.add(new XmlClass("com.polymershop.tests.ProductDetailsPageTests"));
        chromeClasses.add(new XmlClass("com.polymershop.tests.CheckoutPageTests"));
        chromeClasses.add(new XmlClass("com.polymershop.tests.CartPageTests"));
        chromeTest.setXmlClasses(chromeClasses);
        
  
        
        // Set suite and run
        List<XmlSuite> suites = new ArrayList<>();
        suites.add(suite);
        testng.setXmlSuites(suites);
        testng.run();
    }
}
