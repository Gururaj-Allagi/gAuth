package com.reausable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Reausable {
	public WebElement name456(WebDriver driver, By by, int timeout) {
		
		WebDriverWait wait=new WebDriverWait(driver, timeout);
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		return element;
		
		
	}
	
	public WebElement waitForElementToBeVisible(WebDriver driver, By by, int timeOut) {
        WebDriverWait wait = new WebDriverWait(driver, timeOut);
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(by));
        return element;
    }
	
	   public WebElement waitForElementToBeClickable(WebDriver driver, WebElement element, int timeOut) {
	        WebDriverWait wait = new WebDriverWait(driver, timeOut);
	        WebElement elmnt = wait.until(ExpectedConditions.elementToBeClickable(element));
	        return elmnt;
	    }
    
	
	public void click(WebDriver driver, WebElement element) {
    	if(element!=null) {
    		waitForElementToBeClickable(driver, element, 10);
            element.isDisplayed();
            element.click();
    	}
    	else {
    		System.out.println(element + "is present or not clickable");
    	}
    }
	
	public void sendKeys(WebDriver driver, WebElement element, String sendkey) {
   	if(element!=null) {
  		 waitForElementToBeClickable(driver, element, 20);
         element.isDisplayed();
         element.clear();
         element.sendKeys(sendkey);
    	}
    	else {
    		System.out.println(element + "is present or not editable");
    	}
    }
	
	 public String getText(WebDriver driver, WebElement element) {
	    	String get_text = "";
	    	if(element!=null) {
	    		waitForElementToBeClickable(driver, element, 20);
	            element.isDisplayed();
	            get_text = element.getText();
	    	}
	    	else {
	    		System.out.println(element + "is not dispalyed");
	    	}
	    	
	    	return get_text;
	    }
	 
	 public void select_dd_value_byVisibleText(WebDriver driver, WebElement element,  String dd_value) {
		Select real =new Select(element);
		if(element!=null) {
    		waitForElementToBeClickable(driver, element, 20);
            element.isDisplayed();
            real.selectByVisibleText(dd_value);
    	}
    	else {
    		System.out.println(element + "is not dispalyed");
    	}
		
	}

}
