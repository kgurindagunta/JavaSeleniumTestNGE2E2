package com.utilities;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

import com.constants.FrameworkConstants;

public final class DataProviderUtil {
	
	private DataProviderUtil() {
		
	}
	
	@DataProvider(parallel = true)
	public static Object[] getDataDetails(Method m) {
		
		String testName = m.getName();
		
		List<Map<String, String>>list =ExcelUtil.excelData("Sheet1", FrameworkConstants.getExcelMethodDataProviderBrowserPath());
		
		List<Map<String,String>>smallList = new ArrayList<Map<String,String>>();
		
		for(int i=0;i<list.size();i++) {
			if(list.get(i).get("testname").equalsIgnoreCase(testName)) {
				if(list.get(i).get("execute").equalsIgnoreCase("yes")) {
					smallList.add(list.get(i));
				}
			}
		}
		
		
		return smallList.toArray();
		
	}
	
public static Object[] getDataDetails1() {
		
		
		
		List<Map<String, String>>list =ExcelUtil.excelData("Sheet1", FrameworkConstants.getExcelMethodDataProviderFilePath());
		
//		List<Map<String,String>>smallList = new ArrayList<Map<String,String>>();
//		
//		for(int i=0;i<list.size();i++) {
//			if(list.get(i).get("testname").equalsIgnoreCase(testName)) {
//				if(list.get(i).get("execute").equalsIgnoreCase("yes")) {
//					smallList.add(list.get(i));
//				}
//			}
//		}
		
		
		return list.toArray();
		
	}
	
	public static void main(String args[])  {
		Object[]obj = DataProviderUtil.getDataDetails1();
		List<Map<String,String>>list = new ArrayList<Map<String,String>>();
		for(int i=0;i<obj.length;i++) {
			list.add((Map<String, String>) obj[i]);
		}
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i));
		}
		
	}

}
