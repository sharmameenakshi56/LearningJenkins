package com.Ecommerce.AddToCart;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Ecommerce.Login.LoginTest;
import com.Ecommerce.genericUtility.BaseTest;
import com.Ecommerce.genericUtility.CustomListener;
import com.Ecommerce.genericUtility.WebDriverUtility;
import com.Ecommerce.objectRepository.ShoppingCartPage;

@Listeners(CustomListener.class)
public class AddToCartFunctionalityTest extends BaseTest {

	@Test(groups = "FT")
	public void addToCart() {

		log.info(" Landing page displayed successfully ");
		LoginTest lt = new LoginTest();
		lt.loginFunctionality(f.readProperty(PROP_PATH, "email"), f.readProperty(PROP_PATH, "password"));

		// Assert.assertEquals(BaseTest.getDriver().getTitle(), "www.facebook.com");

		log.info("Loged in succesfully");
		ShoppingCartPage sc = new ShoppingCartPage(BaseTest.getDriver());
		sc.addToCartProductFunctionality();

		log.info("Product add to cart successfully");
//		w.assertEqual().assertEquals(, false);
//		w.assertEqual().assertAll();

	}

}
