package com.factories;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.drivers.DriverManager;
import com.enums.WaitStrategy;

public class ExplicitWaitFactory {

	public static WebElement performExplicitWait(By by, WaitStrategy waitStrategy) {

		WebElement element = null;

		if (waitStrategy == WaitStrategy.CLICKABLE) {
			element = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30))
					.until(ExpectedConditions.elementToBeClickable(by));

		} else if (waitStrategy == WaitStrategy.VISIBLE) {
			element = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30))
					.until(ExpectedConditions.presenceOfElementLocated(by));
		}
		return element;
	}
	
	
}
