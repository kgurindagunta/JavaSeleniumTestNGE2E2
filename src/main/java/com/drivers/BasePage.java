package com.drivers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.enums.WaitStrategy;
import com.extentReports.ExtentLogger;
import com.factories.ExplicitWaitFactory;

public class BasePage {
	
//	private void waitElementVisible(By by) {
//		new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30)).
//		until(ExpectedConditions.presenceOfElementLocated(by));
//	}
//	
//	private void waitElementClickable(By by) {
//		
//		new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30))
//		.until(ExpectedConditions.elementToBeClickable(by));
//	}
	
	private void waitElementVisible(By by) {
		new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30)).
		until(ExpectedConditions.presenceOfElementLocated(by));
	}
	
	private void waitElementClickable(By by) {
		
		new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30))
		.until(ExpectedConditions.elementToBeClickable(by));
	}
			
	//}
	
	
	
	protected void click(By by, WaitStrategy waitStrategy, String elementName) {
//		if(waitStrategy == WaitStrategy.CLICKABLE) {
//			waitElementClickable(by);
//		}
//		else if(waitStrategy == WaitStrategy.VISIBLE) {
//			waitElementVisible(by);
//		}
//		DriverManager.getDriver().findElement(by).click();
		
		WebElement element =ExplicitWaitFactory.performExplicitWait(by, waitStrategy);
		element.click();
		ExtentLogger.extentLog(elementName +" is clicked ");
		ExtentLogger.onTestPass(elementName, "yes");
	}
	
	protected void enterDetais(By by, WaitStrategy waitStrategy, String value, String elementName) {
//		if(waitStrategy== WaitStrategy.CLICKABLE) {
//			waitElementClickable(by);
//		}
//		else if(waitStrategy == WaitStrategy.VISIBLE) {
//			waitElementVisible(by);
//		}
//		DriverManager.getDriver().findElement(by).sendKeys(value);
		WebElement element =ExplicitWaitFactory.performExplicitWait(by, waitStrategy);
		element.sendKeys(value);
		ExtentLogger.extentLog(elementName +" is entered in textbox ");
		ExtentLogger.onTestPass(elementName, "yes");
		
	}

}
