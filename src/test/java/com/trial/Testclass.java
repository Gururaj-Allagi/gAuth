package com.trial;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;

public class Testclass extends Trialclass{

	@AfterClass
	public void trest1() {
		System.out.println("After claass");
	}
	
	@AfterTest
	public void test2() {
		System.out.println("After test");
		extent.flush();
	}
}
