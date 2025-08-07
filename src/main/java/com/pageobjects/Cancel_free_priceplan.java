package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.reausable.Reausable;



public class Cancel_free_priceplan {

	public WebDriver driver;
	Reausable reuse= new Reausable();
	
	
	@FindBy(xpath = "//*[@class='secondary-button small-link']")
	   private WebElement Advance;
	
	@FindBy(xpath = "//*[@id='password']")
	private WebElement password1;
	
	
	public Cancel_free_priceplan(WebDriver driver) {
	       this.driver = driver;
	       PageFactory.initElements(driver, this);
	   }
	public void clickonadvance() throws Exception {
		reuse.click(driver, Advance);
	}
	
	public void pass() throws Exception {
		
		
	}


}


