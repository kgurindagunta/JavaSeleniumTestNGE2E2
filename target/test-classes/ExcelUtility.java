import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ExcelUtility {
	
	private Map<Object, Object>CONFIGMAP
	
	static {
		Map<Object,Object>map = new ObjectMapper().readValue(new File(System.getProperty("user.dir")+"/src/main/resources/jsons/creds.xls"), TypeReference<HashMap<Object, Object>>)
	}
}
