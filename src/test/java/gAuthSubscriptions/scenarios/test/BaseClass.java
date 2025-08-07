package gAuthSubscriptions.scenarios.test;



import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.Markup;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import TestDataUtility.TestUtil;
import gAuthSubscriptions.utilities.ReadConfig;

public class BaseClass {
	ExtentTest test;
	ReadConfig readconfig = new ReadConfig();
	
	//initializing values
	public String baseUrl = readconfig.getApplicationURL();
	public String username = readconfig.getUsername();
	public String password = readconfig.getPassword();
	public WebDriver driver;
	public static ExtentReports extent ;
	public ExtentSparkReporter sparkReporter;
	
	
	@Parameters("browser")
	@BeforeClass
	public void setup(String br) {
		if(br.equals("chrome"))
		{
		System.setProperty("webdriver.chrome.driver", readconfig.getChromePath());
		driver = new ChromeDriver();
		}
		else if(br.equals("firefox"))
		{
			System.setProperty("webdriver.gecko.driver", readconfig.getFireFoxPath());
			driver = new FirefoxDriver();	
		}
		else if(br.equals("ie"))
		{
			System.setProperty("webdriver.ie.driver", readconfig.getIEPath());
			driver = new InternetExplorerDriver();
		}
		
		driver.get(baseUrl);
		
		
	}
	
//	public void getscreenshot(WebDriver driver) throws IOException {
//		TakesScreenshot ts = (TakesScreenshot)driver;
//        File source = ts.getScreenshotAs(OutputType.FILE);
//        String dest = System.getProperty("user.dir") +"\\ErrorScreenshots\\screenshotname.png";
//        File destination = new File(dest);
//        FileUtils.copyFile(source, destination); 
//        test.log(Status.FAIL, test.addScreenCaptureFromPath(System.getProperty("user.dir")) +"\\ErrorScreenshots\\screenshotname\\.png");
//	       
//       
//        
//     }
//        
//        
//        @AfterMethod
//	    public void resultscreenshot() throws IOException {
//        	BaseClass classname= new BaseClass();
//	    	String screenShotPath = classname.getscreenshot(driver, "screenShotName");
//	    	test.log(Status.FAIL, test.addScreenCaptureFromPath(screenShotPath));
//	    	test.fail("details").addScreenCaptureFromBase64String(screenShotPath);
//	    	test.log(Status.FAIL,(Markup) test.addScreenCaptureFromBase64String(screenShotPath));
//	    	test.fail("failed error", MediaEntityBuilder.createScreenCaptureFromPath(getscreenshot(driver," name")).build());
//	   }
        
	
	@BeforeTest
		public void BeforeSuite() {
		
//		sparkReporter = new ExtentSparkReporter("GAuthSubscriptionsReport.html");
//		extent = new ExtentReports();
//		extent.attachReporter(sparkReporter);
//	   System.out.println("Hi pradeep kumara before test");
		   extent = new ExtentReports();
	  	   sparkReporter = new ExtentSparkReporter(new File(System.getProperty("user.dir")+"\\report.html"));
	  	   extent.attachReporter(sparkReporter);
	  
	}
	
	@AfterClass
	public void AfterSuite() {
		extent.flush();
		
	}
	
	
	//@AfterClass
	//public void teardown() {
	//	driver.quit();
	//}
}
