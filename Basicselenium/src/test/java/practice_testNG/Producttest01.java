package practice_testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;

public class Producttest01 {

	@Test(dataProvider = "getData")
	public void producttest(String brandName, String productName)throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	  //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.get("https://www.amazon.in");

		// Search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName, Keys.ENTER);

		// Capture product price
		String x = "//span[contains(text(),'" + productName + "')]" + "/ancestor::div[@data-cy='title-recipe']"
				+ "/following-sibling::div[contains(@class,'desktop-list-row')]"
				+ "//span[@class='a-price']/span[@class='a-offscreen']";

		String price = driver.findElement(By.xpath(x)).getText();
		System.out.println("Price of " + productName + " : " + price);

		driver.quit();
	}
	@DataProvider
	public Object[][] getData() throws Throwable {
		ExcelUtility elib = new ExcelUtility();
		int rowcount = elib.getRowcount("product");

		Object[][] objArr = new Object[rowcount][2];
		for (int i = 0; i < rowcount; i++) {
			objArr[i][0] = elib.getDataFromExcel("product", i + 1, 0);
			objArr[i][1] = elib.getDataFromExcel("product", i + 1, 1);
		}
		return objArr;
	}
}
