package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	public static Object[][] readExcel() throws IOException {
		
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/creds.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int rows = sheet.getLastRowNum();
		int columns = sheet.getRow(0).getLastCellNum();
		
		
		Object[][] obj = new Object[rows][columns] ;
		
		for(int i=1;i<=rows;i++) {
			for(int j=0;j<columns;j++) {
				
				obj[i-1][j] = sheet.getRow(i).getCell(j).toString();	
			}
		}
		
		return obj;		
		}
	
	public static void main() throws IOException {
		System.out.println(readExcel());
	}
}
