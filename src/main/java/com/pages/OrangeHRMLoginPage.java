package com.pages;

import org.openqa.selenium.By;

import com.drivers.BasePage;
import com.enums.WaitStrategy;
import com.extentReports.ExtentLogger;
import com.extentReports.ExtentTestManager;

public final class OrangeHRMLoginPage extends BasePage {
	
	
	private final By txtBoxUsername = By.xpath("//input[@name='username']");
	private final By txtPassword = By.xpath("//input[@name='password']");
	private final By btnSubmit = By.xpath("//button");
	
	public OrangeHRMLoginPage enterUsername(String uname) {
		enterDetais(txtBoxUsername, WaitStrategy.VISIBLE, uname,"username");
		//ExtentTestManager.getExtentTest().pass("Username entered");
		//ExtentLogger.extentLog("Username entered");
		//DriverManager.getDriver().findElement(txtBoxUsername).sendKeys(uname);
		return new OrangeHRMLoginPage();
	}
	
	public OrangeHRMLoginPage enterPassword(String pass) {
		//DriverManager.getDriver().findElement(txtPassword).sendKeys(pass);
		enterDetais(txtPassword, WaitStrategy.VISIBLE, pass, "Password");
		//ExtentTestManager.getExtentTest().pass("Password entered");
		//ExtentLogger.extentLog("password entered");
		return this;
	}
	
	public OrangeHRMHomePage clickSubmit() {
		//DriverManager.getDriver().findElement(btnSubmit).click();
		click(btnSubmit, WaitStrategy.CLICKABLE,"Submit-button");
		//ExtentTestManager.getExtentTest().pass("LoginButton clicked");
		//ExtentLogger.extentLog("LoginButton clicked");
		return new OrangeHRMHomePage();
	}
}
