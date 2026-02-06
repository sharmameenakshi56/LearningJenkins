package com.Ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCartPage extends BaseClass{

	public ShoppingCartPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(partialLinkText = "Books")
	private WebElement booksLink;
	
	@FindBy(xpath = "//a[text()='Computing and Internet']/../following-sibling::div//input" )
	private WebElement addBookProd;
	
	@FindBy(partialLinkText = "Jewelry")
	private WebElement jewelryLink;
	
	@FindBy(xpath = "//a[text()='Black & White Diamond Heart']/../following-sibling::div//input") 
	private WebElement addJewelryProd;
	
	@FindBy( xpath = "//span[text()='Shopping cart']")
	private WebElement shoppingCartButton;
	
	public void addToCartProductFunctionality() {
		booksLink.click();
		addBookProd.click();
		jewelryLink.click();
		addJewelryProd.click();
		shoppingCartButton.click();
	}
	

}
