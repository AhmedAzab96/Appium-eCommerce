package org.ahmed;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.ahmed.TestUtils.AndroidBaseTest;
import org.ahmed.dataReader.DataReader;
import org.ahmed.pageObjects.android.CartPage;
import org.ahmed.pageObjects.android.ProductCatalogue;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

// Testing end to end scenario
public class eCommerce_tc_3 extends AndroidBaseTest{

	@Test(dataProvider = "getData", dataProviderClass = DataReader.class, groups = {"Smoke"})
	public void orderItemsPositiveFlow(HashMap<String, String> input) throws InterruptedException {
		
		formPage.setNameField(input.get("name"));
		formPage.setGender(input.get("gender"));
		formPage.setCountrySelection(input.get("country"));
		ProductCatalogue productCatalogue = formPage.submitForm();
		productCatalogue.addItemToCartByindex(input.get("itemIndex"));
		CartPage cartPage = productCatalogue.goToCartPage();
		Double displayFormattedSum = cartPage.getProductSum();
		Double totalSum = cartPage.getTotalAmountDisplayed();
		Assert.assertEquals(totalSum, displayFormattedSum);
		cartPage.acceptTermsConditions();
		cartPage.submitOrder();
	}
	
}

