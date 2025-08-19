package com.qa.opencart.listeners;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Calendar;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import static com.qa.opencart.factory.PlaywrightFactory.takeScreenshot;

public class ExtentReportListener implements ITestListener{
	
	private static final String OUTPUT_FOLDER="./build/";
	private static final String FILE_NAME="TestExecutionReport.html";
	private static ExtentReports extent=init();
	public static ThreadLocal<ExtentTest> test=new ThreadLocal<ExtentTest>();
	private static ExtentReports extentReports;
	
	private static ExtentReports init() {
		Path path=Paths.get(OUTPUT_FOLDER);
		if(!Files.exists(path)) {
			try {
				Files.createDirectories(path);
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
		extentReports=new ExtentReports();
		ExtentSparkReporter reporter=new ExtentSparkReporter(OUTPUT_FOLDER+FILE_NAME);
		reporter.config().setReportName("Open cart automation Test result");
		extentReports.attachReporter(reporter);
		extentReports.setSystemInfo("System", "Windows");
		extentReports.setSystemInfo("Author","Ananthi");
		extentReports.setSystemInfo("Build#", "1.1");
		extentReports.setSystemInfo("Team", "OMS");
		extentReports.setSystemInfo("Customer", "AVA");
		return extentReports;
	}
	
	@Override
	public synchronized void onStart(ITestContext context) {
		System.out.println("Test suite started");
	}
	
	@Override
	public synchronized void onFinish(ITestContext context) {
		System.out.println("Test suite finished");
		extent.flush();
		test.remove();
	}
	
	@Override
	public synchronized void onTestStart(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		String qualifiedName=result.getMethod().getQualifiedName();
		int last=qualifiedName.lastIndexOf(".");
		int mid=qualifiedName.substring(0, last).lastIndexOf(".");
		String className=qualifiedName.substring(mid+1,last);
		
		System.out.println(methodName+"started");
		ExtentTest extentTest=extent.createTest(result.getMethod().getMethodName(),result.getMethod().getDescription());
		
		extentTest.assignCategory(result.getTestContext().getSuite().getName());
		extentTest.assignCategory(className);
		test.set(extentTest);
		test.get().getModel().setStartTime(getTime(result.getStartMillis()));
				
	}
	
	
	public synchronized void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" passed!");
		test.get().pass("Test passed");
		test.get().pass(result.getThrowable(),MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}
	
	public synchronized void onTestFailure(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" failed!");
		test.get().fail(result.getThrowable(),MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}
	
	public synchronized void onTestSkipped(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+" skipped!");
		test.get().fail(result.getThrowable(),MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}

	public synchronized void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("onTestFailedButWithinSuccessPercentage for "+result.getMethod().getMethodName());
	}
	
	private Date getTime(long endMillis) {
		// TODO Auto-generated method stub
		Calendar calendar=Calendar.getInstance();
		calendar.setTimeInMillis(endMillis);
		return calendar.getTime();
	}

}
