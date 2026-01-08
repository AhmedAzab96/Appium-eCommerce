package org.ahmed.pageObjects.android;



import java.util.List;

import org.ahmed.utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;


public class ProductCatalogue extends AndroidActions {

	AndroidDriver driver;
	
	public ProductCatalogue(AndroidDriver driver) {
		
		super(driver);
		this.driver = driver;
		
		//Integrating appium-specific behavior and providing lazy-loading proxies for elements
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	// Using private fields and public methods will ensure that test cases are more understandable and testing focused
	
	// Annotations telling PageFactory how to locate the element
	
	@AndroidFindBy(xpath="//android.widget.TextView[@text='ADD TO CART']")
	private List<WebElement> addToCart;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	private WebElement cart;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/productName")
	private WebElement productName;
	
	
	// Adding item to the cart
	public void addItemToCartByName(String itemName) {
		
		scrollToText(itemName);
		
		int productCount = addToCart.size();
		
		for(int i = 0; i < productCount; i++) {
			
			String originalProductName = productName.getText();
			if(originalProductName.equalsIgnoreCase(itemName)) {
				addToCart.get(i).click();
				break;
			}
		}
	}
	
	// Adding item to the cart by its index since all items have the same locator
	public void addItemToCartByindex(String index) {
		
		int itemIndex = Integer.parseInt(index);
		int productCount = 2;
		for(int i = 0; i < productCount; i++) {
				addToCart.get(itemIndex).click();
			}
		}
	
	// Going to the cart page
	public CartPage goToCartPage() throws InterruptedException {
		
		cart.click();
		Thread.sleep(2000);
		return new CartPage(driver);
	}
}
