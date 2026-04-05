package com.amazon.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.amazon.base.BasePage;

public class SignInPage extends BasePage{
	
	//WebElements on sign in page
	
	@FindBy(xpath="//h1[conatins(text(),'Sign in')]")
	private WebElement signInText;
	
	@FindBy(xpath="//*[contains(text(),'Email or mobile phone number')]")
	private WebElement EmailormobilephonenumberText;
	
	@FindBy(id="ap_eamil")
	private WebElement emailInputBox;
	
	@FindBy(xpath="//input[@id='continue']")
	private WebElement continueButton;
	
	@FindBy(id="legalTextRow")
	private WebElement conditionsAndPrivacyMessage;
	
	@FindBy(className="a-expander-prompt")
	private WebElement needHelp;
	
	@FindBy(id="createAccountSubmit")
	private WebElement createAccountButton;
	
	@FindBy(id="ap_password")
	private WebElement passwordInputBox;
	
	@FindBy(id="signInSubmit")
	private WebElement signInButton;
	
	@FindBy(id="auth-fpp-link-bottom")
	private WebElement forgotPasswordLink;
	
	@FindBy(xpath="//span[@class='a-list-item'and contains text(),'we can not find an account with that email address')]")
	private WebElement unregisteredEmail;
	
	@FindBy(xpath="//div[@class='a-alert-content, and conatains text(),' Wrond or Invalid Email adress or Mobile number please check']")
	private WebElement InvalidEmail;
	public SignInPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	//Getter methods for WebElement
	
	public WebElement getSignInText() {
		wait.waitForVisibilityOfWebElement(signInText);
		return signInText;
	}
	public WebElement getemailormobilephonenumberText() {
		wait.waitForVisibilityOfWebElement(EmailormobilephonenumberText);
		return EmailormobilephonenumberText;
	}
	public WebElement getemailInputBox() {
		wait.waitForVisibilityOfWebElement(emailInputBox);
		return emailInputBox;
	}
	public WebElement getcontinueButton() {
		wait.waitForVisibilityOfWebElement(continueButton);
		return continueButton;
	}
	public WebElement getconditionsAndPrivacyMessage() {
		wait.waitForVisibilityOfWebElement(conditionsAndPrivacyMessage);
		return conditionsAndPrivacyMessage;
	}
	public WebElement getEneedHelp() {
		wait.waitForVisibilityOfWebElement(needHelp);
		return needHelp;
	}
	public WebElement getcreateAccountButton() {
		wait.waitForVisibilityOfWebElement(createAccountButton);
		return createAccountButton;
	}
	public WebElement getpasswordInputBox() {
		wait.waitForVisibilityOfWebElement(passwordInputBox);
		return passwordInputBox;
	}
	public WebElement getsignInButton() {
		wait.waitForVisibilityOfWebElement(signInButton);
		return signInButton;
	}
	public WebElement getforgotPasswordLink() {
		wait.waitForVisibilityOfWebElement(forgotPasswordLink);
		return forgotPasswordLink;
	}
	
	public WebElement getunregisteredEmail() {
		wait.waitForVisibilityOfWebElement(unregisteredEmail);
		return unregisteredEmail;
	}
	public WebElement getInvalidEmail() {
		wait.waitForVisibilityOfWebElement(InvalidEmail);
		return InvalidEmail;
	}

	
	//Page Action
	
	
	public void enterEmailId(String email) {
		
		getemailInputBox().sendKeys(email);
	}
	public void enterPassword(String pwd) {
		
		getpasswordInputBox().sendKeys(pwd);
	}

	public void clickOnContinueButton() {
		getcontinueButton().click();
		
	}

	public String readUnregistredEmailIdError() {
	
		return unregisteredEmail.getText();
	}
	public String readInvalidEmailIdError() {
		
		return unregisteredEmail.getText();
	}
	
	
	
	public void clickOnSignInButton() {
		getsignInButton().click();
	}
	
	public void signInWithValidCredentials(String validEmail, String validPwd) {
		
	enterEmailId(validEmail);
	clickOnContinueButton();
	enterPassword(validPwd);
	getsignInButton();	
	}
	
	public String getTitleofThePage() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setupCorrectRegistrationPage() {
		wait.waitForVisibilityOfWebElement(createAccountButton);
		if(	wait.getElementPresentState()==true) {
			if(getsignInButton().isDisplayed()==true) {
				getemailInputBox().sendKeys("xiudgusgssssjs.com");
			clickOnContinueButton();
			getcreateAccountButton().click();
		}
			else {
				System.out.println("Facing issue in setting up registration Page");
			}
		}
	}
	

	public boolean verifyPresenceOfElementOnPage(List<String> fieldNames) {
		boolean result = true;
		int count =0;
		for(String fieldName : fieldNames) {
			WebElement element = getElementByFieldName(fieldName);
		}
		return result;
	}

	private WebElement getElementByFieldName(String fieldName) {
		// TODO Auto-generated method stub
		return null;
	}

	

}
