package com.extentReports;

import java.awt.Desktop;

import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.constants.FrameworkConstants;



public class ExtentReportsTestUtility {

	public static ExtentReports extent;
	//public static String extentPath = FrameworkConstants.getExtentPath();



	public static void setupReports()  {
		ExtentSparkReporter spark = new ExtentSparkReporter(FrameworkConstants.getExpentPath());
		extent = new ExtentReports();

		extent.attachReporter(spark);

		spark.config().setDocumentTitle("Kiran Practice");
		spark.config().setTheme(Theme.DARK);
		spark.config().setReportName("Selenium Framework");

		extent.setSystemInfo("Os", "Windows");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester-Name", "Kiran");
		
	}

	public static void unloadReports() throws IOException {
		
				
		extent.flush();

		Desktop.getDesktop().browse(new File(FrameworkConstants.getExpentPath()).toURI());

	}
	
	public static void createTest(String testName) {
		ExtentTest test = extent.createTest(testName);
		ExtentTestManager.setExtentTest(test);
		
	}
	
	public static void removeExtentTest() {
		ExtentTestManager.removeExtentTest();
	}
}
