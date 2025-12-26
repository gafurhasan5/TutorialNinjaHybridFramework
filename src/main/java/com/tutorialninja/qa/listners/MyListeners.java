package com.tutorialninja.qa.listners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tutorialninja.qa.utils.ExtentReporter;

public class MyListeners implements ITestListener {
	ExtentReports extentReport;
	ExtentTest extentTest;
	@Override
	public void onStart(ITestContext context) {
		System.out.println("Exection Of project Tests started");
		try {
		   extentReport = ExtentReporter.generateExtentReport();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void onTestStart(ITestResult result) {
		String testName=result.getName();
		extentTest = extentReport.createTest(testName);
		 extentTest.log(Status.INFO,testName+"got successfully Executed");
		//System.out.println(testName+" started Executing");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName=result.getName();
		extentTest = extentReport.createTest(testName);
		 extentTest.log(Status.PASS,testName+"got successfully Executed");
		  //System.out.println(testName+" got successfully Executed");
		}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName=result.getName();
		//System.out.println("ScreenShots Taken");
		WebDriver driver = null;
		try {
			driver = (WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		} catch (IllegalArgumentException e) {
            e.printStackTrace();
		} catch (IllegalAccessException e) {
            e.printStackTrace();
		} catch (NoSuchFieldException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		File srcScreenShot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destinationScreenshotPath="C:\\TestNGHybridFramework\\TutorialNinjaPro\\ScreenShot\\"+testName+".png";
		try {
			FileHandler.copy(srcScreenShot,new File(destinationScreenshotPath));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		extentTest.addScreenCaptureFromPath(destinationScreenshotPath);
		extentTest.log(Status.INFO,result.getThrowable());
		extentTest.log(Status.FAIL,testName+" got failed");
		//System.out.println(result.getThrowable());
		//System.out.println(testName+" got failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testName=result.getName();
		extentTest.log(Status.INFO,result.getThrowable());
		extentTest.log(Status.SKIP,testName+" got skipped Tests");
		//System.out.println(testName+" got skipped Tests");
		//System.out.println(result.getThrowable());
		
	}

	
	@Override
	public void onFinish(ITestContext context) {
		extentReport.flush();
		//Automatic Extent Report file open in browser
		String pathOfExtentReport="C:\\TestNGHybridFramework\\TutorialNinjaPro\\test-output\\ExtentReports\\extentReport.html";
	    File extentReport=new File( pathOfExtentReport); 
	    try {
			Desktop.getDesktop().browse(extentReport.toURI());
		} catch (IOException e) {
	       e.printStackTrace();
		}
	}
	

}
