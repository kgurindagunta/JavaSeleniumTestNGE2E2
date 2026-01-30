package com.orangeHRM.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.enums.WaitStrategy;
import com.extentReports.ExtentReportsTestUtility;
import com.extentReports.ExtentTestManager;
import com.pages.OrangeHRMLoginPage;
import com.utilities.ReadPropertyFile;

public final class HomePage extends BaseTest {
	
	private HomePage() {
		
	}
	
	
	//@Test
	public void Login1() throws InterruptedException {
//		WebDriver driver = new ChromeDriver(); //Ctrl+Shift+O
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
//		.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		//ExtentReportsTestUtility.createTest("OrangeHRM LoginLogout");
		
		
		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
				.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		Thread.sleep(2000);
		//ExtentTestManager.getExtentTest().info("logged in and logged out");
		System.out.println("The title of page is:" +title);
		
		WaitStrategy wait;
		System.out.println(WaitStrategy.CLICKABLE.name().toLowerCase());
		
		Assert.assertEquals("OrangeHRM", title);
		//ExtentTestManager.getExtentTest().info("Title verification");
	}
	
	
	//@DataProvider(parallel = true)
	public static Object[][] dataProviderTest() {
		
		return new Object[][] {
			{"Admin", "admin123"},{"Admin", "admin123"}
		};
		
	}
	
	//@Test(dataProvider = "dataProviderTest", dataProviderClass = HomePage.class)
	public void LoginDataProvider(String uname, String pass) throws InterruptedException {
//		WebDriver driver = new ChromeDriver(); //Ctrl+Shift+O
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
//		.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		//ExtentReportsTestUtility.createTest("OrangeHRM LoginLogout");
		String title =new OrangeHRMLoginPage().enterUsername(uname)
				.enterPassword(pass).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		Thread.sleep(5000);
		//ExtentTestManager.getExtentTest().info("logged in and logged out");
		System.out.println("The title of page is:" +title);
		
		WaitStrategy wait;
		System.out.println(WaitStrategy.CLICKABLE.name().toLowerCase());
		
		Assert.assertEquals("OrangeHRM", title);
		//ExtentTestManager.getExtentTest().info("Title verification");
	}
	
	@Test
	public void loginLogoutTest() throws InterruptedException {
//		WebDriver driver = new ChromeDriver(); //Ctrl+Shift+O
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
//		.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		//ExtentReportsTestUtility.createTest("OrangeHRM LoginLogout");
		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
				.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		Thread.sleep(2000);
		//ExtentTestManager.getExtentTest().info("logged in and logged out");
		System.out.println("The title of page is:" +title);
		
		WaitStrategy wait;
		System.out.println(WaitStrategy.CLICKABLE.name().toLowerCase());
		
		Assert.assertEquals("OrangeHRM", title);
		//ExtentTestManager.getExtentTest().info("Title verification");
	}
	@Test
	public void newTest() throws InterruptedException {
//		WebDriver driver = new ChromeDriver(); //Ctrl+Shift+O
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
//		.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		//ExtentReportsTestUtility.createTest("OrangeHRM LoginLogout");
		String title =new OrangeHRMLoginPage().enterUsername(ReadPropertyFile.getProperty("username"))
				.enterPassword(ReadPropertyFile.getProperty("password")).clickSubmit().clickMenuBtn().clickLogoutBtn().getPageTitle();
		Thread.sleep(2000);
		//ExtentTestManager.getExtentTest().info("logged in and logged out");
		System.out.println("The title of page is:" +title);
		
		WaitStrategy wait;
		System.out.println(WaitStrategy.CLICKABLE.name().toLowerCase());
		
		Assert.assertEquals("OrangeHRM", title);
		//ExtentTestManager.getExtentTest().info("Title verification");
	}

}
