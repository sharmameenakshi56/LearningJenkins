package com.Ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Ecommerce.genericUtility.WebDriverUtility;

public class LoginPage extends BaseClass {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(id = "Email")
	private WebElement emailTextField;

	@FindBy(id = "Password")
	private WebElement passwordTextField;

	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement loginButton;

	@FindBy(xpath = "//span[contains(text(),'Login was unsuccessful')]")
	private WebElement errorMsgText;

	public void loginPageFunctionality(WebDriver driver, String email, String password) {

		emailTextField.sendKeys(email);
		passwordTextField.sendKeys(password);
		WebDriverUtility w = new WebDriverUtility();
		w.explicitWait(driver, 20, loginButton);
		loginButton.click();

	}

}
