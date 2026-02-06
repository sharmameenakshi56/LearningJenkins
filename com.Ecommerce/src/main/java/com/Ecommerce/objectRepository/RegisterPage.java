package com.Ecommerce.objectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BaseClass {

	public RegisterPage(WebDriver driver) {
		super(driver);
	}

	public WebElement getGender(WebDriver driver, String gender) {
		return driver.findElement(By.xpath("//label[text()='" + gender + "']"));
	}

	@FindBy(id = "FirstName")
	private WebElement firstNameTextField;

	@FindBy(id = "LastName")
	private WebElement lastNameTextField;

	@FindBy(id = "Email")
	private WebElement emailTextField;

	@FindBy(id = "Password")
	private WebElement passwordTextField;

	@FindBy(id = "ConfirmPassword")
	private WebElement confirmTextField;

	@FindBy(id = "register-button")
	private WebElement registerButton;

	@FindBy(linkText = "Log out")
	private WebElement logoutButton;

	public void automateRegisterFunctionality(WebDriver driver, String text, String firstName, String lastName,
			String email, String password) {
		getGender(driver, text).click();
		firstNameTextField.sendKeys(firstName);
		lastNameTextField.sendKeys(lastName);
		emailTextField.sendKeys(email);
		passwordTextField.sendKeys(password);
		confirmTextField.sendKeys(password);
		registerButton.click();
		logoutButton.click();

	}

}
