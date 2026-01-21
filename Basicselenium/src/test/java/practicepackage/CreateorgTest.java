package practicepackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateorgTest {

	public static void main(String[] args) throws Throwable   {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Sunil\\Desktop\\cmndtt.properties");

				
				Properties pobj = new Properties();
				pobj.load(fis);
				
				//String BROWSER = pobj.getProperty("browser");
				String URL = pobj.getProperty("url");
				String USERNAME = pobj.getProperty("username");
				String PASSWORD = pobj.getProperty("password");
				//System.out.println(BROWSER);
				System.out.println(URL);
				System.out.println(USERNAME);
				System.out.println(PASSWORD);

			Scanner s = new	Scanner("System.in");
			System.out.println("BROWSER");
			String browser= s.next();
			
			System.out.println("browsers");
			

		 WebDriver driver =new ChromeDriver();
		 driver.get(URL);
		 Thread.sleep(2000);
		 
		 
	     driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	     driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	     driver.findElement(By.id("submitButton")).click();
	     
	     driver.findElement(By.linkText("organization_model")).click();
	     
	     driver.quit();
	     



	}

}

