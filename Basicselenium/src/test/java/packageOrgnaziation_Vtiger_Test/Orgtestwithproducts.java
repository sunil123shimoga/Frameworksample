package packageOrgnaziation_Vtiger_Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Orgtestwithproducts {

	public static void main(String[] args) throws IOException {
		FileInputStream fis= new FileInputStream("C:\\Users\\Sunil\\Documents\\Data\\common111.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		  String Browser = pobj.getProperty("browser");
		  String Url = pobj.getProperty("url");
		  String Username = pobj.getProperty("username");
		  String Password = pobj.getProperty("password");

		  //generate the data random number
		  Random random = new Random();
		  int randomint= random.nextInt(3000);
		  
	      /* // read testscript data from excel file
			FileInputStream fis1= new FileInputStream("C:\\Users\\Sunil\\Desktop\\Org.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
			Sheet sh = wb.getSheet("Org");
			Row row = sh.getRow(7);
			//String orgname =row.getCell(2).toString()+randomint;
			String Manufacturer =row.getCell(7).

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
			
			//2. navigate to product module
			driver.findElement(By.linkText("Products")).click();
			
			//click on chek box
			driver.findElement(By.xpath("//input[@id='4308']")).click();
			
			driver.findElement(By.xpath("//input[@value='Mass Edit'][1]")).click();
			driver.findElement(By.xpath("//input[@id='productname_mass_edit_check']")).click();
			driver.findElement(By.xpath("//input[@name='productname']")).sendKeys("Hand bag");
			driver.findElement(By.xpath("//input[@name='manufacturer_mass_edit_check']")).click();
			
			WebElement wbsele =	driver.findElement(By.name("manufacturer"));
			Select sell =new Select(wbsele);
			sell.selectByVisibleText("MetBeat Corp");

*/
		// Read data from Excel
		  FileInputStream fis1 = new FileInputStream("C:\\Users\\Sunil\\Desktop\\Org.xlsx");
		  Workbook wb = WorkbookFactory.create(fis1);
		  Sheet sh = wb.getSheet("Org");
		  Row row = sh.getRow(7);
          String manufacturer = row.getCell(5).toString();
		  String Search = row.getCell(6).toString();
           wb.close();

		  // Launch browser
		  WebDriver driver;
		  if (Browser.equalsIgnoreCase("chrome")) {
		      driver = new ChromeDriver();
		  } else if (Browser.equalsIgnoreCase("firefox")) {
		      driver = new FirefoxDriver();
		  } else {
		      driver = new ChromeDriver();
		  }

		  // Login
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get(Url);

		  driver.findElement(By.name("user_name")).sendKeys(Username);
		  driver.findElement(By.name("user_password")).sendKeys(Password);
		  driver.findElement(By.id("submitButton")).click();

		  // Navigate to Products
		  driver.findElement(By.linkText("Products")).click();

		  // Select product & mass edit
		  driver.findElement(By.id("4308")).click();
		  driver.findElement(By.xpath("//input[@value='Mass Edit']")).click();

		  driver.findElement(By.id("productname_mass_edit_check")).click();
		  driver.findElement(By.name("productname")).sendKeys("Hand bag");

		  driver.findElement(By.id("manufacturer_mass_edit_check")).click();
		  Select sel = new Select(driver.findElement(By.name("manufacturer")));
		  sel.selectByVisibleText(manufacturer);

		  driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		  // search text fild
		  driver.findElement(By.xpath("//input[@class='txtBox']")).sendKeys(Search);
		  //click on search button 
		  driver.findElement(By.xpath("//input[@type='button'][1]")).click();
		
	}

}
