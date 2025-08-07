package gAuthSubscriptions.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SonicStudio_CapabilityDetails {
WebDriver localdriver;
	
	//constructor
	public SonicStudio_CapabilityDetails(WebDriver remotedriver)
	{
		localdriver = remotedriver;
		PageFactory.initElements(remotedriver, this);
	}
	
	//locating Delete button from the Capability Details page
	@FindBy(xpath = "//*[@title='Delete']")
	@CacheLookup
	WebElement deleteCapabilityButton;
	
	//locating Confirm Delete button from Delete confirmation dialogue box
	@FindBy(xpath = "(//button[text()='Delete'])[2]")
	@CacheLookup
	WebElement confirmDeleteCapabilityButton;
	
	//performing click operation on Delete button from the Capability Details page
	public void clickDeleteButton() {
	deleteCapabilityButton.click();
	}
	
	//performing click operation on confirm Delete button from delete confirmation dialogue box
	public void clickConfirmDeleteButton() {
	confirmDeleteCapabilityButton.click();
	}
}
