package gAuthSubscriptions.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SonicStudio_UserDetailsPage {

WebDriver localdriver;
	
	//constructor
	public SonicStudio_UserDetailsPage(WebDriver remotedriver)
	{
		localdriver = remotedriver;
		PageFactory.initElements(remotedriver, this);
	}
	
	//locating Actions Dropdown button from the Users Details page
	@FindBy(xpath = "//button[text()='Actions']")
	@CacheLookup
	WebElement action;
	
	
	
	//performing click operation on Actions button in user details page
	public void clickAction() {
	action.click();
	}
	
	
}
