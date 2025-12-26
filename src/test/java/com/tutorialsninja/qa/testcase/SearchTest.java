package com.tutorialsninja.qa.testcase;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialninja.qa.base.Base;
import com.tutorialninja.qa.pages.HomePage;
import com.tutorialninja.qa.pages.SearchPage;

public class SearchTest extends Base {
	public WebDriver driver;
	public SearchTest()
	{
		super();
	}
	@AfterMethod
	public void teardown()
	{
		driver.quit();
	}
	@BeforeMethod
	public void Setup()
	{
		 driver=initializeBrowserAndOpenApplicationUrl("chrome");
		  
	}
	@Test(priority=1)
	public void VerifySearchWithValidProduct()
	{
		HomePage homepage=new HomePage(driver);
		homepage.enterProductInseachBoxField("HP");
		//driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("HP");
		homepage.clickOnSearchButton();
		
		//driver.findElement(By.xpath("//i[@class='fa fa-search']")).click();
		SearchPage searchPage=new SearchPage(driver); 
		Assert.assertTrue(searchPage.displayvalidProduct());
		
	}
	@Test(priority=2)
	public void VerifySearchWithInValidProduct()
	{
		HomePage homepage=new HomePage(driver);
		homepage.enterProductInseachBoxField("Honda");
		homepage.clickOnSearchButton();
		//driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Honda");
		//driver.findElement(By.xpath("//i[@class='fa fa-search']")).click();
		SearchPage searchPage=new SearchPage(driver); 
		String actualText= searchPage.displayInvalidProductText();
		//String actualText=driver.findElement(By.xpath("//div[@id='content']/h2/following-sibling::p")).getText();
		Assert.assertEquals(actualText, "There is no product that matches the search no criteria.");
		
	}
	@Test(priority=3,dependsOnMethods={"VerifySearchWithInValidProduct"})
	public void VerifySearchWithoutAnyProduct()
	{
		HomePage homepage=new HomePage(driver);
		homepage.enterProductInseachBoxField("");
		homepage.clickOnSearchButton();
		//driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("");
		//driver.findElement(By.xpath("//i[@class='fa fa-search']")).click();
		SearchPage searchPage=new SearchPage(driver); 
		String actualText= searchPage.displayInvalidProductText();
		//String actualText=driver.findElement(By.xpath("//div[@id='content']/h2/following-sibling::p")).getText();
		Assert.assertEquals(actualText, "There is no product that matches the search criteria.");
		
	}
	
}
