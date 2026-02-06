package com.Ecommerce.Register;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.objectRepository.LendingPage;
import com.Ecommerce.objectRepository.RegisterPage;

public class RegisterTest extends BaseTest {

	@DataProvider(name = "RegisterData")
	public Object[][] getRegisterData() {
		return e.readMultipleData(EXCELPATH, REG_SHEET);
	}

	@Test(dataProvider = "RegisterData",groups = {"ST","RT"})
	public void registerFunctionality(String firstName, String lastName, String email, String password) {

		LendingPage lp = new LendingPage(BaseTest.getDriver());
		lp.getRegisterLink().click();
		//Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Registe");
		SoftAssert s = new SoftAssert();
		s.assertEquals(BaseTest.getDriver().getTitle(), "Demo Web Shop. Registe");
		RegisterPage rp = new RegisterPage(BaseTest.getDriver());
		rp.automateRegisterFunctionality(BaseTest.getDriver(), "Male", firstName, lastName, email, password);
		s.assertAll();
	}

}
