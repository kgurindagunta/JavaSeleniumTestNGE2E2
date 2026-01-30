package com.orangeHRM.tests;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.drivers.Driver;
import com.drivers.DriverManager;
import com.extentReports.ExtentReportsTestUtility;
import com.extentReports.ExtentTestManager;
import com.utilities.ReadPropertyWithJson;			

public class BaseTest {		

	protected BaseTest() {

	}
	
//	@BeforeSuite
//	public void suiteSetup() {
//		ExtentReportsTestUtility.setupReports();
//		
//	}
//	
//	@AfterSuite
//	public void suiteTearDown() throws IOException {
//		ExtentReportsTestUtility.unloadReports();
//		
//	}

	
	@BeforeMethod()
	public void setUp(Object[] data) throws IOException {
		
		
		Map<String,String>map = (Map<String, String>) data[0];        
		Driver.initDriver(map.get("browser"));
		DriverManager.getDriver().get(ReadPropertyWithJson.readJsonData("url"));
		

	}

	@AfterMethod
	public void tearDown() {
		Driver.closeDriver();

	}
}
