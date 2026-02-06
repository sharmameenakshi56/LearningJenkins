package com.Ecommerce.genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class WebDriverUtility {

	public void implicitWait(WebDriver driver, int timeset) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeset));
	}

	public void maximiseWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}

	public void lauchApplication(WebDriver driver, String url) {
		driver.get(url);
	}

	public static void explicitWait(WebDriver driver, int seconds,WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public SoftAssert assertEqual() {
		SoftAssert s = new SoftAssert();
		return s;
	}
}
