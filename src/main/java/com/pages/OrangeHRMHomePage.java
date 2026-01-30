package com.pages;

import org.openqa.selenium.By;

import com.drivers.BasePage;
import com.drivers.DriverManager;
import com.enums.WaitStrategy;
import com.extentReports.ExtentLogger;
import com.extentReports.ExtentTestManager;

public final class OrangeHRMHomePage extends BasePage {
	
	private final By logoutMenu = By.xpath("//span[@class='oxd-userdropdown-tab']");
	private final By btnLogout = By.xpath("//a[text()='Logout']");
	
	public OrangeHRMHomePage clickMenuBtn() {
		//DriverManager.getDriver().findElement(logoutMenu).click();
		click(logoutMenu, WaitStrategy.CLICKABLE, "Menu-Button");
		//ExtentTestManager.getExtentTest().pass("Logout Menu clicked");
		//ExtentLogger.extentLog("Logout Menu clicked");
		return this;
	}
	
	public OrangeHRMHomePage clickLogoutBtn() {
		//DriverManager.getDriver().findElement(btnLogout).click();
		click(btnLogout, WaitStrategy.CLICKABLE, "Logout-Button");
		//ExtentTestManager.getExtentTest().pass("Logout button clicked");
		//ExtentLogger.extentLog("Logout button clicked");
		return this;
	}
	
	public String getPageTitle() {
		return DriverManager.getDriver().getTitle();
	}
}
