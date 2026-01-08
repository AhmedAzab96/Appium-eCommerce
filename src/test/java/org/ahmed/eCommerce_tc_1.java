package org.ahmed;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.ahmed.TestUtils.AndroidBaseTest;
import org.ahmed.dataReader.DataReader;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

// Filling the form at the app's first page
public class eCommerce_tc_1 extends AndroidBaseTest{
	
	@Test(dataProvider = "getData", dataProviderClass = DataReader.class, groups = {"Smoke"})
	public void fillFormErrorValidation(HashMap<String, String> input) throws InterruptedException {
		
		formPage.setGender(input.get("gender"));
		formPage.setCountrySelection(input.get("country"));
		formPage.submitForm();
		String toastMessage = formPage.captureToastMessage();
		Assert.assertEquals(toastMessage, "Please enter your name");
	}
	
	

	@Test(dataProvider = "getData", dataProviderClass = DataReader.class, groups = {"Smoke"})
	public void fillFormPositiveFlow(HashMap<String, String> input) throws InterruptedException {
		
		formPage.setNameField(input.get("name"));
		formPage.setGender(input.get("gender"));
		formPage.setCountrySelection(input.get("country"));
		formPage.submitForm();
		
		// Verifying that there are no toast messages
		Assert.assertTrue(formPage.checkToastMessage());
		
	}
	
	
	
}

