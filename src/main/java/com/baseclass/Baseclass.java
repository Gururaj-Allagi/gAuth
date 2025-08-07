package com.baseclass;

import org.apache.batik.apps.rasterizer.Main;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.readconfig.ReadConfigfile;



public class Baseclass {
	ExtentTest test;
	static ReadConfigfile readconfig = new ReadConfigfile();
	
	//initializing values
	public static String baseUrl = readconfig.getApplicationURL();
	public String username = readconfig.getUsername();
	public String password = readconfig.getPassword();
	public static WebDriver driver;
	public static ExtentReports extent ;
	public ExtentSparkReporter sparkReporter;
	
	
//	@Parameters("browser")
//	@BeforeClass
	
//	public void setup(String br)
	public void Base() {
		
	
	
//		if(br.equals("chrome"))
//		{
		System.setProperty("webdriver.chrome.driver", readconfig.getChromePath());
		driver = new ChromeDriver();
//		}
//		else if(br.equals("firefox"))
//		{
//			System.setProperty("webdriver.gecko.driver", readconfig.getFireFoxPath());
//			driver = new FirefoxDriver();	
//		}
//		else if(br.equals("ie"))
//		{
//			System.setProperty("webdriver.ie.driver", readconfig.getIEPath());
//			driver = new InternetExplorerDriver();
//		}
		
		driver.get(baseUrl);
		
		
	}
	
}
