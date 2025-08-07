package gAuthSubscriptions.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SonicStudio_Users {

	
WebDriver localdriver;
	
	//constructor
	public SonicStudio_Users(WebDriver remotedriver)
	{
		localdriver = remotedriver;
		PageFactory.initElements(remotedriver, this);
	}
	
	//locating Actions dropdown from the Users page
	@FindBy(xpath = "//button[text()='Actions']")
	@CacheLookup
	WebElement actionsDropDown;
	
	
	
	//Perform actions on above located elements
	
	//performing click operation on actions dropdown button
	public void clickActionButton() {
	actionsDropDown.click();
	}
	
	
	
}
