package practicepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Case1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("http://automationexercise.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[@href=\"/login\"]")).click();
Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Sunil_subramanya");
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("sub@27.com");
		driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("mejan@27");
	WebElement ele = driver.findElement(By.xpath("//select[@data-qa='days']"));
		Select s=new Select(ele);
		s.selectByIndex(27);
		WebElement ele1 = driver.findElement(By.id("months"));
		Select s1= new Select(ele1);
		s1.selectByIndex(1);
	
		WebElement ele2 = driver.findElement(By.id("years"));
		Select s2= new Select(ele2);
		s2.selectByVisibleText("1998");
		

		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		
/*WebElement el4 = driver.findElement(By.xpath("//input[@id='first_name']"));
Actions act = new Actions(driver);
act.scrollToElement(el4).perform();*/

driver.findElement(By.xpath("//input[@id='first_name'] ")).sendKeys("Sunil");
driver.findElement(By.xpath("//input[@data-qa='last_name']")).sendKeys("subramanya");
driver.findElement(By.xpath("//input[@data-qa='company']")).sendKeys("OneSun");
					//input[@data-qa='company']
driver.findElement(By.xpath("//input[@data-qa='address']")).sendKeys("Shimoga, 3rd cross, bh road near catholic church");
driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Bengaluru, 3rd cross, MG road near KINGFISHER TOWER");
driver.findElement(By.xpath("//input[@data-qa='state']")).sendKeys("karnataka");
driver.findElement(By.xpath("//input[@data-qa='city']")).sendKeys("Shimoga");
driver.findElement(By.xpath("//input[@data-qa='zipcode']")).sendKeys("552047");
driver.findElement(By.xpath("//input[@data-qa='mobile_number']")).sendKeys("8310218826");






								//input[@data-qa='address']
//										input[@data-qa='address2']
//												//input[@data-qa='state']
												//input[@data-qa='city']
												//input[@data-qa='zipcode']
												//input[@data-qa='mobile_number']
	//driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();
//button[@data-qa='create-account']
driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();


	}

}
//input[@data-qa="signup-email"]
//button[@data-qa="signup-button"]