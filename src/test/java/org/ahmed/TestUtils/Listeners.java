package org.ahmed.TestUtils;

import java.io.IOException;

import org.ahmed.utils.AppiumUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.appium.java_client.AppiumDriver;

public class Listeners extends AppiumUtils implements ITestListener {
	
	//test is responsible of giving information about test in the report
	ExtentTest test;
	
	//extent is responsible of adding tests to the reports
	ExtentReports extent = ExtentReporterNG.getReporterObject();
	AppiumDriver driver;
	
	
	@Override
	public void onTestStart(ITestResult result) {
		
		// Writing the name of each executed method dynamically
		test = extent.createTest(result.getMethod().getMethodName());	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		test.log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
	
		// Reporting the generated error
		test.fail(result.getThrowable());
		try {
			// Getting the driver of the test that failed
			driver = (AppiumDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e1) {
			
			e1.printStackTrace();
		}
		
		//To add screenshot to the test report upon test case failure
		try {
			//This method accepts two arguments the screenshot's path and the title (name) of the image
			test.addScreenCaptureFromPath(getScreenshotPath(result.getMethod().getMethodName(), driver), result.getMethod().getMethodName());
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

	// Taking screenshot for the logs after time limit
	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		onTestFailure(result);
	}

	// Saving the report
	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
