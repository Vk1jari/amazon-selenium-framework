package com.amazon.basetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.amazon.base.BasePage;
import com.amazon.pages.BusinessPage;
import com.amazon.pages.HomePage;
import com.amazon.pages.RegistrationPage;
import com.amazon.pages.SignInPage;
import com.amazon.testdatareaders.ExcelReader;

public class BaseTest {
	
	public BasePage basepage;
	public WebDriver driver;
	public HomePage homepage;
	public RegistrationPage registrationpage;
	public SignInPage singInPage;
	public BusinessPage businessPage;
	public ExcelReader excelReader;
	public com.amazon.utils.configReader configReader;
	
	@BeforeMethod
	public void baseSetup() {
		basepage =new BasePage(driver);
		driver= basepage.getDriver(configReader.getBrowser());
		configReader=new com.amazon.utils.configReader();
		driver.get(configReader.getUrl());
		
		// print the session Id
		String sessionId = ((RemoteWebDriver)driver).getSessionId().toString();
		System.out.println("Starting SessionId : "+sessionId);
		
		
		registrationpage = new RegistrationPage(driver);
		singInPage = new SignInPage(driver);
		homepage = new HomePage(driver);
		businessPage = new BusinessPage(driver);
		
		//Excel Reader
		excelReader = new ExcelReader("./src/test/resources/test-data/Test_Data_Fields_Verification.xlsx");
		
	}
	
	@AfterMethod
	public void CloseBrowser() {
		basepage.quitDriver();
	}

}
