package com.qa.opencart.factory;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {

	Playwright playwright;
	Browser browser;
	BrowserContext browserContext;
	Page page;
	Properties prop;
	
	private static ThreadLocal<Browser> tlBrowser=new ThreadLocal<>();
	private static ThreadLocal<BrowserContext> tlBrowserContext=new ThreadLocal<>();
	private static ThreadLocal<Page> tlPage=new ThreadLocal<>();
	private static ThreadLocal<Playwright> tlPlaywright=new ThreadLocal<>();
	
	public static Browser getBrowser() {
		return tlBrowser.get();
	}
	
	public static BrowserContext getBrowserContext() {
		return tlBrowserContext.get();
	}
	
	public static Page getPage() {
		return tlPage.get();
	}
	
	public static Playwright getPlaywright() {
		return tlPlaywright.get();
	}

	public Page	initBrowser(Properties prop) {
		String browserName=prop.getProperty("browser").trim();
		System.out.println("Browser name " + browserName);

		//playwright = Playwright.create();
		tlPlaywright.set(Playwright.create());

		switch (browserName.toLowerCase()) {
		case "chromium":
			//browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.valueOf(prop.getProperty("headless"))))
			tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.valueOf(prop.getProperty("headless")))));
			break;
		case "firefox":
			//browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.valueOf(prop.getProperty("headless"))));
			tlBrowser.set(getPlaywright().firefox().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.valueOf(prop.getProperty("headless")))));
			break;
		case "safari":
			//browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.valueOf(prop.getProperty("headless"))));
			tlBrowser.set(getPlaywright().webkit().launch(new BrowserType.LaunchOptions().setHeadless(Boolean.valueOf(prop.getProperty("headless")))));
			break;
		case "chrome":
			//browser = playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(Boolean.valueOf(prop.getProperty("headless"))));
			tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(Boolean.valueOf(prop.getProperty("headless")))));
			break;
		default:
			System.out.println("Please pass the right browser name ..");
			break;
		}

		
		tlBrowserContext.set(getBrowser().newContext());
		tlPage.set(getBrowserContext().newPage());
		getPage().navigate(prop.getProperty("url"));
		/*
		 * browserContext=browser.newContext();
		 * page=browserContext.newPage(); page.navigate(prop.getProperty("url")); return
		 * page;
		 */
		return getPage();
	}
	
	public Properties init_prop() {
		try {
			FileInputStream ip=new FileInputStream("./src/test/resource/config/config.properties");
			prop=new Properties();
			prop.load(ip);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prop;
	}

	public static String takeScreenshot() {
		String path=System.getProperty("user.dir")+"/screenshot/"+System.currentTimeMillis()+"png";
		getPage().screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		return path;
	}
}
