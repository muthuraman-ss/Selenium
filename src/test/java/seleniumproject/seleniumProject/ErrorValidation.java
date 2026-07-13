package seleniumproject.seleniumProject;

import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponents.BaseTest;
import TestComponents.Retry;


public class ErrorValidation extends BaseTest{
	@Test(retryAnalyzer = Retry.class)
	public void ErrormsgCheck() {
		String name = "ZARA COAT 3";
		obj.landingpage_login("invalid@test.com", "Muthu@@@123");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		Assert.assertEquals("Incorrecttt email or password.", obj.getErrorMesssage());
		
	}
	
	
}
