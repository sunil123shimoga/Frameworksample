package packageOrgnaziation_Vtiger_Test;

	import java.time.Duration;

import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	import org.testng.annotations.Test;

	public class SamplerefreshTest {
		@FindBy (name = "user_name")
		private	WebElement ele1;
		@FindBy (name = "user_password")
		private	WebElement ele2;
		@FindBy (id = "submitButton")
	    private	WebElement ele3;
		
		@Test
		public void SampleTestwith() {
			WebDriver driver = new FirefoxDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("http://49.249.28.218:8888/");
			
			SamplerefreshTest s= PageFactory.initElements(driver, SamplerefreshTest.class);
			  
			s.ele1.sendKeys("admin");
			s.ele2.sendKeys("manager");
			s.ele3.click();
			driver.navigate().refresh();

}
	}
