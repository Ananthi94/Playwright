package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class LoginPageTest extends BaseTest{
	
	@Test(priority = 1)
	public void navigateToLoginPage() {
		loginPage=homePage.navigateToLogin();
		String actualTitle=loginPage.getLoginPageTitle();
		Assert.assertEquals(actualTitle, AppConstants.LOGIN_PAGE_TITLE);
	}
	
	@Test(priority = 2)
	public void isForgetPwdLnk() {
		Assert.assertTrue(loginPage.isForgettenPasswordLinkExist());
	}
	
	@Test(priority = 3)
	public void doLogin() {
		Assert.assertFalse(loginPage.doLogin(prop.getProperty("username"),prop.getProperty("password")));
	}
}
