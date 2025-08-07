package GAuthSubscriptionScenarios;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import TestDataUtility.TestUtil;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class GAuthSubscription_TS001_CreateUser  {
	WebDriver driver;
	
	@BeforeTest
	
	public void loginSonicStudio() {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Selenium\\chromedriver_win32\\chromedriver.exe");
		driver = new ChromeDriver();	
		
		//Maximize the window
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@DataProvider
	public Iterator<Object[]> getTestData() {
		ArrayList<Object[]> testData = TestUtil.getDataFromExcel();
		return testData.iterator();
	}
	
	
	@Test(dataProvider="getTestData")
	
	public void userCreationTest(String url, String username, String password, String firstName, String lastName, 
			String address1, String address2, String address3, String postalCode, String city, String state, 
			String phoneNumber, String mobileNumber, String testUserDescription, String authenticationEmail, 
			String authPassword, String countryCodeOverride) {
	
		}

}
