package com.listeners;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.IMethodInstance;
import org.testng.IMethodInterceptor;
import org.testng.ITestContext;

import com.annotations.FrameworkAnnotation;
import com.constants.FrameworkConstants;
import com.utilities.ExcelUtil;

public class MethodInterceptor implements IMethodInterceptor {

	@Override
	public List<IMethodInstance> intercept(List<IMethodInstance> methods, ITestContext context) {
	
		List<IMethodInstance> result = new ArrayList<IMethodInstance>();
		List<Map<String,String>>obj = null;
			obj = ExcelUtil.excelData("Sheet1",FrameworkConstants.getExcelMethodFilePath()); 
		
		methods.get(0).getMethod().getConstructorOrMethod().getMethod().getAnnotation(FrameworkAnnotation.class).category();
		
//		List<Map<String,String>>li = new ArrayList<Map<String,String>>();
//		for(Object m: obj) {
//			li.add((Map<String, String>) m);
//			
//			
//		}
		
		for(int i=0;i<methods.size();i++) {
			
			for(int j=0;j<obj.size();j++) {
				if(methods.get(i).getMethod().getMethodName().
						equalsIgnoreCase(obj.get(j).get("testname")) && obj.get(j).get("execute").equalsIgnoreCase("yes")){
					methods.get(i).getMethod().setInvocationCount(Integer.parseInt(obj.get(j).get("count").split("\\.")[0]));
					//methods.get(i).getMethod().setInvocationCount(1);
					methods.get(i).getMethod().setPriority(Integer.parseInt(obj.get(j).get("priority").split("\\.")[0]));
					
					result.add(methods.get(i));		
				}
			}
		}
		
		return result;
	}
	
	

}
