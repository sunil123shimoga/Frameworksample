package packageOrgnaziation_Vtiger_Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Orgwithcalaender {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fis= new FileInputStream("C:\\Users\\Sunil\\Documents\\Data\\common111.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		  String Browser = pobj.getProperty("browser");
		  String Url = pobj.getProperty("url");
		  String Username = pobj.getProperty("username");
		  String Password = pobj.getProperty("password");
			
		  //generate the data random number
		  Random random = new Random();
		  int randomint= random.nextInt(1000);
		  
			// read testscript data from excel file
			FileInputStream fis1= new FileInputStream("C:\\Users\\Sunil\\Desktop\\Org.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
			Sheet sh = wb.getSheet("Org");
			Row row = sh.getRow(11);
	          String Event_Name = row.getCell(3).toString();
	          String Description = row.getCell(4).toString();
	          String location = row.getCell(5).toString();
	          String Search = row.getCell(6).toString();

	           wb.close();

			
			// step1. login to the application
						WebDriver driver = null;
						if (Browser.equals("chrome")) {
							driver = new ChromeDriver();
						} else if (Browser.equals("firefox")) {
							driver = new FirefoxDriver();
						} else {
							driver = new ChromeDriver();
						}
						// 1.login to application
						driver.manage().window().maximize();
						driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
						driver.get(Url);
						
						driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(Username);
						driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(Password);
						driver.findElement(By.xpath("//input[@id='submitButton']")).click();

						//2. navigate to organistion module
						driver.findElement(By.linkText("Calendar")).click();
						driver.findElement(By.linkText("27")).click();
						driver.findElement(By.xpath("//td[@class='calAddButton']")).click();
						Thread.sleep(2000);
						
						
						driver.findElement(By.id("addmeeting")).click();
			            driver.findElement(By.xpath("//input[@name='subject']")).sendKeys(Event_Name);
			            driver.findElement(By.xpath("//input[@type='checkbox']")).click();

			            driver.findElement(By.xpath("//textarea[@name='description']")).sendKeys(Description);
			            driver.findElement(By.xpath("//input[@name='location']")).sendKeys(location);
			            Thread.sleep(1000);
		           		driver.findElement(By.id("jscal_trigger_date_start")).click();

		           		
		                  		
		           		driver.findElement(By.id("jscal_field_date_start")).clear();
		           	//	driver.findElement(By.id("jscal_field_date_start")).sendKeys("2025-12-28");
		           		 
		           		
		           		//driver.findElement(By.xpath("//img[@id='jscal_trigger_date_start']")).click();
		           		
		           		
		           	
		           		Thread.sleep(1000);

		           		Date obj = new Date();
		           		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		           		String actdate =sim.format(obj);
		           		Calendar cal =sim.getCalendar();
		           		cal.add(Calendar.DAY_OF_MONTH,+1);
		           		String daterequires =sim.format(cal.getTime());
		           		System.out.println(daterequires);
		           		driver.findElement(By.id("jscal_field_date_start")).sendKeys(daterequires);
//		           		driver.findElement(By.id("jscal_field_date_start")).click();
				      		
							//clicking on notification
			           		driver.findElement(By.name("sendnotification")).click();
			           		driver.findElement(By.id("jscal_field_due_date")).clear();
							

//		           		
		           	WebElement	datesss=driver.findElement(By.id("jscal_field_due_date"));
		           		SimpleDateFormat sim1=new SimpleDateFormat("yyyy-MM-dd");
		           		sim1.format(obj);
		           		//Calendar cal =sim.getCalendar();
		           		cal.add(Calendar.DAY_OF_MONTH,+1);
		           		//String daterequires =sim.format(cal.getTime());
		           		System.out.println(daterequires);
		           		JavascriptExecutor js=(JavascriptExecutor)driver;
		           		js.executeScript("arguments[0].value='';", driver.findElement(By.xpath("//input[@name='due_date']")));
		           		js.executeScript("arguments[0].value='"+daterequires+"';", driver.findElement(By.xpath("//input[@name='due_date']")));
		           		driver.findElement(By.id("jscal_field_due_date")).sendKeys(daterequires);
		           		driver.findElement(By.id("jscal_field_due_date")).clear();
		           		Thread.sleep(2000);
		           		driver.findElement(By.id("jscal_field_due_date")).sendKeys("2025-12-31");


		           						
//		           		//driver.findElement(By.className("day weekend")).click();
		           		Thread.sleep(1000);
			            driver.findElement(By.xpath("//input[@alt='Save [Alt+S]']")).click();
		           		//sesrch
			            driver.findElement(By.xpath("//input[@class='searchBox']")).sendKeys(Search);
			            driver.findElement(By.xpath("//input[@class='searchBtn']")).click();

			            JavascriptExecutor js1 = (JavascriptExecutor) driver;
			            js1.executeScript("window.scrollBy(0,500)");

	}

	
		
	}


