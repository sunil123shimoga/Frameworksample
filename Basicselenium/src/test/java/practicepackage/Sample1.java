package practicepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.navigate().to("https://www.youtube.com/");
 driver.findElement(By.tagName("input")).sendKeys("hey dinakara");
 Thread.sleep(2000);
 driver.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']")).click();
 Thread.sleep(2000);
// driver.findElement(By.xpath("(//yt-formatted-string[@class='style-scope ytd-video-renderer'])[1]")).click();
// driver.findElement(By.xpath("//input[@aria-label='Hey Dinakara - HD Video Song - Om Movie | Shivarajkumar | Dr Rajkumar | Hamsalekha 4 minutes, 53 seconds']")).click();
 Thread.sleep(2000);
 driver.manage().window().fullscreen();
 

	}
	
}

