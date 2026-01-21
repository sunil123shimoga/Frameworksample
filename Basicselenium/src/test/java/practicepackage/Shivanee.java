package practicepackage;

public class Shivanee {

	public static void main(String[] args) {
		import java.io.FileInputStream;
		import java.util.Properties;
		import java.util.Random;
		import java.util.concurrent.TimeUnit;

		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.edge.EdgeDriver;
		import org.openqa.selenium.firefox.FirefoxDriver;
		import org.openqa.selenium.interactions.Actions;

		
				
				FileInputStream fis = new FileInputStream("‪‪C:\\Users\\HP\\Desktop\\commondata.Properties");

				Properties pObj = new Properties();
				pObj.load(fis);
				

				String BROWSER = pObj.getProperty("browser");
				String URL= pObj.getProperty("URL");
				String USERNAME = pObj.getProperty("username");
				String PASSWORD = pObj.getProperty("password");
				
				//generate random number
						Random random = new Random();
						int RandomInt = random.nextInt(1000);
								
				
			
				//Scanner s = new Scanner (‪System.in‬);
			//	System.out.println("enter the Browser");
			//	String browser = s.next();
				
						
				WebDriver driver = null;
				
				if (BROWSER.equals("chrome")) {
					driver = new ChromeDriver ();
		}else if(BROWSER.equals("firefox")) {
				driver = new FirefoxDriver ();
		}else if(BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}else {
			driver = new ChromeDriver();
			
			//driver = new ChromeDriver();
			
			// Step 1 : login to app
			driver.manage().timeouts().implicitlyWait(20 , TimeUnit.SECONDS);
			driver.get(URL);
		}
						driver.findElement(‪By.name‬("user_name")).sendKeys(USERNAME);
						
						driver.findElement(‪By.name‬("user_password")).sendKeys(PASSWORD);
						
						driver.findElement(‪By.id‬("submitButton")).click();
						driver.quit();
						
						//Step 2 : navigate to Organization module
						driver.findElement(By.linkText("Organizations")).click();
						
						//Step 3 : click on organization button
						driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
						
						//Step 4 : enter all the details & create new Organization
						driver.findElement(‪By.name‬("accountname")).sendKeys("facebook1");
						driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
						
						//step 5 : logout
						Actions act = new Actions(driver);
								act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
						driver.findElement(By.linkText("Sign Out")).click();

			


		}
		}

	}

}
