package org.ahmed.pageObjects.android;

import java.util.List;

import org.ahmed.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions{

	
	AndroidDriver driver;
	
	public FormPage(AndroidDriver driver) {
	
		super(driver);
		this.driver = driver;
		
		//Integrating appium-specific behavior and providing lazy-loading proxies for elements
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	
	// Using private fields and public methods will ensure that test cases are more understandable and testing focused
	
	// Annotations telling PageFactory how to locate the element
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Female']")
	private WebElement femaleOption;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Male']")
	private WebElement maleOption;
	
	@AndroidFindBy(id="android:id/text1")
	private WebElement countrySelection;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement shopButton;
	
	@AndroidFindBy(xpath="//(android.widget.Toast)[1]")
	private WebElement toastMessage;
	
	@AndroidFindBy(xpath="//(android.widget.Toast)[1]")
	private List<WebElement> toastMessageList ;
	
	
	// Setting username
	public void setNameField(String name) {
		
		nameField.sendKeys(name);
		driver.hideKeyboard();
	}
	
	// Setting the user's gender
	public void setGender(String gender) {
		
		if(gender.contains("female"))
			femaleOption.click();
		else
			maleOption.click();
	}
	
	// Setting the user's country
	public void setCountrySelection(String countryName) {
		
		countrySelection.click();
		scrollToText(countryName);
		
		//This is an exceptional case where we can't use annotations with this webelement because we want it to be dynamic
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+countryName+"']")).click();
	}
	
	// Submitting the form
	public ProductCatalogue submitForm() {
		
		shopButton.click();
		return new ProductCatalogue(driver);
	}
	
	// Getting toast message
	public String captureToastMessage() {
		
		return toastMessage.getAttribute("name");
	}
	
	// Checking if we have toast message or not
	public boolean checkToastMessage() {
		
		// If there are no toast messages the size of the returned list should equal to zero
		if (toastMessageList.size() < 1)
			return true;
		else
			return false;
	}
	
}
