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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Orgtestwithphonenmuber {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//read common data from property File
		FileInputStream fp=new FileInputStream("./FileUtility/commondata.properties");
		Properties p= new Properties();
		p.load(fp);
		
		//Generate random number
		Random r= new Random();
		int randomNum=r.nextInt(1000);		
		
		//get the values from property file 
		String browser=p.getProperty("browser");
		String url=p.getProperty("url");
		String username = p.getProperty("username");
		String password=p.getProperty("password");
		WebDriver driver;
		
		//launch browser
		if(browser.equals("chrome"))
		{
			driver=new ChromeDriver();
		
		}
		else if(browser.equals("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(url);
		
		
		String pageTitle=driver.getTitle();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleIs(pageTitle));
		
		//enter the login details
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='user_password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		
		driver.findElement(By.linkText("Organizations")).click();
		
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		
		//read testscript data from excel sheet
		
		FileInputStream fis=new FileInputStream("./DDTExcel/Testdata2.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("org");
		Row row=sh.getRow(7);
		String orgName=row.getCell(2).toString() + randomNum;
		
		
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgName);
		
		Row r7=sh.getRow(7);
		String phonenum=r7.getCell(3).toString();
		//System.out.println(phonenum);
		WebElement phoneNumber=driver.findElement(By.id("phone"));
		phoneNumber.sendKeys(phonenum);
		
		driver.findElement(By.xpath("(//div[@align=\"center\"]/input[@title=\"Save [Alt+S]\"])[2]")).click();
		
		
		String actphonenum=driver.findElement(By.xpath("//span[@id='dtlview_Phone']")).getText();
		if(actphonenum.equals(phonenum))
		{
			  System.out.println("===phone number is verified successfully==="); 
		}
		
		driver.quit();


	}

}
