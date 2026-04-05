package com.amazon.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.amazon.basetest.BaseTest;

public class SignInPageTest extends BaseTest{
	@BeforeMethod
	
	public void setupPage() {
		homepage.openSignInPage();
	}
	
	
	//verif logo
	@Test(groups= {"sanity"})
	public void isLogoPresentTest() {
		Assert.assertTrue(registrationpage.verifylogo(),"ERROR : Logo is not present on webpage");
	}
	@Test(groups= {"sanity"})
	public void pageTitleTest() {
		Assert.assertEquals(registrationpage.getTitleofThePage(), "Amezon SignIn" , "ERROR : Page title does not match. Expected : Amezon Registration. Actual |"+registrationpage.getTitleofThePage());
	}
	
	//Verify the Back and Forward Screnarios
	//Navigate back and verify prious page
	//Navigate forward and verify Signin page
	//Refresh and verify user is on same page
	
	public void backAndForwardScrenarioesTest() {
		basepage.navigateBack();
		Assert.assertEquals(basepage.getTitleofThePage(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
		basepage.navigateForward();
		Assert.assertEquals(singInPage.getTitleofThePage(), "Amezon Sign In");
		basepage.refreshPage();
		Assert.assertEquals(singInPage.getTitleofThePage(), "Amezon Sign In");	
	}
	
	//Sign In with UnregistredEmailId Emailid
	@Test(groups= {"regression"})
	public void signInWithUnregistredEmailIdTest() {
		singInPage.enterEmailId("abcd@gmail.com");
		singInPage.clickOnContinueButton();
		//Assert
		Assert.assertEquals(singInPage.readUnregistredEmailIdError(),"we can not found any account with that eamil id");
	}
	//SignIn with Invalid Email id
	@Test(groups= {"regression"})
	public void signInWithInvalidEmailIdTest() {
		singInPage.enterEmailId("vaibav92@gmail.com");
		singInPage.clickOnContinueButton();
		//Assert
		Assert.assertEquals(singInPage.readInvalidEmailIdError(),"Wrong or Invalid email adress or mobile number");
	}
	//Sign in with valid email address or pwd
	@Test(groups= {"regression"})
	public void signInwithValidCredentialsTest() {
		singInPage.signInWithValidCredentials("9604923285","1234566");
      // Assert sign is succefully checking with eamil id and pwd
	}


}
