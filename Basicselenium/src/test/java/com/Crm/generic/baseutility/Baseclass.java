package com.Crm.generic.baseutility;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.comcaast.crm.generic.database_utility.DataBaseutility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class Baseclass {
	
	public DataBaseutility dlib= new DataBaseutility();
	public FileUtility flib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	public WebDriver driver= null;
	
	@BeforeSuite
	public void configBeforesuite() {
		System.out.println("execute BS");  //connect to DB,REPORTconfigure
	}

	@AfterSuite
	public void configAfterSuite() {
		System.out.println("execute AS"); // close DB, report backup
	}

	@BeforeClass
	public void configBeforeClass() {
		System.out.println("execute BC");//Launch the Browser
	}

	@AfterClass
	public void configAfterClass() {
		System.out.println("execute AC");//Close the BROWSER
	}

	@BeforeMethod
	public void configBeforeMethod() {
		System.out.println("execute BM");// Login
	}

	@AfterMethod
			public void configAfterMethod() {
				System.out.println("execute AM");// Logout
}
}