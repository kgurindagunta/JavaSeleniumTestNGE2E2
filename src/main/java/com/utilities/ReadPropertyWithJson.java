package com.utilities;

import java.io.File;
import java.util.HashMap;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ReadPropertyWithJson {
	
	private static HashMap<String,Object> CONFIGMAP;
	
	
	static {

	try {
		 CONFIGMAP = new ObjectMapper().
				readValue(new File(System.getProperty("user.dir") +"/src/main/resources/jsons/config.json"), new TypeReference<HashMap<String, Object>>() {
		});
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	
	public static String readJsonData(String value) {
		
		return String.valueOf(CONFIGMAP.get(value));
	}
}
