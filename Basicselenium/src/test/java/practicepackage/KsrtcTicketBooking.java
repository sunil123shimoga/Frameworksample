package practicepackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class KsrtcTicketBooking {
	public static void main(String[] args){
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.com/");
		driver.findElement(By.xpath("//div[@id='date-box']")).click();
		//driver.findElement(By.xpath("//span [@class='DayTiles__CalendarDaysSpan-sc-14em0t0-1 fxWHuy']")).click();
	}
}
