package packageOrgnaziation_Vtiger_Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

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

public class OrgwithOpprtunities {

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
			Row row = sh.getRow(5);
			//String contacts =row.getCell(2).toString()+randomint;
			String Lastname =row.getCell(3).toString();
			
			Row rows = sh.getRow(7);
            String Opportunity_Name =rows.getCell(3).toString();
            Row row1 = sh.getRow(9);
			String Description =row1.getCell(4).toString();
			//String Related_To =row1.getCell(5).toString();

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
			driver.findElement(By.linkText("Contacts")).click();
			driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif'][1]")).click();
			driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(Lastname);
            driver.findElement(By.xpath("//input[@class='crmButton small save']")).click();
			driver.findElement(By.linkText("Opportunities")).click();
			//clicking on plus button
			driver.findElement(By.xpath("//img[@alt='Create Opportunity...']")).click();
			//feeding in oppertunity name
			driver.findElement(By.xpath("//input[@class='detailedViewTextBox']")).sendKeys(Opportunity_Name);
			//filling in description
			driver.findElement(By.xpath("//textarea[@class='detailedViewTextBox']")).sendKeys(Description);
				//clicking on save
			//driver.findElement(By.xpath("//input[@class='crmbutton small save'][2]")).click();
			
			//working on drop down

			WebElement wbsele =	driver.findElement(By.name("related_to_type"));
			Select sell =new Select(wbsele);
			sell.selectByVisibleText("Contacts");
			driver.findElement(By.xpath("//img[@title='Select'][1]")).click();
			
			//switch to child window
			Set<String> child=driver.getWindowHandles();
			Iterator<String> iter= child.iterator();
			while(iter.hasNext()) {
				String windowID= iter.next();
				driver.switchTo().window(windowID);
				 
				String actual = driver.getCurrentUrl();
				if(actual.contains("module=Contacts&")) {
					break;			
				   }
				   }
			
			driver.findElement(By.xpath("//input[@name='search_text']")).sendKeys(Lastname);
			Thread.sleep(2000);
			driver.findElement(By.name("search")).click();
			driver.findElement(By.id("3")).click();
			driver.findElement(By.xpath("//a[text()='"+ Lastname +"']")).click();
			//switch to parent window
			Set<String> parent=driver.getWindowHandles();
			Iterator<String> iterparent= child.iterator();
			while(iter.hasNext()) {
				String windowID= iterparent.next();
				driver.switchTo().window(windowID);
				 
				String actual = driver.getCurrentUrl();
				if(actual.contains("module=Contacts&")) {
					break;			
				}}
			driver.close();
	}}
