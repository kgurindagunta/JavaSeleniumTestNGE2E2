package com.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtil {
	
	public static String getBase64Image() {
		return ((TakesScreenshot)com.drivers.DriverManager.getDriver()).getScreenshotAs(OutputType.BASE64);
	}

}
