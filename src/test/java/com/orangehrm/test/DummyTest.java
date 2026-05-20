package com.orangehrm.test;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyTest extends BaseClass{
	
	@Test
	public void dummyTest() {
		//Test checking
		//ExtentManager.startTest("DummyTest1 Test"); ->this has been implement in TestListener class
		String title = getDriver().getTitle();
		ExtentManager.logStep("verifying the title");

		assert title.equals("OrangeHRM") : "Test Failed - Tiitle Not Matched";

		System.out.println("Test Passed - Title Matched");
		//ExtentManager.logSkip("This case is skipped"); ->this has been implement in TestListener class
		//throw new SkipException("Skipping the test as part of Testing"); 
	
	}
	
}
