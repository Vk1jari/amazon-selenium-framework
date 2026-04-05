package com.amazon.utils;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CustomWait {
	
	private WebDriver driver;
	private WebDriverWait wait;
	private boolean elementState;
		
	public CustomWait(WebDriver driver , Duration timeout) {
		
		this.driver=driver;
		this.wait= new WebDriverWait(driver,timeout);
		
	}
	
	//Wait for an WebElement to visible
	public void waitForVisibilityOfWebElement(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			}
	    catch(TimeoutException e) {
	    //	e.printStackTrace();
	    	setElementPresentState(false);
	    	System.err.println("Element is not visibile after waiting : "+e.getRawMessage());
	    	
	    }
	}
	
	//Wiat for an WebElement to be Clickable
	public void waitForElementToBeClickable(WebElement element) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		catch(TimeoutException e) {
			    //	e.printStackTrace();
			    	System.err.println("Element is not clickable after waiting : "+e.getRawMessage());
			    	
			    }
		
	}
	
	//Wait for an element invisibility
	public void waitForInvisibilityOfElement(WebElement element) {
		try {
			wait.until(ExpectedConditions.invisibilityOf(element));
		}
		catch(TimeoutException e){
			System.err.println("Element is not invisible after waiting : "+e.getRawMessage());
			
		}
	}
	
	private void setElementPresentState(boolean state) {
		elementState = state;
		
	}
	
	public boolean getElementPresentState() {
		return elementState;
	}
}
