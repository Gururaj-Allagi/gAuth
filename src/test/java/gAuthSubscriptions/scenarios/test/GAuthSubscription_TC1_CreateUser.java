package gAuthSubscriptions.scenarios.test;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import gAuthSubscriptions.pageObjects.SonicStudio_CreateUser;
import gAuthSubscriptions.pageObjects.SonicStudio_LoginPage;
import gAuthSubscriptions.pageObjects.SonicStudio_Users;
import gAuthSubscriptions.pageObjects.SonicStudio_YourTools;


public class GAuthSubscription_TC1_CreateUser extends BaseClass{
	ExtentTest test;
	
	
	@Test
	public void createNewUser() throws IOException {
		
		Logger logger = (Logger) LogManager.getLogger(GAuthSubscription_TC1_CreateUser.class);
		
//		ExtentTest test = extent.createTest("TC1_CreateNewUser");
		try {
		test=extent.createTest("TC1_ create user ");
		
		
		//Step1: Navigate to Sonic Studio URL
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		test.log(Status.INFO, "Launching Sonic studio url");
		logger.info("Sonic Studio URL is launched");
		
		
		SonicStudio_LoginPage lp = new SonicStudio_LoginPage(driver);
		
		//Step2: Enter the username 
		lp.clickUsername();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		test.info("Clicking on username textbox to enter username");
		logger.info("Clicking on UserName textbox to enter data");
		lp.setUsername(username);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		test.pass("Username entered successfully");
		logger.info("Username successfully entered in the username textfield");
		
		}
	
	
}
