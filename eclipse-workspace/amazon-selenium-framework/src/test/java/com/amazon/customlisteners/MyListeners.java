package com.amazon.customlisteners;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
//import org.apache.maven.surefire.shared.utils.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.IAnnotationTransformer;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.amazon.basetest.BaseTest;

public class MyListeners extends BaseTest implements ITestListener, IAnnotationTransformer{
	@Override
	public void onTestStart(ITestResult result) {
		//user this method to perform some action when test is started
		System.out.println("***************Starting Test**************** TestName ==> "+result.getName());
		
	}
	@Override
	public void onTestFailure(ITestResult result) {
		//user this method to perform some action when test is Failure
		//Ex-Take the webpage screenshot
		System.out.println("***************Test Failed**************** TestName ==> "+result.getName());
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyymmdd_hhmmss");
		
		String dynamicScreenshotName = result.getName()+formatter.format(now);
		File fIn=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(fIn,new File(System.getProperty("user.dir")+"./src/test/resources/Screenshot/"+dynamicScreenshotName+".png"));
		}catch(IOException io){
			io.printStackTrace();
		}
		
	}
	
	public void transform(ITestAnnotation annotation , Class testClass ,Constructor TestConstructor, Method testMethod ) {
		annotation.setRetryAnalyzer(MyRetryAnalyzer.class);
	}

}
