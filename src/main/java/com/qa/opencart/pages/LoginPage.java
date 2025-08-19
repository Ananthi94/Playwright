package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

	private Page page;
	private String emailInput="input#input-email";
	private String passwordinput="input#input-password";
	private String loginBtn="//input[@value='Login']";
	private String forgettenPassordLnk="//div[@class='form-group']//a[normalize-space()='Forgotten Password']";
	
	public LoginPage(Page page) {
		this.page=page;
	}
	
	public String getLoginPageTitle() {
		String title=page.title();
		System.out.println(title);
		return title;
	}
	
	public boolean isForgettenPasswordLinkExist() {
		return page.isVisible(forgettenPassordLnk);
	}
	
	public boolean doLogin(String appUser,String appPassword) {
		System.out.println("Credential "+appUser+" "+appPassword);
		page.fill(emailInput, appUser);
		page.fill(passwordinput, appPassword);
		page.click(loginBtn);
		return false;
	}
}
