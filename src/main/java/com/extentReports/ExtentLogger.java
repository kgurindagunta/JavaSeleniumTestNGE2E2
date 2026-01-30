package com.extentReports;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.utilities.ReadPropertyFile;
import com.utilities.ScreenshotUtil;

public class ExtentLogger {

	public static void extentLog(String message) {

		ExtentTestManager.getExtentTest().pass(message);

	}

	public static void onTestPass(String message) {

		ExtentTestManager.getExtentTest().pass(message);

	}
	

	public static void onTestFailure(String message) {

		ExtentTestManager.getExtentTest().fail(message);

	}

	public static void onTestSkip(String message) {

		ExtentTestManager.getExtentTest().skip(message);

	}
	
	public static void onTestPass(String message, String isScreenshotRequired) {
		if(ReadPropertyFile.getProperty("passedstepsscreenshots").equalsIgnoreCase(isScreenshotRequired)) {
			ExtentTestManager.getExtentTest().pass(message, MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtil.getBase64Image()).build());
			
		}
	}
	
	public static void onTestFail(String message, String isScreenshotRequired) {
		if(ReadPropertyFile.getProperty("passedstepsscreenshots").equalsIgnoreCase(isScreenshotRequired)) {
			ExtentTestManager.getExtentTest().fail(message, MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtil.getBase64Image()).build());
			
		}
	}
	
	public static void onTestSkip(String message, String isScreenshotRequired) {
		if(ReadPropertyFile.getProperty("passedstepsscreenshots").equalsIgnoreCase(isScreenshotRequired)) {
			ExtentTestManager.getExtentTest().skip(message, MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotUtil.getBase64Image()).build());
			
		}
	}
		
		
	}

