package com.listeners;

import java.io.IOException;

import java.util.Arrays;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.annotations.FrameworkAnnotation;
import com.constants.FrameworkConstants;
import com.extentReports.ExtentLogger;
import com.extentReports.ExtentReportsTestUtility;
import com.extentReports.ExtentTestManager;

public class ListenerClass implements ITestListener, ISuiteListener {

	public void onStart(ISuite suite) {
		ExtentReportsTestUtility.setupReports();


	}

	public void onFinish(ISuite suite) {

		try {
			ExtentReportsTestUtility.unloadReports();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ExtentReportsTestUtility.removeExtentTest();



	}


	public void onTestStart(ITestResult result) {
		ExtentReportsTestUtility.createTest(result.getMethod().getMethodName());
		assignAuthors(result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(FrameworkAnnotation.class).author());
		assignCategory(result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(FrameworkAnnotation.class).category());

	}


	public void onTestSuccess(ITestResult result) {
		ExtentLogger.onTestPass(result.getMethod().getMethodName() +" is " +" passed " );
		ExtentLogger.onTestPass(result.getMethod().getMethodName(), "yes");

	}


	public void onTestFailure(ITestResult result) {
		ExtentLogger.onTestFailure(result.getMethod().getMethodName() +" is " +" failed " );

		ExtentLogger.onTestFail(result.getMethod().getMethodName(), "yes");
		ExtentLogger.onTestFail(result.getThrowable().toString(), "yes");
		ExtentLogger.onTestFail(Arrays.toString(result.getThrowable().getStackTrace()), "yes");
		ExtentLogger.onTestFail(Arrays.toString(result.getThrowable().getStackTrace()), "yes");

	}


	public void onTestSkipped(ITestResult result) {
		ExtentLogger.onTestSkip(result.getMethod().getMethodName() +" is " +" skipped " );


	}

	public void assignAuthors(String arr[]) {

		for(int i=0;i<arr.length;i++) {

			ExtentTestManager.getExtentTest().assignAuthor(arr[i]);

		}

	}

	public void assignCategory(String arr[]) {

		for(int i=0;i<arr.length;i++) {

			ExtentTestManager.getExtentTest().assignCategory(arr[i]);

		}

	}



}
