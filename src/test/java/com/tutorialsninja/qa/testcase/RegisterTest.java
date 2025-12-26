package com.tutorialsninja.qa.testcase;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialninja.qa.base.Base;
import com.tutorialninja.qa.pages.AccountSuccessPage;
import com.tutorialninja.qa.pages.HomePage;
import com.tutorialninja.qa.pages.RegisterPage;
import com.tutorialninja.qa.utils.Utilities;

public class RegisterTest extends Base {
	public WebDriver driver;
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
		   //driver.findElement(By.xpath("//span[@class='caret']")).click();
		   homepage.clickOnRegisterButton();
		   //driver.findElement(By.xpath(" //a[normalize-space()='Register']")).click();
	}
	@Test(priority=1)
	public void VerifyRegisterAccountWithMandatoryFields()
	{
		   RegisterPage registerPage=new RegisterPage(driver);
		    registerPage.firstNameField("Salman");
		   //driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Salman");
		    registerPage.lastNameField("Khan");
		   // driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Khan");
		    registerPage.emailaddressField(Utilities.generateTimeStampEmail());
		  //driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(Utilities.generateTimeStampEmail());
		    registerPage.telePhoneField("892171261");
		    //driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("929278731");
		    registerPage.passwordField(prop.getProperty("ValidPassword"));
		    //driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("ValidPassword"));
		    registerPage.confirmpasswordField(prop.getProperty("ValidPassword"));
		    //driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("ValidPassword"));
		    registerPage.clickOnAgreeField();
		    //driver.findElement(By.xpath("//input[@name='agree']")).click();
		    registerPage.clickOnContinueButton();
		   //driver.findElement(By.xpath("//input[@value='Continue']")).click();
		    AccountSuccessPage accountsuccessPage=new AccountSuccessPage(driver);
		    String actaulWarningMessage=accountsuccessPage.retrievAccountSuccessHeadingText();
		  // String actaulWarningMessage = driver.findElement(By.xpath(" //h1[normalize-space()='Your Account Has Been Created!']")).getText();
		   //System.out.println(actaulWarningMessage);
           String ExpectedWarningMessage="Your Account Has Been Created!";
           Assert.assertTrue(actaulWarningMessage.contains(ExpectedWarningMessage), "Expected warning message not display Your Account Has Been Created!");
           }
	@Test(priority=2)
	public void VerifyRegisterAccountAllFields()
	{
		   RegisterPage registerPage=new RegisterPage(driver);
	       registerPage.firstNameField("Salman");
	       registerPage.lastNameField("Khan");
	       registerPage.emailaddressField(Utilities.generateTimeStampEmail());
	       registerPage.telePhoneField("892171261");
	       registerPage.passwordField(prop.getProperty("ValidPassword"));
		   registerPage.confirmpasswordField(prop.getProperty("ValidPassword"));
           registerPage.clickOnAgreeField();
           registerPage.clickOnContinueButton();
	       
		   /*driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("Salman");
		   driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("Khan");
		   driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(Utilities.generateTimeStampEmail());
		   driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("929278731");
		   driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(prop.getProperty("ValidPassword"));
		   driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys(prop.getProperty("ValidPassword"));
		   driver.findElement(By.xpath("//input[@name='agree']")).click();
		   driver.findElement(By.xpath("//input[@value='Continue']")).click();*/
          
 		  // String actaulWarningMessage = driver.findElement(By.xpath(" //h1[normalize-space()='Your Account Has Been Created!']")).getText();
 		   //System.out.println(actaulWarningMessage);
           AccountSuccessPage accountsuccessPage=new AccountSuccessPage(driver);
		    String actaulWarningMessage=accountsuccessPage.retrievAccountSuccessHeadingText();
            String ExpectedWarningMessage="Your Account Has Been Created!";
            Assert.assertTrue(actaulWarningMessage.contains(ExpectedWarningMessage), "Expected warning message not display Your Account Has Been Created!");
//		   String actaulWarningMessage = driver.findElement(By.xpath(" //h1[normalize-space()='Your Account Has Been Created!']")).getText();
//		   System.out.println(actaulWarningMessage);
//           String ExpectedWarningMessage="Your Account Has Been Created!";
//           Assert.assertTrue(actaulWarningMessage.contains(ExpectedWarningMessage), "Expected warning message not display Your Account Has Been Created!");
      }
	@Test(priority=3)
	public void VerifyRegisterduplicateEmailAddress()
	{
		   RegisterPage registerPage=new RegisterPage(driver);
	       registerPage.firstNameField("Salman");
	       registerPage.lastNameField("Khan");
	       registerPage.emailaddressField("Rehankhan56390@gmail.com");
	       registerPage.telePhoneField("892171261");
	       registerPage.passwordField(prop.getProperty("ValidPassword"));
		   registerPage.confirmpasswordField(prop.getProperty("ValidPassword"));
           registerPage.clickOnAgreeField();
           registerPage.clickOnContinueButton();
           String duplicateEmailWarningMessage=registerPage.retrievEmailPasswordNotMatchingWarningText();
           String ExpectedWarningMessage="Warning: E-Mail Address is already registered!";
           Assert.assertTrue(duplicateEmailWarningMessage.contains(ExpectedWarningMessage), "Expected warning email message not display Your Account Has Been Created!");
	}
	@Test(priority=4)
	public void VerifyRegisterPasswordNotConfirmPassword()
	{
		   RegisterPage registerPage=new RegisterPage(driver);
	       registerPage.firstNameField("Salman");
	       registerPage.lastNameField("Khan");
	       registerPage.emailaddressField("Rehankhan56390@gmail.com");
	       registerPage.telePhoneField("892171261");
	       registerPage.passwordField(prop.getProperty("ValidPassword"));
		   registerPage.confirmpasswordField("112928");
           registerPage.clickOnAgreeField();
           registerPage.clickOnContinueButton();
           String duplicateconfirmPasswordWarningMessage=registerPage.retrievconfirmPasswordNotMatchingWarningText();
           String ExpectedWarningMessage="Password confirmation does not match password!";
           Assert.assertTrue(duplicateconfirmPasswordWarningMessage.contains(ExpectedWarningMessage), "Expected warning confirm password message not display Your Account Has Been Created!");
	}


}
