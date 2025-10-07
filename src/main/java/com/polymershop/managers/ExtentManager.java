package com.polymershop.managers;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;

	public static ExtentReports getExtendReports() {
		if (extent == null) {

			String reportpath = System.getProperty("user.dir") + "/reports/PolymerShopReport.html";

			ExtentSparkReporter reporter = new ExtentSparkReporter(reportpath);

			reporter.config().setDocumentTitle("Polymer Shop Test Report");
			reporter.config().setReportName("Automation Test Results");
			reporter.config().setEncoding("utf-8");

			extent = new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("Project", "Polymer Shop E-Commerce Website");
			extent.setSystemInfo("Tester", "Ruby Fathima");
			extent.setSystemInfo("Browser", "Configured in ConfigReader");
		}
		return extent;
	}
}
