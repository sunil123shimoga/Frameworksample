package practice_test;

import org.testng.annotations.Test;

import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;


public class SampleverifyTest {
	@Test
	public void sampleverifyTest(Method mtd) {
		
		System.out.println(mtd.getName() + "Test Start");
		SoftAssert assobj = new SoftAssert();
		
	   Reporter.log("step-1");		
	   Reporter.log("step-2");
	   assobj.assertEquals("Home", "Home");
	   Reporter.log("step-3");		
	   assobj.assertEquals("Home", "Home-CRM");
	   Reporter.log("step-4");	
	   assobj.assertAll();
	   
		System.out.println(mtd.getName()  +   " --- Test End");
	}
	@Test
	public void verifylogotest(Method mtd) {
		
		System.out.println(mtd.getName() + "Test Start");
		Reporter.log("step-1");		
		Reporter.log("step-2");
		   Assert.assertTrue(true);
		   Reporter.log("step-3");	 
		   Reporter.log("step-4");		
		  SoftAssert assobj = new SoftAssert();
		  assobj.assertAll();
		  System.out.println(mtd.getName()  +  " -- Test End");
	}



}
