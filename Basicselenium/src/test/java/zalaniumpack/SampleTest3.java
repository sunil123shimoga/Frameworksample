package zalaniumpack;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class SampleTest3 {
	@Test
	public void sampleTest1() throws InterruptedException, MalformedURLException {
		URL ipAdd=new URL ("http://49.249.28.218:8888");
		ChromeOptions option = new ChromeOptions();
		WebDriver driver = new RemoteWebDriver(ipAdd,option);
		Thread.sleep(10000);
		driver.get ("http://google.com");
   System.out.println(driver.getTitle());
   Thread.sleep(10000);
   driver.close();
	}
	@Test
	public void sampleTest2() throws InterruptedException, MalformedURLException {
		URL ipAdd=new URL ("http://49.249.28.218:8888");
		ChromeOptions option = new ChromeOptions();
		WebDriver driver = new RemoteWebDriver(ipAdd,option);
		Thread.sleep(10000);
		driver.get ("http://facebook.com");
   System.out.println(driver.getTitle());
   Thread.sleep(10000);
   driver.close();
	}
	@Test
	public void sampleTest3() throws InterruptedException, MalformedURLException {
		URL ipAdd=new URL ("http://49.249.28.218:8888");
		ChromeOptions option = new ChromeOptions();
		WebDriver driver = new RemoteWebDriver(ipAdd,option);
		Thread.sleep(10000);
		driver.get ("http://youtube.com");
   System.out.println(driver.getTitle());
   Thread.sleep(10000);
   driver.close();
	}

}
