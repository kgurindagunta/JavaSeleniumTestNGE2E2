package com.extentReports;

import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {
	
	
	
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();
	
	public static ExtentTest getExtentTest() { //using static so that this is only accesible to the package 
		return test.get();
	}
	
	  static void setExtentTest(ExtentTest extentTest) {
		test.set(extentTest);
			
	}
	
	 static void removeExtentTest() {
		test.remove();
	}

}
