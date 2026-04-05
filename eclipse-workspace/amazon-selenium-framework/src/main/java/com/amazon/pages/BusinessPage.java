package com.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amazon.base.BasePage;

public class BusinessPage extends BasePage {
	
	@FindBy(xpath="//img[@alt='Amezon Business']")
	private WebElement businessPageLogo;
	
	
	
	public BusinessPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	//Getter methods for Business page
	
	public WebElement getbusinessPageLogo(){
		wait.waitForVisibilityOfWebElement(businessPageLogo);
		return businessPageLogo;
	}

}
