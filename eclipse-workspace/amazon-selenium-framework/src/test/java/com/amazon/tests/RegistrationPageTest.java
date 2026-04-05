package com.amazon.tests;

import java.io.IOException;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.amazon.basetest.BaseTest;
import com.amazon.pages.RegistrationPage;

public class RegistrationPageTest extends BaseTest {
	
	@BeforeMethod(alwaysRun=true)
	public void SetupPage() {
		
		//open the registration page From Home page of the amezon
		homepage.openRegistrationPage();
		singInPage.setupCorrectRegistrationPage();
		
	}
	@Test(groups= {"sanity"})
	public void isLogoPresentTest() {
		Assert.assertTrue(registrationpage.verifylogo(),"ERROR : Logo is not present on webpage");
	}
	
	@Test(groups= {"sanity"})
	public void pageTitleTest() {
		Assert.assertEquals(registrationpage.getTitleofThePage(), "Amezon Registration" , "ERROR : Page title does not match. Expected : Amezon Registration. Actual |"+registrationpage.getTitleofThePage());
	}
	@Test(groups= {"regression"})
	public void verifyMobileNumberTest() {
		registrationpage.verifyMobileNumberFunctionality1();
		Assert.assertEquals(registrationpage.getTitleofThePage(),"Authentication required");
	}
	
	@Test(groups= {"regression"})
	public void singInlinkTest() {
		registrationpage.getSignInLink();
		Assert.assertEquals(singInPage.getTitleofThePage(), "Amezon SingIn","ERROR : Sign in page is not opened after clicking on the signin link");
		Assert.assertTrue(singInPage.getSignInText().isDisplayed(),"ERROR : Sign in page is not opened after clicking on the signin link");
	}
	
	@Test(groups= {"regression"})
	public void creteBusinessAccountTest() {
		registrationpage.clickOnCreateBusinessAccountLink();
			Assert.assertEquals(businessPage.getTitleofThePage(), "Amezon Business",
					"ERROR : Business in page is not opened after clicking on the Business link");
			}

	
//Verify the input fields/fields/ links buttons on sign in page
	@Test(groups = {"sanity"})
public void fieldsOnThePageTest() throws IOException {
		List<String>fieldNames = excelReader.getFieldNamesFromExcel("RegistrationPage");
		Assert.assertTrue(registrationpage.verifyPresenceOfElementsOnPage(fieldNames),"Some Elements not present in the registration page");
		

	
	
	//we can store the all the expected fields in excel and compare with actual fields at run time
	//Assert all the fields and print any of the fields is not present from the expected fields

	
}
}
