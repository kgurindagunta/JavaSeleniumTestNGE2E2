package com.drivers;

import java.io.IOException;
import java.util.Objects;

import com.factories.DriverFactory;

public final class Driver {
		
//	public static WebDriver driver;
	
	
	
	public static void initDriver(String browser) throws IOException {
		if(Objects.isNull(DriverManager.getDriver())) {
			DriverManager.setDriver(DriverFactory.getDriverFactoryDriver(browser));
		}
		
	}
	
	public static void closeDriver() {
		if(Objects.nonNull(DriverManager.getDriver())) {
			DriverManager.getDriver().quit();
			DriverManager.removeDriver();
			}	
	}

}
