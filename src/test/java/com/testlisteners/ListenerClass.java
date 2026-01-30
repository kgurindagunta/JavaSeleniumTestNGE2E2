package com.testlisteners;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerClass implements ITestListener, ISuiteListener {
	
	public void onStart(ISuite suite) {
		System.out.println("Before Suite");
	}

	public void onFinish(ISuite suite) {
		System.out.println("After Suite");
	}

	public void onTestStart(ITestResult result) {
		System.out.println("At test start");
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("On Test success");
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("On Test Failure");
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("On Skipping");
	}

	

}
