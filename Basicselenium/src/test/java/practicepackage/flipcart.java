package practicepackage;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class flipcart {
public static void main(String[] args)throws InterruptedException {
	WebDriver driver = (WebDriver) new ChromeDriver();
	((WebDriver) driver).manage().window().maximize();
	((WebDriver) driver).navigate().to("https://www.flipkart.com/");
	driver.findElement(By.xpath("//div[@ class='_1sFryS _2alaMB']")).click();
	//Actions action= new Actions(driver);
	//WebElement searchtextfield=driver.findElement(By.id("small-searchterms"));
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("samsung S25 ultra");
	//action.moveToElement(searchtextfield).click().keyDown(Keys.SHIFT).sendKeys("samsung S25 ultra")
	//.keyUp(Keys.SHIFT).perform();
	//driver.findElement(By.xpath("//input[@type='text']")).sendKeys("samsung S25 ultra");
	//Actions action= new Actions(driver);
	//WebElement searchtextfield=driver.findElement(By.id("small-searchterms"));
	//action.moveToElement(searchtextfield).click().keyDown(Keys.SHIFT).sendKeys("samsung S25 ultra")
	//.keyUp(Keys.SHIFT).perform();
	driver.findElement(By.xpath("//button[@class='_2iLD__']")).submit();
	Actions action1= new Actions((WebDriver) driver);
	action1.scrollByAmount(0,2500).perform();
	Thread.sleep(3000);
	//WebElement myaccount=driver.findElement(By.linkText("my account"));
	//Actions action2= new Actions(driver);
	//action2.scrollToElement(myaccount).perform();
	driver.close();

	
}
}
