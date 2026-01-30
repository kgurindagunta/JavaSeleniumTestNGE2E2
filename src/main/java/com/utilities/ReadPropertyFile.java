package com.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

import com.Exceptions.InvalidPropertyFilepath;

public final class ReadPropertyFile {
	
	private ReadPropertyFile() {
		
	}
	
private static Map<String,String>CONFIGMAP = new HashMap<>();
	
	static {
		Properties prop = new Properties();
		FileInputStream fis = null;
		try {
			fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/config.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			prop.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for(Map.Entry<Object, Object>map: prop.entrySet()) {
			CONFIGMAP.put(String.valueOf(map.getKey()), String.valueOf(map.getValue()));
			
		}
	}

	public static String getProperty(String key) {
		if(Objects.isNull(String.valueOf(CONFIGMAP.get(key)))) {
			throw new InvalidPropertyFilepath("The property valu is not found");
		}
		return String.valueOf(CONFIGMAP.get(key));
		
		
	}
	
//	public static String getProperty(String key) throws IOException {
//	Properties prop = new Properties();
//	FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/config.properties");
//	prop.load(fis);
//	return prop.getProperty(key);
//	}

}
