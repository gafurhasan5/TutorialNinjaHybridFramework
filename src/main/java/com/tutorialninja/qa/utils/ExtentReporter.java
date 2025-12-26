package com.tutorialninja.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {
	public static ExtentReports generateExtentReport() throws IOException {
	ExtentReports extentreport=new ExtentReports();
	File extentReportFile=new File("C:\\TestNGHybridFramework\\TutorialNinjaPro\\test-output\\ExtentReports\\extentReport.html");
	ExtentSparkReporter sparkReporter=new ExtentSparkReporter(extentReportFile);
	sparkReporter.config().setTheme(Theme.DARK);
	sparkReporter.config().setReportName("TutorialNinja Test Automation Results Reports");
	sparkReporter.config().setDocumentTitle("TN automation Report");
	sparkReporter.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");
	extentreport.attachReporter(sparkReporter);
	Properties configProp=new Properties();
	File configPropFile=new File("C:\\TestNGHybridFramework\\TutorialNinjaPro\\src\\main\\java\\com.tutorialninja.qa.config\\config.properties");
	FileInputStream fisConfigProp=new FileInputStream(configPropFile);
	configProp.load(fisConfigProp);
	extentreport.setSystemInfo("Application URL",configProp.getProperty("url"));
	extentreport.setSystemInfo("Browser Name",configProp.getProperty("browserName"));
	extentreport.setSystemInfo("Email",configProp.getProperty("ValidEmail"));
	extentreport.setSystemInfo("Password",configProp.getProperty("ValidPassword"));
	extentreport.setSystemInfo("Operating System",configProp.getProperty("os.name"));
	extentreport.setSystemInfo("User Name",configProp.getProperty("user.name"));
	extentreport.setSystemInfo("Java Version",configProp.getProperty("java.version"));
	return extentreport;
	}
	
}
