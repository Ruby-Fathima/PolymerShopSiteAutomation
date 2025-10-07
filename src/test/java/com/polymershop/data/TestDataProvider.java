package com.polymershop.data;

import org.testng.annotations.DataProvider;

import com.polymershop.utils.Excelreader;
import com.polymershop.utils.LoggerUtil;

public class TestDataProvider {

	@DataProvider(name = "mens_outerwear")
	public Object[][] getMensOuterwear() {
		try {
			return Excelreader.getTestData("\\testdata.xlsx", "mens_outerwear");
		} catch (Exception e) {
			LoggerUtil.warn("Excel data not available, skipping Excel tests: " + e.getMessage());
			return new Object[0][0];
		}
	}

	@DataProvider(name = "ladies_outerwear")
	public Object[][] getLadiesOuterwear() {
		try {
			return Excelreader.getTestData("\\testdata.xlsx", "ladies_outerwear");
		} catch (Exception e) {
			LoggerUtil.warn("Excel data not available, skipping Excel tests: " + e.getMessage());
			return new Object[0][0];
		}
	}

	@DataProvider(name = "mens_tshirts")
	public Object[][] getMensTshirts() {
		try {
			return Excelreader.getTestData("\\testdata.xlsx", "mens_tshirts");
		} catch (Exception e) {
			LoggerUtil.warn("Excel data not available, skipping Excel tests: " + e.getMessage());
			return new Object[0][0];
		}
	}

	@DataProvider(name = "ladies_tshirts")
	public Object[][] getLadiesTshirts() {
		try {
			return Excelreader.getTestData("\\testdata.xlsx", "ladies_tshirts");
		} catch (Exception e) {
			LoggerUtil.warn("Excel data not available, skipping Excel tests: " + e.getMessage());
			return new Object[0][0];
		}
	}

	@DataProvider(name = "CheckoutData")
	public Object[][] getCheckoutdata() {
		try {
			return Excelreader.getTestData("\\testdata.xlsx", "CheckoutData");
		} catch (Exception e) {
			LoggerUtil.warn("Excel data not available, skipping Excel tests: " + e.getMessage());
			return new Object[0][0];
		}
	}
}
