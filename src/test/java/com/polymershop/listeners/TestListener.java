package com.polymershop.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.polymershop.managers.DriverManager;
import com.polymershop.managers.ExtentManager;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

	private static ExtentReports extent = ExtentManager.getExtendReports();
	private static ExtentTest extentTest;

	// Folder paths for different outcomes
	private final String screenshotDir = System.getProperty("user.dir") + "/reports/screenshots/";
	private final String failDir = screenshotDir + "failed/";
	private final String skipDir = screenshotDir + "skipped/";

	// Utility to capture screenshot
	private String captureScreenshot(String testName, String folder) {
		String path = null;
		try {
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			String fileName = testName + "_" + timestamp + ".png";
			File dest = new File(folder + fileName);

			// Ensure folder exists
			dest.getParentFile().mkdirs();

			// Capture screenshot
			File src = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(src, dest);

			System.out.println("Screenshot captured: " + dest.getAbsolutePath());
			path = dest.getAbsolutePath();
		} catch (IOException e) {
			e.printStackTrace();
			System.err.println("Failed to capture screenshot for test: " + testName);
		}
		return path;
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("🚀 Test Suite Started: " + context.getName());
		System.out.println("Total Tests: " + context.getAllTestMethods().length);
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("\n✅ Test Suite Completed: " + context.getName());
		System.out.println("Passed: " + context.getPassedTests().size());
		System.out.println("Failed: " + context.getFailedTests().size());
		System.out.println("Skipped: " + context.getSkippedTests().size());

		extent.flush(); // Generate Extent report at the end
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(" Test Started: " + result.getName());
		extentTest = extent.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(" Test Passed: " + result.getName());
		extentTest.log(Status.PASS, "Test Passed Successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("❌ Test Failed: " + result.getName());

		String screenshotPath = captureScreenshot(result.getName(), failDir);

		extentTest.log(Status.FAIL, "Test Failed: " + result.getThrowable());
		if (screenshotPath != null) {
			try {
				extentTest.addScreenCaptureFromPath(screenshotPath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		if (result.getThrowable() != null) {
			System.out.println("Failure Details: " + result.getThrowable().getMessage());
			System.out.println("Stack Trace:");
			result.getThrowable().printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(" Test Skipped: " + result.getName());
		String screenshotPath = captureScreenshot(result.getName(), skipDir);
		extentTest.log(Status.SKIP, "Test Skipped");

		if (screenshotPath != null) {
			try {
				extentTest.addScreenCaptureFromPath(screenshotPath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println(" Test Failed Within Success Percentage: " + result.getName());
	}
}
