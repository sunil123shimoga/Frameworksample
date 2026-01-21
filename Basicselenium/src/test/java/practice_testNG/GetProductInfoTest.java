package practice_testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetProductInfoTest {
	@Test
	public void getproductInfotest() {
		ChromeDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.com/");
		
		//Search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone",Keys.ENTER);
		
		//CAPTURE PRODUCT INFO
		String x = "//span[text()='Apple iPhone 12, 256GB, Blue - Boost Mobile (Renewed)']/../../../../..]";
		String price =driver.findElement(By.xpath(x)).getText();
		System.out.println(price);
		driver.close();
	}

}
