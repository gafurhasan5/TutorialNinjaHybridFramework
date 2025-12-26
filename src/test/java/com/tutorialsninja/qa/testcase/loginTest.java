package com.tutorialsninja.qa.testcase;


import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialninja.qa.base.Base;
import com.tutorialninja.qa.pages.HomePage;
import com.tutorialninja.qa.pages.LoginPage;

public class loginTest extends Base {
	public loginTest()  //base class constructor called in login class
	{
		super();
	}
	
	public WebDriver driver; //webdriver
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	@BeforeMethod
	public void Setup() 
	{
		   //loadPropertiesFile();
		   driver=initializeBrowserAndOpenApplicationUrl(prop.getProperty("browserName"));
		   HomePage homepage=new HomePage(driver);
		   homepage.clickOnMyAccount();
		   homepage.clickOnLoginOption();
		   //driver.findElement(By.xpath("//span[@class='caret']")).click();
		   //driver.findElement(By.xpath("//a[normalize-space()='Login']")).click();
	}
	/*@Test(priority=1)
	public void verifyLoginWithValidCredentials()
   {   
	   driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(prop.getProperty("ValidEmail"));
	   driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("ValidPassword"));
	
	   driver.findElement(By.xpath(" //input[@value='Login']")).click();
	   System.out.println(driver.getTitle());
	   Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());


   }*/
	
	// above test same here we are using data driven test
	@Test(priority=1,dataProvider="validCredentialsData")
	public void verifyLoginWithValidCredentials(String email,String password)
   {   
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterEmailAddress(email);
		loginpage.enterPassword(password);
		loginpage.clickLoginButton();
	   //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
	   //driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
	   //driver.findElement(By.xpath(" //input[@value='Login']")).click();
		//AccountPage accountpage=new AccountPage();
		//Assert.assertTrue(accountpage.getDisplayforEditAccountInformation());
	   Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());


   }
	@DataProvider(name="validCredentialsData")
	public Object[][] supplyTestData()
	{
		Object[][] data= {{"Rehankhan56390@gmail.com","123456789"},
				{"Rehankhan56390@gmail.com","123456789"},
				{"Rehankhan56390@gmail.com","123456789"}};
	      return data;
	}
	
	@Test(priority=2)
	public void verifyLoginWithInValidCredentials()
	   {   
		     LoginPage loginpage=new LoginPage(driver);
		     loginpage.enterEmailAddress("Rehankhan56390"+ generateTimeStamp()+"@gmail.com");
		     loginpage.enterPassword("123456789");
		     loginpage.clickLoginButton();
		      //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("Rehankhan56390"+ generateTimeStamp()+"@gmail.com");
		      //driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("123456789");
		      //driver.findElement(By.xpath(" //input[@value='Login']")).click();
		     String actaulWarningMessage=loginpage.retrievEmailPasswordNotMatchingWarningText();
		  // String actaulWarningMessage = driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		   //System.out.println(actaulWarningMessage);
           String ExpectedWarningMessage="Warning: No match for E-Mail Address and/or Password.";
           Assert.assertTrue(actaulWarningMessage.contains(ExpectedWarningMessage), "Expected warning message not displayed");
 }
	
	@Test(priority=3)
	public void verifyLoginWithInValidCredentialsvalidEmailWrongPassword()
	   {    
		    LoginPage loginpage=new LoginPage(driver);
	        loginpage.enterEmailAddress("Rehankhan56390@gmail.com");
	        loginpage.enterPassword("123456789123");
	        loginpage.clickLoginButton();
		    
		   //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("Rehankhan56390@gmail.com");
		   //driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("123456789123");
	       //driver.findElement(By.xpath(" //input[@value='Login']")).click();
	        String actaulWarningMessage=loginpage.retrievEmailPasswordNotMatchingWarningText();
		   //String actaulWarningMessage = driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		      String ExpectedWarningMessage="Warning: No match for E-Mail Address and/or Password.";
             Assert.assertTrue(actaulWarningMessage.contains(ExpectedWarningMessage), "Expected warning message not displayed due to password wrong");

	   }
	
	public String generateTimeStamp()
	{
		Date date=new Date();
		return date.toString().replace(" ","_").replace(":","_");
	}
	
}
