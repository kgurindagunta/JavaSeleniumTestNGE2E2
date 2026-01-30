package com.testlisteners;

import org.testng.IRetryAnalyzer;

import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{

	int maxcount= 2, count=0;
	@Override
	public boolean retry(ITestResult result) {
		
		if(count<maxcount) {
			count++;
			return true;
		}
		
		return false;
	}
	

}
