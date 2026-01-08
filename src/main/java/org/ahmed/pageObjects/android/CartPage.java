package org.ahmed.pageObjects.android;

import java.time.Duration;
import java.util.List;

import org.ahmed.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage extends AndroidActions{
	
	AndroidDriver driver;
	
	public CartPage(AndroidDriver driver) {
		
		super(driver);
		this.driver = driver;
		
		//Integrating appium-specific behavior and providing lazy-loading proxies for elements
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	// Using private fields and public methods will ensure that test cases are more understandable and testing focused
	
	// Annotations telling PageFactory how to locate the element
	@AndroidFindBy(id="com.androidsample.generalstore:id/productName")
	private WebElement cartProductName;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productPrice")
	private List<WebElement> productList;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/toolbar_title")
	private WebElement cartText;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement totalAmount;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/termsButton")
	private WebElement terms;
	
	@AndroidFindBy(id="android:id/button1")
	private WebElement acceptButton;
	
	@AndroidFindBy(className="android.widget.CheckBox")
	private WebElement checkBox;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnProceed")
	private WebElement proceed;
	
	// Waiting for a text to appear in the app
	public void waitForCartTextToAppear() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains(cartText, "text", "Cart"));
	}
	
	// Getting the name of the product
	public String getProductName(){
		
		waitForCartTextToAppear();
		return cartProductName.getText();
	}

	// Getting the list of the products
	public List<WebElement> getProductList(){
		
		return productList;
	}
	
	// Getting the sum of ordered products' prices
	public double getProductSum() {
		
		waitForCartTextToAppear();
		int count = productList.size();
		double totalSum = 0;
		for(int i = 0; i < count; i++) {
			
			String amountString = productList.get(i).getText();
			Double price = getFormattedAmount(amountString);
			totalSum += price;
		}
		return totalSum;
	}
	
	// Removing the dollar sign of the price and converting it to double to be able to add it
	public Double getFormattedAmount(String amount) {
		
		Double price = Double.parseDouble(amount.substring(1));
		return price;
	}
	
	// Getting the total amount of the prices
	public double getTotalAmountDisplayed() {
		
		return getFormattedAmount(totalAmount.getText());
	}
	
	// Accepting app's terms and conditions
	public void acceptTermsConditions() {
		
		longPressAction(terms);
		acceptButton.click();
	}
	
	// Submitting the order
	public void submitOrder() throws InterruptedException {
		checkBox.click();
		proceed.click();
		Thread.sleep(2000);
	}
	
	
}
