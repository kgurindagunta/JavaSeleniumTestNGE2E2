package com.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.Exceptions.InvalidPathExcelException;
import com.constants.FrameworkConstants;

public class ExcelUtil {
	
	
	
	public static List<Map<String, String>> excelData(String sheetName, String Filepath)  {
		
		FileInputStream fis;
		try {
			fis = new FileInputStream(Filepath);
		} catch (FileNotFoundException e) {
			throw new InvalidPathExcelException("Excel File path is not found");
		}
		
		XSSFWorkbook workbook;
		try {
			workbook = new XSSFWorkbook(fis);
		} catch (IOException e) {
			throw new InvalidPathExcelException("Excel Workbook File path is not found");
			
		}
		
		XSSFSheet sheet = workbook.getSheet(sheetName);
		
		int rows = sheet.getLastRowNum();
		int columns = sheet.getRow(0).getLastCellNum();
		
	//	Object[] obj =new Object[rows];
		
		Map<String,String> map;
		
		List<Map<String,String>> list = new ArrayList<Map<String,String>>();
		
		for(int i=1;i<=rows;i++) {
			
			map = new HashMap<String, String>();
			for(int j=0;j<columns;j++) {
				String key = sheet.getRow(0).getCell(j).toString();
				String value = sheet.getRow(i).getCell(j).toString();
				map.put(key, value);
			}
			list.add(map);
			
		}
		return list;
		
		
	}
	
	public static void main(String []args) {
		
		int length=ExcelUtil.excelData("Sheet1",FrameworkConstants.getExcelMethodFilePath()).size();
		for(int i=0;i<length;i++) {
			System.out.println(ExcelUtil.excelData("Sheet1",FrameworkConstants.getExcelMethodFilePath()).get(i).get("testname") +" : " +ExcelUtil.excelData("Sheet1",FrameworkConstants.getExcelMethodFilePath()).get(i).get("testdescription") +" : " +ExcelUtil.excelData("Sheet1",FrameworkConstants.getExcelMethodFilePath()).get(i).get("execute")+" : " +ExcelUtil.excelData("Sheet1",FrameworkConstants.getExcelMethodFilePath()).get(i).get("priority") +" : " +ExcelUtil.excelData("Sheet1",FrameworkConstants.getExcelMethodFilePath()).get(i).get("count"));	
		}
		
	}
	
	
//	Map<String,String> map1 = new HashMap<String, String>();
//	Map<String,String> map2 = new HashMap<String, String>();
//	
//	public  Object[] setupMap() {
//		map1.put("kiran", "1");
//		map1.put("Keethana", "2");
//		map1.put("Rani", "3");
//		map1.put("Srinivas", "4");
//		
//		map2.put("kiran", "1");
//		map2.put("Keethana", "2");
//		map2.put("Rani", "3");
//		map2.put("Srinivas", "4");
//		
//		Object[] obj = {map1,map2};
//		
//		return obj;
//		
//		
//		
//	}
//	
//	public static  void main(String []args) {
//		
//		ExcelUtil util = new ExcelUtil();
//
//		List<Map<String,String>> lit = new ArrayList<Map<String, String>>();
//		
//		Object[] obj = util.setupMap();
//		
//		for(int i=0;i<obj.length;i++) {
//			lit.add((Map<String, String>) obj[i]);
//		}
//		
//		System.out.println(lit.get(0).get("Rani"));
//		
//		
//		
//	}

}
