package com.amazon.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.amazon.base.BasePage;

public class HomePage extends BasePage{
	
	private Actions action;
	
	@FindBy(id="nav-link-accountList")
	public WebElement accountAndLists;
	
	@FindBy(xpath="//div[@id='nav-flyout-ya-signin']//span[text()='sign in']")
	public WebElement signInButton;
	
	@FindBy(xpath="//div[@id='nav-flyout-ya-signin']//a[text()='start here']")
	public WebElement newCustomerStartHere;
	
	
	
	

	//open registration page 
	
	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
		action = new Actions(driver);
		//this.Wait= new WebDriverWait(driver,timeout);
		
	}

	public void openRegistrationPage() {
		
	
		action.moveToElement(getAccountAndListsElement()).perform();
		getStartHereElement().click();
		}

	public void openSignInPage() {
		action.moveToElement(getAccountAndListsElement()).perform();
		getSignInButton().click();
		
	}
	//Getter methods of the WebElment
	
	public WebElement getAccountAndListsElement() {
		wait.waitForVisibilityOfWebElement(accountAndLists);
		return accountAndLists;
	}
	public WebElement getStartHereElement() {
		wait.waitForVisibilityOfWebElement(newCustomerStartHere);
		return newCustomerStartHere;
	}
	
	public WebElement getSignInButton() {
		wait.waitForVisibilityOfWebElement(signInButton);
		return signInButton;
		
	}
}
