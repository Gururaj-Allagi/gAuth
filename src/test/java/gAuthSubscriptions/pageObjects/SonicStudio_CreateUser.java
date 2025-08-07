package gAuthSubscriptions.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SonicStudio_CreateUser {

WebDriver localdriver;
	
	//constructor
	public SonicStudio_CreateUser(WebDriver remotedriver)
	{
		localdriver = remotedriver;
		PageFactory.initElements(remotedriver, this);;
	}
	
	//locating web elements present on the web page
	
	//locating FirstName from Create User page
	@FindBy(xpath = "")
	@CacheLookup
	WebElement firstName;
	
	//locating LastName from Create User page
	@FindBy(xpath = "")
	@CacheLookup
	WebElement lastName;
	
	//locating Address Line1 from Create User page
	@FindBy(xpath = "")
	@CacheLookup
	WebElement addressL1;
	
	//locating Address Line2 from Create User Page
	@FindBy(xpath = "")
	@CacheLookup
	WebElement addressL2;
	
	//locating Address Line3 from Create User Page
	@FindBy(xpath = "")
	@CacheLookup
	WebElement addressL3;
	
	//locating PostalCode from Create User Page
	@FindBy(xpath = "")
	@CacheLookup
	WebElement postlCd;
	
	//locating City from Create User Page
	@FindBy(xpath = "")
	@CacheLookup
	WebElement city;
	
	
	//Perform actions on above located elements
	
	//performing click operation on firstName textbox
	public void clickFirstName() {
	firstName.click();
	}
		
	//performing sendKeys operation on firstName textbox to enter value
	public void setFirstName(String fname)
	{
	firstName.sendKeys(fname);
	}
	
	//performing click operation on lastName textbox
	public void clickLastName() {
	lastName.click();
	}
	
	
	
}
