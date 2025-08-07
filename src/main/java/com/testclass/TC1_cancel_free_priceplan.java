package com.testclass;

import org.testng.annotations.Test;

import com.baseclass.Baseclass;
import com.pageobjects.Cancel_free_priceplan;



public class TC1_cancel_free_priceplan extends com.baseclass.Baseclass {
	 @Test(priority = 1)
		public void createuser() throws Exception {
		 Cancel_free_priceplan pr = new Cancel_free_priceplan(Baseclass.driver);
		    pr.clickonadvance();
}
}