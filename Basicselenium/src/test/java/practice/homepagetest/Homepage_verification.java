package practice.homepagetest;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homepage_verification {
	@Test

	public void homepagetest() {
		// System.out.println(mtd.getName());
		String expectedpage = "Home";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://49.249.28.218:8888");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();
		String actTitle = driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
		// hard assert
		Assert.assertEquals(actTitle, expectedpage);

//		 if(actTitle.trim().equals(expectedpage)) {
//			 System.out.println(expectedpage + "page is verified == pass");
//		 }else {
//			 System.out.println(expectedpage + "page is notverified == fail");
//		 }

		driver.close();
		// System.out.println(mtd.getName()+ "Test end");
	}

	@Test
	public void verifyLogohomepagetest() {
		// System.out.println(mtd.getName()+"Test Start");

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://49.249.28.218:8888");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();

		boolean status = driver.findElement(By.xpath("//img[@title='vtiger-crm-logo.gif']")).isEnabled();
		// hard AAssert
		Assert.assertEquals(true, status);
		// Assert.assertTrue(status);

//	 if(status) {
//		 System.out.println( "Logo is verified == pass");
//	 }else {
//		 System.out.println( "Logo is notverified == fail");
//	 }

		driver.close();
		// System.out.println(mtd.getName()+ "Test end");
	}

}
