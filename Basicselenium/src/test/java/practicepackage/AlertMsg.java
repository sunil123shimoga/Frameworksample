package practicepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertMsg {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
    WebDriver driver=new ChromeDriver();
    driver.get("https://demowebshop.tricentis.com/");
    Thread.sleep(2000);
    //click on search button without entering text in search text field.
    driver.findElement(By.xpath("//input[@class='button-1 search-box-button']")).click();
    //handle the alert.
    org.openqa.selenium.Alert ale =driver.switchTo().alert();
     ale.accept();
     System.out.println("alert was handled");
     driver.findElement(By.id("small-searchterms")).sendKeys("alert handled");
	}
   
}
