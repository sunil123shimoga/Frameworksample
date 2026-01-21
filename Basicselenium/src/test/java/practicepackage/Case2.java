package practicepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Case2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("http://automationexercise.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//i[@class='fa fa-envelope']")).click();
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("suniee");
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("sunny40now@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='subject']")).sendKeys("product_is_broken");
		//driver.findElement(By.xpath(""));
		//driver.findElement(By.xpath(""));
	}

}
