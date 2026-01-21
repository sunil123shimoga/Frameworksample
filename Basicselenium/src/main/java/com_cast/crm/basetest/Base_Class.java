package com_cast.crm.basetest;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.cast.crm.objectrepositoryUtility.Homepage;
import com.cast.crm.objectrepositoryUtility.Loginpage;
import com.comcaast.crm.generic.database_utility.DataBaseutility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;

public class Base_Class {
	// Create Object
	public FileUtility flib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	public DataBaseutility dlib = new DataBaseutility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	public ExtentSparkReporter spark;
	public ExtentReports report;
	
     @BeforeSuite(groups = { "smokeTest", "regrssionTest" })
	public void configBeforesuit() throws SQLException 
     {
		System.out.println("===Connect to DB , Report config===");
		dlib.getDbconnection();
		// below one is from sample report 
		//Spark report config
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suit Results");
		spark.config().setReportName("CMR Report");
		spark.config().setTheme(Theme.DARK);
		
		//Add env information & create test
		 report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS","Window-10");
		report.setSystemInfo("BROWSER","CHROME-100");
	}

	@BeforeClass
	public void configBeforeclass() throws Throwable {
		System.out.println("===Launch the BROWSER===");
		String BROWSER = flib.getdatafrompropertiesFile("browser");
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver = driver;
		Homepage hp = new Homepage(driver);
		UtilityClassObject.setDriver(driver);
	}

	@BeforeMethod(groups = { "smokeTest", "regressionTest" })
	public void configBM() throws Throwable {

		String URL = flib.getdatafrompropertiesFile("url");
		String USERNAME = flib.getdatafrompropertiesFile("username");
		String PASSWORD = flib.getdatafrompropertiesFile("password");
		Loginpage lp = new Loginpage(driver);
		lp.loginToapp(URL, USERNAME, PASSWORD);
	}

	@AfterMethod(groups = { "smokeTest", "regrssionTest" })
	public void configAM() {
		System.out.println("=logout=");
		Homepage hp = new Homepage(driver);
		hp.logout();
	}

	@AfterClass
	public void configAC() {
		System.out.println("==Close the BROWSER==");
		driver.quit();
	}
    @AfterSuite
     public void configAS()throws SQLException {
		System.out.println("==close Db, Report backup==");
		dlib.getDbClose(); 
		report.flush();

	}

}
