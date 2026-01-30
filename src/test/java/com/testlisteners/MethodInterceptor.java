package com.testlisteners;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.IMethodInstance;
import org.testng.IMethodInterceptor;
import org.testng.ITestContext;

public class MethodInterceptor implements IMethodInterceptor {

	@Override
	public List<IMethodInstance> intercept(List<IMethodInstance> methods, ITestContext context) {
		
		List<IMethodInstance> result = new ArrayList<IMethodInstance>();
		
		Map<String,String>map1 = new HashMap<>();
		map1.put("name", "test1");
		map1.put("count", "2");
		
		Map<String,String>map2 = new HashMap<>();
		map2.put("name", "test2");
		map2.put("count", "2");
		
		List<Map<String, String>>list = new ArrayList<Map<String,String>>();
		list.add(map1);
		list.add(map2);
		
		for(int i=0;i<methods.size();i++) {
			for(int j=0;j<list.size();j++) {
			if(methods.get(i).getMethod().getMethodName()==list.get(j).get("name")) {
				methods.get(i).getMethod().setInvocationCount(Integer.parseInt(list.get(j).get("count")));
				result.add(methods.get(i));
			}
			
			
		}
		
		
		//result.add(methods.get(0));
		
	}
		return result;

	}
}
