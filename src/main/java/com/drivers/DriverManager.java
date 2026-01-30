package com.drivers;

import org.openqa.selenium.WebDriver;

public class DriverManager {
	
public final static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();

  private DriverManager() {
	  
  }
	
			
	public static WebDriver getDriver() {
		return driver.get();
	}
	
	public static void setDriver(WebDriver ref) {
		driver.set(ref);
	}
	
	public static void removeDriver() {
		driver.remove();
	}
	

}
