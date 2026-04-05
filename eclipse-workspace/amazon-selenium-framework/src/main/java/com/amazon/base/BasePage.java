package com.amazon.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;

import com.amazon.utils.CustomWait;
import com.amazon.utils.configReader;

public class BasePage {
	
	protected WebDriver driver;
	protected CustomWait wait; 
	
	@FindBy(xpath="//i[@class='a-icon a-icon-logo' and @arial-label='amezon']")
	private WebElement logo;
	//Constructor
	public BasePage(WebDriver driver) {
		this.driver=driver;
		this.wait= new CustomWait(driver,Duration.ofSeconds(configReader.getGlobalWaitValue()));
	}

	public WebDriver getDriver(String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			ChromeOptions option = new ChromeOptions();
			option.addArguments("--incognito");
			
			driver= new ChromeDriver();
			driver.manage().window().maximize();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		}
		else{
			driver= new EdgeDriver();
			driver.manage().window().maximize();
		}
		return driver;
	}
	//Getter Method
	
	public WebElement getLogo() {
		wait.waitForVisibilityOfWebElement(logo);
		return logo;
	}
	public void quitDriver() {
		driver.quit();
	}
	
	//comman method
	
	//Logo
	public boolean verifylogo() {
		
		return getLogo().isDisplayed();
	}
	
	//Verifying the Title
	public String getTitleofThePage() {
		
		return driver.getTitle();
	}
	
	//current url
	public String getCurrentUrl() {
		
		return driver.getCurrentUrl();
	}
	public void navigateBack() {
		driver.navigate().back();
		
	}
	public void navigateForward() {
		driver.navigate().forward();
		
	}
	public void refreshPage() {
		driver.navigate().refresh();
		
	}

}
