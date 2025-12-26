package com.tutorialninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;
	@FindBy(xpath="//input[@id='input-firstname']")
	private WebElement firstNameField;
	@FindBy(xpath="//input[@id='input-lastname']")
	private WebElement lastNameField;
	@FindBy(xpath="//input[@id='input-email']")
	private WebElement emailAddressField;
	@FindBy(xpath="//input[@id='input-telephone']")
	private WebElement telePhoneField;
	@FindBy(xpath="//input[@id='input-password']")
	private WebElement passwordField;
	@FindBy(xpath="//input[@id='input-confirm']")
	private WebElement confirmpasswordField;
	@FindBy(xpath="//input[@name='agree']")
	private WebElement clickPrivacyFieLd;
	@FindBy(xpath="//input[@value='Continue']")
	private WebElement ContinueButton;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement duplicateEmailAddress;
	
	@FindBy(xpath="//div[@class='text-danger']")
	private WebElement confirmpasswordNotMatch;
	public RegisterPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void firstNameField(String fname)
	{
		firstNameField.sendKeys(fname);
	}
	public void lastNameField(String lname)
	{
		lastNameField.sendKeys(lname);
	}
	public void emailaddressField(String emailaddress)
	{
		emailAddressField.sendKeys(emailaddress);
	}
	public void telePhoneField(String phone)
	{
		telePhoneField.sendKeys(phone);
	}
	public void passwordField(String pass)
	{
		 passwordField.sendKeys(pass);
	}
	public void confirmpasswordField(String cpass)
	{
		 confirmpasswordField.sendKeys(cpass);
	}
	public void clickOnAgreeField()
	{
		clickPrivacyFieLd.click();
	}
	public void clickOnContinueButton()
	{
		ContinueButton.click();
	}
	public String retrievEmailPasswordNotMatchingWarningText()
	{
		String duplicateEmailwarningtext=duplicateEmailAddress.getText();
		return  duplicateEmailwarningtext;
		 //
	}
	public String retrievconfirmPasswordNotMatchingWarningText()
	{
		String duplicateConfirmPasswarningtext=confirmpasswordNotMatch.getText();
		return  duplicateConfirmPasswarningtext;
		
	}
	
	
	
	

}
