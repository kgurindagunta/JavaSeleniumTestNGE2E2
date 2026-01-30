package com.factories;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.enums.PropertyFileEnums;
import com.utilities.ReadPropertyFile;

public class DriverFactory {


	public static WebDriver getDriverFactoryDriver(String browser) throws MalformedURLException {

		WebDriver driver =null;

		
			if(browser.equalsIgnoreCase("chrome")) {

				if(ReadPropertyFile.getProperty(PropertyFileEnums.REMOTEDRIVER.toString().toLowerCase()).equalsIgnoreCase("yes")) {

					DesiredCapabilities cap = new DesiredCapabilities();
					cap.setBrowserName("chrome");

					driver =new RemoteWebDriver(new URL("http://localhost:4444/"), cap);	
				}
				else {
					driver =new ChromeDriver();
				}
			}
			else if(browser.equalsIgnoreCase("firefox")) {

				if(ReadPropertyFile.getProperty(PropertyFileEnums.REMOTEDRIVER.toString().toLowerCase()).equalsIgnoreCase("yes")) {

					DesiredCapabilities cap = new DesiredCapabilities();
					cap.setBrowserName("firefox");

					driver =new RemoteWebDriver(new URL("http://localhost:4444/"), cap);	
				}
				else {
					driver =new FirefoxDriver();
				}
			}
		return driver;

	}

}
