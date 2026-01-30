package com.orangeHRM.tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.enums.WaitStrategy;

public class TestPractice {
	
@DataProvider
public static Object[][] readExcel() throws IOException {
		
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/creds.xls");
		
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

   @DataProvider(name ="kiranData")
   public static String[][] dataProviderPractice() {
	   String[][] str= new String[][]{{"kiran", "1"}, {"Keerthana", "2"}};
	   return str;
   }
	
    @Test(dataProvider = "readExcel" , dataProviderClass = TestPractice.class)
	public static void readExcelOutput(String data1, String data2) throws IOException {
    	System.out.println("The data of data1 is  " +data1 +"  The data of data1 second is  " +data2);
		//System.out.println(readExcel());
	}
    
    @Test(dataProvider = "employeeData" , dataProviderClass = TestPractice.class)
   	public static void readEmployeeOutput(Employee m) throws IOException {
    	
    	System.out.println(m.getId());
    	System.out.println(m.getName());
       //	System.out.println("The data of data1 is  " +data1 +"  The data of data1 second is  " +data2);
    	
    	
   		//System.out.println(readExcel());
   	}

    @DataProvider(name ="employeeData")
    public static Employee[] getData() {
//    	List <Employee> emp = new ArrayList<Employee>();
//    	emp.add(new Employee("kiran", 1));
//    	emp.add(new Employee("keerthana", 2));
//    	return emp;
    	return new Employee[] {
    			new Employee("kiran", 1),
    			new Employee("keerthana", 2)
    			 		
    	};
    	
    }
    
    @DataProvider
    public static Object[] readDataWithMap() throws IOException {
    	
    	Map<String,Object> map;
    	
    	FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/creds.xls");
    	
    	XSSFWorkbook workbook = new XSSFWorkbook(fis);
    	
    	XSSFSheet sheet = workbook.getSheet("Sheet1");
    	
    	int rows = sheet.getLastRowNum();
    	int columns = sheet.getRow(0).getLastCellNum();
    	
    	Object[] obj = new Object[rows];
    	
    	for(int i=1;i<=rows;i++) {
    		map = new HashMap<String, Object>();
    		for(int j=0;j<columns;j++) {
    			String key = sheet.getRow(0).getCell(j).toString();
    			
    			String value = sheet.getRow(i).getCell(j).toString();
    			
    			map.put(key, value);			
    		}
    		obj[i-1] =map;
    	}
    	return obj;	
    }
    
    @Test(dataProvider = "readDataWithMap")
    public static void readDataProviderWithMap(Map<String,Object> map) {
    	
    //	map.get("url");
    	
//    	
//    	for(Object m:map.values()){
//    		
//    	}
    	
    	
    	for(Map.Entry<String,Object>m:map.entrySet()) {
//    		if(m.getKey()=="admin") {
//    			
//    		} to iterate and place values based on key
    		System.out.println("The key is  " +m.getKey()+ "The value is" + m.getValue());
    	}
    	
    		
    		
    }

}
