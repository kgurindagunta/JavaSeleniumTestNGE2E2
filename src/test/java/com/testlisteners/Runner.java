package com.testlisteners;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Runner {
	
	//@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before Suite in Runner");
		
	}
	
	//@AfterSuite
	public void afterSuite() {
		System.out.println("After Suite in Runner");
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Before Method in Runner");
		
	}
	
	@AfterMethod
	public void afterMethod() {
		System.out.println("After Method in Runner");
		
	}
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("Before Test in Runner");
		
	}
	
	@AfterTest
	public void afterTest() {
		System.out.println("After Test in Runner");
		
	}
	
	@Test
	public void test1() {
		System.out.println("Printing test1");
	}
	
	@Test
	public void test2() {
		System.out.println("printing test2");
		Assert.assertTrue(false);
	}
	
	@Test
	public void test3() {
		System.out.println("printing test3");
	}

}
