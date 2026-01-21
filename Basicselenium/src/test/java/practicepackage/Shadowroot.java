package practicepackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shadowroot {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("chrome://settings/");
		SearchContext shadowRoot1 = driver.findElement(By.xpath("//body/settings-ui")).getShadowRoot();
		SearchContext shadowRoot2 = shadowRoot1.findElement(By.cssSelector("cr-toolbar[id=\"toolbar\"]")).getShadowRoot();
		SearchContext shadowRoot3 = shadowRoot2.findElement(By.cssSelector("cr-toolbar-search-field[id=\"search\"]")).getShadowRoot();
		shadowRoot3.findElement(By.cssSelector("input[id=\"searchInput\"]")).sendKeys("he");
		Thread.sleep(2000);
		driver.close();
	}

}
