package gAuthSubscriptions.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SonicStudio_YourTools {

WebDriver localdriver;
	
	//constructor
	public SonicStudio_YourTools(WebDriver remotedriver)
	{
		localdriver = remotedriver;
		PageFactory.initElements(remotedriver, this);;
	}
	
	//Locating Users button on Your Tools page
	@FindBy(xpath = "")
	@CacheLookup
	WebElement userButton;
	
	//Perform actions on above located elements
	//performing click operation on Users button
	public void clickUserButton() {
	userButton.click();
	}
	
}
