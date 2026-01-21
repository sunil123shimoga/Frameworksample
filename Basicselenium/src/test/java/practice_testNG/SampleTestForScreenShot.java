package practice_testNG;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.testng.annotations.Test;

public class SampleTestForScreenShot {
@Test
public void amazonTest() throws IOException, InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in/ref=nav_logo");
	Thread.sleep(1000);
	// s1 : create an Object to EventFiring webdriver
	EventFiringWebDriver edriver = new EventFiringWebDriver(driver);
	
	// s1 : use getScreenShotAs method to get file type of screenshot
   File srcFile= edriver.getScreenshotAs(OutputType.FILE);
    
   //s3 : Store ScreenShot on local driver.
   FileUtils.copyFile(srcFile, new File ("./Screenshots/test.png"));
}
}

