package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {

	private Page page;
	private String searchBox="input[name='search']";
	private String searchIcon="div#search button";
	private String searchResult="div#content h1";
	private String loginLink="a:text('Login')";
	private String accountLnk="a[title='My Account']";
	
	public HomePage(Page page) {
		this.page=page;
	}
	
	public String getHomePageTitle() {
		String title= page.title();
		System.out.println("title :"+title);
		return title;
	}
	
	public String getHomePageURL() {
		String url= page.url();
		System.out.println("url :"+url);
		return url;
	}
	
	public String doSearch(String productName) {
		page.fill(searchBox, productName);
		page.click(searchIcon);
		String search= page.textContent(searchResult);
		return search;
	}
	
	public LoginPage navigateToLogin() {
		page.click(accountLnk);
		page.click(loginLink);
		return new LoginPage(page);
	}
}
