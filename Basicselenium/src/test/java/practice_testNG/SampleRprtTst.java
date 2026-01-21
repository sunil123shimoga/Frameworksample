package practice_testNG;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleRprtTst {
 //public ExtentReports report;
//	@Test 
//	public void createContactTest() {
//	 // spark report config
//	ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report.html");
//	spark.config().setDocumentTitle("CRM Test Suit Results");
//	spark.config().setReportName("CMR Report");
//	spark.config().setTheme(Theme.DARK);
// 
//	//add Env information and create test
//	ExtentReports report=new ExtentReports();
//	report.attachReporter(spark);
//	report.setSystemInfo("OS","Window-10");
//	report.setSystemInfo("BROWSER","CHROME-100");
//	}
//	
//	@AfterSuite
//	public void configAS() {
//		
//		report.flush();
//		}
//	
	@Test
	public void createContactTest1() {
		 WebDriver driver = new ChromeDriver();
		 driver.get("http://49.249.28.218:8888");
		 
		TakesScreenshot eDriver = (TakesScreenshot)driver;
		String filePath = eDriver.getScreenshotAs(OutputType.BASE64);// we use B64 becuse extent report supports B64 it returns location
		 
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report.html");
	spark.config().setDocumentTitle("CRM Test Suit Results");
		spark.config().setReportName("CMR Report");
		spark.config().setTheme(Theme.DARK);
 
		//add Env information and create test
		ExtentReports report=new ExtentReports();
	report.attachReporter(spark);
	report.setSystemInfo("OS","Window-10");
	report.setSystemInfo("BROWSER","CHROME-100");
    ExtentTest test	= report.createTest("createContactTest");
    
    test.log(Status.INFO, "login to app");
	test.log(Status.INFO, "Navigate to contact page");
	test.log(Status.INFO, "Create contact");
	
	//here you can do make test case fail HDFC = HFDC 
	if("HDFC".equals("HDF")) {
		test.log(Status.PASS,"contact is create");
	}else {
		test.addScreenCaptureFromBase64String(filePath,"ErrorFile");

}	report.flush();
	driver.quit();
}
}
