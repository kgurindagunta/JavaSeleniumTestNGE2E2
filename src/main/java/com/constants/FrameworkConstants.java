package com.constants;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.utilities.ReadPropertyFile;

public class FrameworkConstants {
	
	private static String EXTENTPATH = System.getProperty("user.dir")+"/extent-output/";
	
	private static String ExcelMethodFile = System.getProperty("user.dir")+"/src/main/resources/Testdata.xls";
	
	private static String ExcelDataProviderFile = System.getProperty("user.dir")+"/src/main/resources/ExcelDataForDataProvider.xls";
	private static String ExcelDataProviderFileBrowser = System.getProperty("user.dir")+"/src/main/resources/DriverExcel.xls";
	
	public static String getExcelMethodFilePath() {
		return ExcelMethodFile;
	}
	
	public static String getExcelMethodDataProviderBrowserPath() {
		return ExcelDataProviderFileBrowser;
	}
	
	public static String getExcelMethodDataProviderFilePath() {
		return ExcelDataProviderFile;
	}
	
	
	public static String setExtentPath() {
		
		String ExtentFilepath = null;
		if(ReadPropertyFile.getProperty("overridereports").equalsIgnoreCase("yes")) {
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
			Date date =  new Date();
			String Dateformat =sdf.format(date);
			ExtentFilepath = EXTENTPATH+Dateformat+"index.html";			
		}
		else {
			ExtentFilepath = EXTENTPATH;
			
		}
		return ExtentFilepath;
		
	}
	
	private static String path = setExtentPath();
	
	public static String getExpentPath() {
		
		return path;
	}

}
