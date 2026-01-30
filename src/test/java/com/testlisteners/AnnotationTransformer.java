package com.testlisteners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class AnnotationTransformer implements IAnnotationTransformer {
	
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		    
//		if(testMethod.getName().equalsIgnoreCase("test1")) {
//			annotation.setEnabled(false);
//		}
		
		Map<String,Object>map1 = new HashMap<>();
		map1.put("name", "test1");
		map1.put("count", "1");
		map1.put("Enabled", false);
		
		Map<String,Object>map2 = new HashMap<>();
		map2.put("name", "test2");
		map2.put("count", "2");
		map2.put("Enabled", true);
		
		List<Map<String,Object>> list = new ArrayList<Map<String,Object>>();
		
		list.add(map1);
		list.add(map2);
		
		for(int i=0;i<list.size();i++) {
			if(testMethod.getName().equals(list.get(i).get("name"))) {
				if(list.get(i).get("Enabled").equals(false)) {
					annotation.setEnabled(false);
				}
				else {
					//annotation.setInvocationCount(Integer.parseInt((String) list.get(i).get("count")));
					annotation.setRetryAnalyzer(RetryAnalyzer.class);
				}
				
			}
		}
		  }

}
