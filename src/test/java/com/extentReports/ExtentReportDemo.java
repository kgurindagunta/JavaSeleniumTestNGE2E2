package com.extentReports;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportDemo {

	@Test
	public void test1() throws IOException {
		ExtentSparkReporter spark = new ExtentSparkReporter("index.html");
		ExtentReports extent = new ExtentReports();

		extent.attachReporter(spark);

		spark.config().setDocumentTitle("Kiran Practice");
		spark.config().setTheme(Theme.DARK);
		spark.config().setReportName("Selenium Framework");

		extent.setSystemInfo("Os", "Windows");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester-Name", "Kiran");

		ExtentTest test = extent.createTest("First Test");

		test.pass("Checking the logs");

		ExtentTest test1 = extent.createTest("First Test");

		test1.fail("Checking the logs in second test");
		
		extent.flush();
		
		Desktop.getDesktop().browse(new File("index.html").toURI());

	}

}
