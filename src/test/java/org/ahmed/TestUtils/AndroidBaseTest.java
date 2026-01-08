package org.ahmed.TestUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.ahmed.pageObjects.android.FormPage;
import org.ahmed.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class AndroidBaseTest extends AppiumUtils{
	
	// Declaring variables to be used later in this class
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public FormPage formPage;
	
	// Appium configuration to start appium server programmatically
	@BeforeClass(alwaysRun = true)
	public void ConfigureAppium() throws URISyntaxException, IOException
	{
		
		// Creating object to pass the values in the properties file to the method to configure appium
		Properties prop = new Properties();
		
		// Loading properties file
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\org\\ahmed\\resources\\data.properties");
		prop.load(fis);
		
		// Dynamically configuring and launching appium server
		String ipAddress = System.getProperty("ipAddress") != null ? System.getProperty("ipAddress") : prop.getProperty("ipAddress");
		String port = prop.getProperty("port");
		service = startAppiumServer(ipAddress, Integer.parseInt(port));
		UiAutomator2Options options = new UiAutomator2Options();
		options.setAutomationName("UiAutomator2");
		options.setCapability("uiautomator2ServerInstallTimeout", 100000);
		options.setDeviceName(prop.getProperty("AndroidDeviceName"));
		
		// The tested app's path
        options.setApp(System.getProperty("user.dir")+"\\src\\test\\java\\org\\ahmed\\resources\\GS.apk");
        driver = new AndroidDriver(service.getUrl(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// Creating object of the first page that we encounter in the app, making the class testing focused 
		formPage = new FormPage(driver);
	}
	
	// Appium server tear down
	@AfterClass(alwaysRun = true)
	public void tearDown()
	{
		driver.quit();
		service.stop();
	}
	
}
