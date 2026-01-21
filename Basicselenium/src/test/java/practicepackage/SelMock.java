package practicepackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class SelMock {

	private static TakesScreenshot searchtxt;

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// WebElement
		// searchtxt=driver.findElement(By.xpath("//input[@type='text']")).sendkeys
		/*
		 * WebElement se = driver.findElement(By.xpath("//select[@class=\"hbnjE2\"]"));
		 * 
		 * /*int minprice=100000; int maxprice=140000; for(int price= minprice; price
		 * <=maxprice; price+=100000) {
		 * 
		 * System.out.println(String.v); //price.sendkeys(String.valueOf(price)); }
		 * 
		 * searchtext.sendKeys("iphone16 pro max"); Thread.sleep(1000);
		 * driver.findElement(By.xpath("//button[@class='_2iLD__']")).submit();
		 * TakesScreenshot ts=(TakesScreenshot)driver;
		 */

		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("iphone");

		driver.findElement(By.xpath("//button[@type='submit']")).click();

	//	WebElement ele1 = driver.findElement(By.xpath("//select[@class='hbnjE2']"));
		//Select s = new Select(ele1);
		String windowHandle  = driver.getWindowHandle();
		driver.findElement(By.xpath("//img[@loading='eager']")).click();
		Set<String> windowHandles = driver.getWindowHandles();
		for (String window : windowHandles) {
			driver.switchTo().window(window);
			
		}
		//driver.switchTo().newWindow(windowHandles);
		TakesScreenshot ts = (TakesScreenshot) driver;
		Actions action = new Actions(driver);
		WebElement ele = driver.findElement(By.xpath("//span[contains(text(),'Seller')]"));
		action.scrollByAmount(0,800).perform();
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File permanet = new File("./Screenshots/page.png");
		FileHandler.copy(temp, permanet);
		
		driver.switchTo().window(windowHandle);
		driver.quit();

		/*WebElement ele = driver.findElement(By.xpath("//span[contains(text(),'Seller')]"));
		action.scrollByAmount(0,800).perform();
		/*TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File permanet = new File("./Screenshots/highlight.png");
		FileHandler.copy(temp, permanet);
		driver.close();

		/*
		 * Select s = new Select(ele1); s.selectByContainsVisibleText("10000");
		 * WebElement s2 =
		 * driver.findElement(By.xpath("(//select[@class='hbnjE2'])[2]"));
		 * s.selectByContainsVisibleText("30000");
		 */

		/*
		 * File sorsfile = searchtxt.getScreenshotAs(OutputType.FILE); File dstyfile=
		 * new File("./Screenshots/searchtxt.png"); FileHandler.copy(sorsfile,dstyfile);
		 * System.out.println("scr on we STF was successfull"); //Thread.sleep(2000);
		 */

	}

}
