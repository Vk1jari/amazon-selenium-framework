package com.amazon.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amazon.base.BasePage;

public class RegistrationPage extends BasePage
{
	
	//WebElement on Registration or Create Page
	@FindBy(id="ap_phone_number23")
	private WebElement emailId;
	
	@FindBy(id="ap_customer_name12")
	private WebElement yourName;
	
	@FindBy(id="ap_password")
	private WebElement yourPass;
	
	@FindBy(xpath="//h1[contains(text(),'Create account')]")
	private WebElement CrateBusinessAccount;
	
	@FindBy(xpath="//div[contains(text(),'Passwords must be atleast 6 characters')]")	
	private WebElement passInfoMeassage;
	
	@FindBy(xpath="//span[conatains(text(),'Verify Mobile Number')]")
	private WebElement VerifyMobileNumberButton;
	
	@FindBy(id="mobileClaimDisclosureMessageRelaxed")
	private WebElement verifyMobileNumberMessage;
	
	@FindBy(xpath="//*[conatins(text(),'Already have an account?')]")
	private WebElement alreadyHaveAccountText;
	
	@FindBy(xpath="//a[@class='a-link-emphasis'and contains(text(),'sign in')]")
	private WebElement signInLink;
	
	public RegistrationPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
		
	}
	
	//WebElement Getter methods
	
	public WebElement getYourName() {
		//Object wait;
		wait.waitForVisibilityOfWebElement(yourName);
		return yourName;
	}
	
	public WebElement getEmailId() {
		wait.waitForVisibilityOfWebElement(emailId);
		return emailId;
	}
	public WebElement getYourPass() {
		wait.waitForVisibilityOfWebElement(yourPass);
		return yourPass;
	}
	public WebElement getCrateBusinessAccount() {
		wait.waitForVisibilityOfWebElement(CrateBusinessAccount);
		return CrateBusinessAccount;
	}
	public WebElement getPassInfoMeassage() {
		wait.waitForVisibilityOfWebElement(passInfoMeassage);
		return passInfoMeassage;
	}
	public WebElement getVerifyMobileNumberButton() {
		wait.waitForVisibilityOfWebElement(VerifyMobileNumberButton);
		return VerifyMobileNumberButton;
	}
	public WebElement getVerifyMobileNumberMessage() {
		wait.waitForVisibilityOfWebElement(verifyMobileNumberMessage);
		return verifyMobileNumberMessage;
	}
	public WebElement getAlreadyHaveAccountText() {
		wait.waitForVisibilityOfWebElement(alreadyHaveAccountText);
		return alreadyHaveAccountText;
	}
	
	public WebElement getSignInLink() {
		wait.waitForVisibilityOfWebElement(signInLink);
		return signInLink;
		
	}
	//Page Action
	
	public void enterYourName(String name ) {
		getYourName().sendKeys(name);
	}
	public void enterEmailId(String mNumber ) {
		getYourName().sendKeys(mNumber);
	}
	public void enterYourPassword(String pwd ) {
		getYourName().sendKeys(pwd);
	}
	public void clickOnVerifyMobileNumberButton() {
		getVerifyMobileNumberButton().click();
	}
	
	public void verifyMobileNumberFunctionality1() {
		enterYourName("name");
		enterEmailId("mNumber");
		enterYourPassword("pwd");
		clickOnVerifyMobileNumberButton();
		
		
	}
	public void clickOnSignInLink1() {
		getSignInLink().click();
		
	}


	public void clickOnCreateBusinessAccountLink() {
		
		getCrateBusinessAccount().click();
	}

	
	public boolean verifyPresenceOfElementsOnPage(List<String> fieldNames) {
	
	boolean result =true;
	int count =0;
	for(String fieldName: fieldNames) {
		WebElement element = getElementByFieldName(fieldName);
		
		if(element==null) {
		    System.out.println(
		    		"Element is null , so please make sure you have added corresponding webelement for this field " + fieldName + "in Excel");
		    result = false;
		    continue;
		}
		 if(wait.getElementPresentState() ==true) {
			 if(element.isDisplayed()==true) {
				 System.out.println(fieldName+"is present on the page");
			 }
			 else {
				 System.out.println(fieldName+"is Not present on the webPage");
				 count++;
			 }
		}
		 if(count!=0) {
			 result=false;
	}
		 return result;
	}
	return result;
	}
	private WebElement getElementByFieldName(String fieldName) {
		WebElement element = null;
		try {
			switch(fieldName.toLowerCase()) {
			case "your name":
				getYourName();
				element=yourName;
				break;
				
			case "Email id":
				getEmailId();
				element=emailId;
				break;	
			case "password":
				getYourPass();
				element=yourPass;
				break;	
				
			case "Verify Mobile Number Button":
				getVerifyMobileNumberButton();
				element=VerifyMobileNumberButton;
				break;	
				
			case "Crate Business Account":
				getCrateBusinessAccount();
				element=CrateBusinessAccount;
				break;	
				
			case "signIn Link":
				getSignInLink();
				element=signInLink;
				break;	
			
		case "Already have an account":
			getAlreadyHaveAccountText();
			element=alreadyHaveAccountText;
			break;	
			default:
				throw new IllegalArgumentException("Invalid Field name: "+ fieldName);
		}
		}
		catch(IllegalArgumentException ie) {
			System.out.println(ie.getMessage());
			
		}
		return element;
	}
	

}
