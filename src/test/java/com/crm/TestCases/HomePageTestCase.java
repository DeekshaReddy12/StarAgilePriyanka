package com.crm.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.Pages.HomePage;

public class HomePageTestCase extends BaseClass{
	@Test(priority = 1)
	  public void verifyURL() {
		  hp = new HomePage(driver);
		  String actURL = hp.getAppURL();
		  Assert.assertTrue(actURL.contains("crm"), "Test fail: URL not matched");
		  System.out.println("Test pass: URL matched");
	  }
	  
	  @Test(priority = 2)
	  public void verifyTitle() {
		 String actTitle =  hp.getAppTitle();
		 Assert.assertTrue(actTitle.contains("Customer Service"), "Test fail: Title not matched");
		 System.out.println("Test pass: Title matched");
	  }
	  
	  @Test(priority = 3)
	  public void signinLink() {
		  String nextPageURL = hp.getStatusOfLink();
		  Assert.assertTrue(nextPageURL.contains("login"), "Test fail: URL not matched");
		  System.out.println("Test pass: Page URL matched");
	  }
}
