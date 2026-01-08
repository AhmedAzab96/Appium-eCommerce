package org.ahmed.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

// Class contains the common actions for both of android and ios to avoid repeating the code
public class AppiumUtils {


	public AppiumDriverLocalService service;

	
	// Removing the dollar sign and convert the price from string to double to be able add it to other prices
	public Double getFormattedAmount(String amount) {

		Double price = Double.parseDouble(amount.substring(1));
		return price;
	}

	// Turning json file to HashMap to be used in data driven testing
	public static List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {

		// Convert json file content to json string
		String jsonContent = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);

		ObjectMapper mapper = new ObjectMapper();

		// Converting json content to a list of HashMaps
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		
		return data;
	}

	// Starting the appium server
	public AppiumDriverLocalService startAppiumServer(String ipAddress, int port) {
		
		// To start appium server programmatically
		service = new AppiumServiceBuilder()
				.withAppiumJS(new File("C:\\Users\\ahmed\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress(ipAddress).usingPort(port).build();
		service.start();
		return service;
	}

	// Waiting for an element to appear using explicit wait
	public void waitForElementToAppear(WebElement ele, AppiumDriver driver) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.attributeContains(ele, "text", "Cart"));
	}
	
	// Getting screenshots' path for extent reports upon test case failure
	public String getScreenshotPath(String testCaseName, AppiumDriver driver) throws IOException {
		File source = driver.getScreenshotAs(OutputType.FILE);
		String destinationFile = System.getProperty("user.dir")+"\\reports"+testCaseName+".png";
		FileUtils.copyFile(source, new File(destinationFile));
		return destinationFile;
	}
}
