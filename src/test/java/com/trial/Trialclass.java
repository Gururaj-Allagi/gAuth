package com.trial;

import java.io.File;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Trialclass {
    public static ExtentReports extent ;
	public static ExtentSparkReporter sparkReporter;
	public static ExtentTest test;
	
	@Parameters("bro")
	@BeforeTest
	public void name() {
		System.out.println("Before test");
		extent = new ExtentReports();
		sparkReporter = new ExtentSparkReporter(new File(System.getProperty("user.dir")+"\\report.html"));
		extent.attachReporter(sparkReporter);
		
		
		
		
	}
	@BeforeClass
	public void name1() {
		System.out.println("Before class");
		
	}
	
	   
		@Test(priority=1)
		public void data() {
			System.out.println("Test1");
			test=extent.createTest("first test");
			test.log(Status.INFO, "Test one started");
		
			
		
		}
		@Test(priority=2)
		public void name2() {
			System.out.println("Test2");
			test=extent.createTest("second test");
			test.log(Status.INFO, "Test two started");
			
		}
		
		@Test(priority=3)
		public void name3() {
			System.out.println("Test3");
			test=extent.createTest("three test");
			test.log(Status.INFO, "Test three  started");
			}
	
	
}
