package com.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.enums.PropertyFileEnums;
import com.utilities.ReadPropertyFile;

public class RetryListener implements IRetryAnalyzer {

	
	int count =0, MAX_RETRIES =1;
	@Override
	public boolean retry(ITestResult result) {
		
		//String str = PropertyFileEnums.RETRYREQUIRED.toString();
		
		if(ReadPropertyFile.getProperty(PropertyFileEnums.RETRYREQUIRED.toString()).toLowerCase().equalsIgnoreCase("yes")) {
			if(count<MAX_RETRIES) {
				count++;
				return true;
			}
		}
		
		
		return false;
	}
	
//	public static void main(String args[]) {
//		//String str =ReadPropertyFile.getProperty(PropertyFileEnums.RETRYREQUIRED);
//		System.out.println(PropertyFileEnums.RETRYREQUIRED.toString());
//		System.out.println(ReadPropertyFile.getProperty(PropertyFileEnums.RETRYREQUIRED.toString().toLowerCase()));
//		//System.out.println(str);
//	}

}
