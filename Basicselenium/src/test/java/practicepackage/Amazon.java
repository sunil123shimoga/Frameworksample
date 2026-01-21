package practicepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;

class Amazon {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.navigate().to("https://www.Amazon.com/");
driver.findElement(By.xpath("//button[@ type ='submit']")).click();

driver.findElement(By.xpath("//input[@type='text']")).sendKeys("apple 17 pro max");
driver.findElement(By.xpath("//input[@type='submit']")).submit();

//Thread.sleep(2000);

//WebElement searchtextfield = driver.findElement(By.id("twotabsearchtextbox"));

Actions action= new Actions(driver);
//action.moveToElement(searchtextfield).click().sendKeys("apple 17 pro max").perform();
action.scrollByAmount(0,1500).perform();
}}
