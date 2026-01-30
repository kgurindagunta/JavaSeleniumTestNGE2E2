package com.dataproviders;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class DataProviderWithJson {
	
	@DataProvider
	public Object[] getData() throws  DatabindException, IOException {
		
		
		HashMap<String,Object> map3 = new ObjectMapper().
				readValue(new File(System.getProperty("user.dir") +"/src/main/resources/jsons/config.json"), new TypeReference<HashMap<String, Object>>() {
		});
		

		HashMap<String,Object> map2 = new ObjectMapper().
				readValue(new File(System.getProperty("user.dir")+"/src/main/resources/jsons/config.json"), new TypeReference<HashMap<String, Object>>() {
		});
		
		return new Object[] {map3,map2};

	}
	
	@Test(dataProvider = "getData")
	public void testDPWithJson(Map<String,Object> map) {
		
		for(Map.Entry<String, Object> m: map.entrySet()) {
			System.out.println(m.getKey()+" : " +m.getValue());
		}
		
	}

}
