package com.tutorialninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {
	WebDriver driver;
	//Objects
	@FindBy(linkText="HP LP3065")
	private WebElement validProduct;
	@FindBy(xpath="//div[@id='content']/h2/following-sibling::p")
	private WebElement InvalidProduct;
	public SearchPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public Boolean displayvalidProduct()
	{
		Boolean Productstatus=validProduct.isDisplayed();
		return  Productstatus;
		
	}
	public String displayInvalidProductText()
	{
		String ProductText=InvalidProduct.getText();
		return  ProductText;
		
	}
}
