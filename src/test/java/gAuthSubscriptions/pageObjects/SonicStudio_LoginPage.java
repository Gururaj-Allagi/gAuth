package gAuthSubscriptions.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SonicStudio_LoginPage {

	WebDriver localdriver;
	
	//constructor
	public SonicStudio_LoginPage(WebDriver remotedriver)
	{
		localdriver = remotedriver;
		PageFactory.initElements(remotedriver, this);;
	}
	
	//locating username from Sonic Studio login page
	@FindBy(xpath = "//*[@id='username']")
	@CacheLookup
	WebElement loginUsername;
	
	//locating password from Sonic Studio login page
	@FindBy(xpath = "//*[@id='password']")
	@CacheLookup
	WebElement loginPassword;
	
	//locating login button from Sonic Studio login page
	@FindBy(xpath = "//*[text()='Log in']")
	
	@CacheLookup
	WebElement loginButton;
	
	//Perform actions on above located elements
	//performing click operation on username textbox
	public void clickUsername() {
		loginUsername.click();
	}
	
	//performing sendKeys operation on username textbox to enter value
	
		
}
