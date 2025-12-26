package com.tutorialninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	//Objects
	@FindBy(xpath="//span[@class='caret']")
	private WebElement myAccountDropMenu;
	@FindBy(xpath="//a[normalize-space()='Login']")
	private WebElement loginOption;
	@FindBy(xpath="//a[normalize-space()='Register']")
	private WebElement registerButton;
	
	@FindBy(xpath="//input[@placeholder='Search']")
	private WebElement searchBoxField;
	@FindBy(xpath="//i[@class='fa fa-search']")
	private WebElement searchButton;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	//Actions/Methods
	public void clickOnMyAccount()
	{
		myAccountDropMenu.click();
	}
	public void clickOnLoginOption()
	{
		loginOption.click();
	}
	public void clickOnRegisterButton()
	{
		registerButton.click();
	}
	public void enterProductInseachBoxField(String productText)
	{
		searchBoxField.sendKeys(productText);
	}
	public void clickOnSearchButton()
	{
		searchButton.click();
	}
	

}
