package practice_testNG;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Producttest {
	@Test
	public void getProducttest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in");

		// Search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone", Keys.ENTER);

		// CAPTURE PRODUCT INFO
		String x = "//span[text()='iPhone 15 (128 GB) - Black']/ancestor::div[@data-cy='title-recipe']/following-sibling::div[contains(@class,'desktop-list-row')]/descendant::span[@class='a-price']/span[@class='a-offscreen']";
		String price = driver.findElement(By.xpath(x)).getText();
		System.out.println(price);
		driver.close();
	}

	@DataProvider
	public Object[][] getdata() {
		Object[][] objArr = new Object[2][2];
		objArr[0][0] = "iphone";
		objArr[0][1] = "iPhone 15 (128 GB) - Black";

		objArr[1][0] = "iphone";
		objArr[1][1] = "iPhone 15 (128 GB) - Blue";

		return objArr;
	}
}
