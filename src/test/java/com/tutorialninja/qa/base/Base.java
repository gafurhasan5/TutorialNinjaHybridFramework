package com.tutorialninja.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.tutorialninja.qa.utils.Utilities;

public class Base {
	WebDriver driver;
	public Properties prop;
	//public void loadPropertiesFile() 
	public Base()
	{
	     prop=new Properties();
		 //File propFile=new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\tutorialninja\\qa\\config\\config.properties");
	    File propFile=new File("C:\\TestNGHybridFramework\\TutorialNinjaPro\\src\\main\\java\\com.tutorialninja.qa.config\\config.properties");
		 System.out.println("filepath is :"+propFile);
		try {
			FileInputStream fis = new FileInputStream(propFile);
			 prop.load(fis);
		} catch (Throwable e) {
			e.printStackTrace();
		} 
	   
	 }
	public WebDriver initializeBrowserAndOpenApplicationUrl(String browserName)
	{
		 if(browserName.equalsIgnoreCase("chrome"))
		   {
			   driver =new ChromeDriver();
		   }
		   else if(browserName.equalsIgnoreCase("firefox"))
		   {
			   driver =new FirefoxDriver();
		   }
		   else if(browserName.equalsIgnoreCase("edge"))
		   {
			   driver =new EdgeDriver();
		   }
		   else
		   {
			   driver =new SafariDriver();
		   }
		   driver.manage().window().maximize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_TIME));
		   driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_WAIT_LOAD_TIME));
		   //driver.get("https://tutorialsninja.com/demo/");
		   driver.get(prop.getProperty("url"));
		   return driver;
	}

}
