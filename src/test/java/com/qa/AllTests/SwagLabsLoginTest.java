package com.qa.AllTests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.registration.base.BaseTest;
import com.qa.registration.constants.AppConstants;

public class SwagLabsLoginTest extends BaseTest{

	@Test
	public void flowOfSauceLab() throws InterruptedException {
	
		SLP.loginPage();
		SLP.getRegPageTitle();
		Assert.assertEquals(SLP.getRegPageTitle(),AppConstants.REGISTER_PAGE_TITLE_1);
		SLP.AddProductToCart();
		SLP.ProductVerify(AppConstants.Productname_1);
		System.out.println("Product Verify");
		SLP.RemoveProduct("Sauce Labs Bike Light");
		SLP.MessagesValidation("Checkout: Complete!");
		
	}
	
}
