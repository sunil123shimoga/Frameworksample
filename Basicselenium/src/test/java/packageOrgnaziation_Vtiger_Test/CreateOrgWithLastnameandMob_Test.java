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
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrgWithLastnameandMob_Test {

	public static void main(String[] args) throws IOException, InterruptedException {

		// common data from the properties
		FileInputStream fis = new FileInputStream("C:\\Users\\Sunil\\Documents\\Data\\common111.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String Browser = pobj.getProperty("browser");
		String Url = pobj.getProperty("url");
		String Username = pobj.getProperty("username");
		String Password = pobj.getProperty("password");

		Random random = new Random();
		int nextInt = random.nextInt(1000);
		// Read the test Script data from the xcell

		FileInputStream file = new FileInputStream("C:\\Users\\Sunil\\Desktop\\OrgCont.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		Sheet sheet = wb.getSheet("Sheet1");
		Row row = sheet.getRow(3);
		String orgname = row.getCell(2).toString() + nextInt;
		String MobNum = row.getCell(4).toString();
		String Firstname = row.getCell(5).toString();
		String lastname = row.getCell(6).toString();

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
//			

		// navigate to the contact page
		driver.findElement(By.cssSelector("a[href=\"index.php?module=Contacts&action=index\"]")).click();
		// click on the add contact button
		driver.findElement(By.cssSelector("img[src=\"themes/softed/images/btnL3Add.gif\"]")).click();
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys(Firstname);
		driver.findElement(By.cssSelector("input[name=\"lastname\"]")).sendKeys(lastname);
		driver.findElement(By.cssSelector("input[id=\"mobile\"]")).sendKeys(MobNum);
		driver.findElement(By.xpath("(//input[@title=\"Save [Alt+S]\"])[2]")).click();
		System.out.println("execution done");
		
		Thread.sleep(3000);

		 driver.close();

	}

}
