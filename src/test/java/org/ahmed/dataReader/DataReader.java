package org.ahmed.dataReader;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.ahmed.TestUtils.AndroidBaseTest;
import org.testng.annotations.DataProvider;



public class DataReader extends AndroidBaseTest{

	// Reading data from json file and passing it to test methods
	@DataProvider
	public static Object[][] getData() throws IOException {
		
		List<HashMap<String, String>> data = getJsonData(System.getProperty("user.dir")+"//src//test//java//org//ahmed//testData//eCommerce.json");
		return new Object[][] {{data.get(0)}};
	}

}
