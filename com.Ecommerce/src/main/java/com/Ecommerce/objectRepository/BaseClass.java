package com.Ecommerce.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.Ecommerce.genericUtility.BaseTest;

public class BaseClass {
	
	protected WebDriver driver;
	
	public BaseClass(WebDriver driver) {
		this.driver = BaseTest.getDriver();
		PageFactory.initElements(driver,this);
	}

}
