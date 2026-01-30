package com.orangeHRM.tests;

import java.util.Map;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.annotations.FrameworkAnnotation;
import com.drivers.DriverManager;
import com.enums.WaitStrategy;
import com.pages.OrangeHRMLoginPage;
import com.utilities.DataProviderUtil;
import com.utilities.ReadPropertyFile;

public final class LoginPage extends BaseTest {
	
	private LoginPage() {
		
	}
    
	@FrameworkAnnotation(author = {"kiran", "Gurindagunta"}, category = {"Smoke", "Sanity"})
	//@Test
	public void Login() throws InterruptedException {
//		WebDriver driver = new ChromeDriver(); //Ctrl+Shift+O
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		DriverManager.getDriver().findElement(By.xpath("//input[@name='username']")).sendKeys(ReadPropertyFile.getProperty("username"));
		DriverManager.getDriver().findElement(By.xpath("//input[@name='password']")).sendKeys(ReadPropertyFile.getProperty("password"));
		
		Thread.sleep(5000);
	}
	
	@FrameworkAnnotation(author = {"kiran", "Gurindagunta"}, category = {"Smoke", "Sanity"})
	@Test(dataProvider = "getDataDetails", dataProviderClass = DataProviderUtil.class)
	public void loginLogoutTest(Map<String,String>data) throws InterruptedException {
//		WebDriver driver = new ChromeDriver(); //Ctrl+Shift+O
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
//		.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		//ExtentReportsTestUtility.createTest("OrangeHRM LoginLogout");
		String title =new OrangeHRMLoginPage().enterUsername(data.get("username"))
				.enterPassword(data.get("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		Thread.sleep(2000);
		//ExtentTestManager.getExtentTest().info("logged in and logged out");
		System.out.println("The title of page is:" +title);
		
		System.out.println(WaitStrategy.CLICKABLE.name().toLowerCase());
		
		Assert.assertEquals("OrangeHRM", title);
		//ExtentTestManager.getExtentTest().info("Title verification");
	}
	
	@FrameworkAnnotation(author = {"kiran", "Gurindagunta"}, category = {"Smoke", "Sanity"})
	@Test(dataProvider = "getDataDetails", dataProviderClass = DataProviderUtil.class)
	public void newTest(Map<String,String>data) throws InterruptedException {
//		WebDriver driver = new ChromeDriver(); //Ctrl+Shift+O
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
//		.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		//ExtentReportsTestUtility.createTest("OrangeHRM LoginLogout");
		String title =new OrangeHRMLoginPage().enterUsername(data.get("username"))
				.enterPassword(data.get("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		Thread.sleep(2000);
		//ExtentTestManager.getExtentTest().info("logged in and logged out");
		System.out.println("The title of page is:" +title);
		
		System.out.println(WaitStrategy.CLICKABLE.name().toLowerCase());
		
		Assert.assertEquals("OrangeHRM", title);
		//ExtentTestManager.getExtentTest().info("Title verification");
	}
	

}
