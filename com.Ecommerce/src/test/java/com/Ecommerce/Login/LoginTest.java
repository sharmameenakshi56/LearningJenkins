package com.Ecommerce.Login;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.genericUtility.WebDriverUtility;
import com.Ecommerce.objectRepository.LendingPage;
import com.Ecommerce.objectRepository.LoginPage;

public class LoginTest extends BaseTest {

	@DataProvider(name = "LoginData")
	public Object[][] getLoginData() {
		return e.readMultipleData(EXCELPATH, "Sheet1");
	}

	@Test(dataProvider = "LoginData")
	public void loginFunctionality(String email, String password) {
		log.info("landing page displayed");
		LendingPage lp = new LendingPage(BaseTest.getDriver());
		lp.loginButtonClick();
		log.info("login page displayed");
		LoginPage logp = new LoginPage(BaseTest.getDriver());
		logp.loginPageFunctionality(BaseTest.getDriver(), email, password);
		log.info("login sucessfully");

		// WebDriverUtility.assertEqual(driver.getCurrentUrl(),"https://demowebshop.tricentis.com/");

	}

	@Test(dataProvider = "LoginData",groups = {"ST"})
	public void loginFunctionalityWithNegativeTestData(String email, String password, String errormsg) {
		LendingPage lp = new LendingPage(BaseTest.getDriver());
		lp.loginButtonClick();
		LoginPage logp = new LoginPage(BaseTest.getDriver());

		logp.loginPageFunctionality(BaseTest.getDriver(), email, password);
		SoftAssert s = new SoftAssert();
		s.assertEquals(errormsg, EXPECTED_LOGIN_ERRORMSG);
		s.assertAll();
	}

}
