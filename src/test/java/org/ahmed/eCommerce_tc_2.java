package org.ahmed;

import java.time.Duration;
import java.util.HashMap;

import org.ahmed.TestUtils.AndroidBaseTest;
import org.ahmed.dataReader.DataReader;
import org.ahmed.pageObjects.android.CartPage;
import org.ahmed.pageObjects.android.ProductCatalogue;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

// Adding item to the cart
public class eCommerce_tc_2 extends AndroidBaseTest{

	@Test(dataProvider = "getData", dataProviderClass = DataReader.class, groups = {"Smoke"})
	public void goToCartPositiveFlow(HashMap<String, String> input) throws InterruptedException {
		
		formPage.setNameField(input.get("name"));
		formPage.setGender(input.get("gender"));
		formPage.setCountrySelection(input.get("country"));
		ProductCatalogue productCatalogue = formPage.submitForm();
		productCatalogue.addItemToCartByName(input.get("itemName"));
		CartPage cartPage = productCatalogue.goToCartPage();
		String lastPageProduct = cartPage.getProductName();
		Assert.assertEquals(lastPageProduct, input.get("itemName"));
	}
	
}

