package practicepackage;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Multiplewindows { 
	public static void main(String[] args)throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(3000);
	String parentwindow=driver.getWindowHandle();
   driver.findElement(By.linkText("Facebook")).click();
   Thread.sleep(3000);
   Set<String>childwindows=driver.getWindowHandles();
   for(String windows:childwindows) {
	   driver.switchTo().window(windows);
	   if(driver.getTitle().contains("Facebook"))
		   //Thread.sleep(1000); 
	   {		 
			  driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("sunil@27.com");
			  Thread.sleep(2000);
	   }
	   }
		   driver.switchTo().window(parentwindow);
   Thread.sleep(2000);
  // Actions action= new Actions((WebDriver) driver);
	//action.moveToElement((WebElement) By.xpath("//span[@class='cart-label']))[1]")).perform();
	
   
   driver.findElement(By.xpath("//input[@class='search-box-text ui-autocomplete-input']")).sendKeys("mobiles");
  // driver.findElement(By.xpath(parentwindow));
	Thread.sleep(1000);
	driver.close();
   
   
  
   
   }
}
