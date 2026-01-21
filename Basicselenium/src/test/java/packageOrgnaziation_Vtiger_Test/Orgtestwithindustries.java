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

public class Orgtestwithindustries {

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
		  int randomint= random.nextInt(3000);
		  
			// read testscript data from excel file
			FileInputStream fis1= new FileInputStream("C:\\Users\\Sunil\\Desktop\\Org.xlsx");
			Workbook wb = WorkbookFactory.create(fis1);
			Sheet sh = wb.getSheet("Org");
			Row row = sh.getRow(4);
			String orgname =row.getCell(2).toString()+randomint;//random dataor static so no need to attach it in below line..
			String Industries =row.getCell(3).toString();
			String type =row.getCell(4).toString();
			String address =row.getCell(5).toString();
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
					driver.findElement(By.linkText("Organizations")).click();
					
					//3. click on create orgnisation button
					driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
					
					//4. enter all the details and create new organisation
					driver.findElement(By.name("accountname")).sendKeys(orgname);
			WebElement wbsele =	driver.findElement(By.name("industry"));
					Select sell =new Select(wbsele);
					sell.selectByVisibleText("visibility: visible;\"");
					
					WebElement wbsele2 = driver.findElement(By.name("accounttype"));
					Select sell2 =new Select(wbsele2);
					sell2.selectByVisibleText("td[@class='day selected weekend']");
					
					driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys(address); 
//click on save
					driver.findElement(By.xpath("//input[@title='Save [Alt+S]'] [1]")).click();
							
				
					
//					//verify header msg expected result
//					String headerInfo = driver.findElement(By.xpath("span[@class='dvHeaderText']")).getText();
//					if(headerInfo.contains(orgName)) {
//						System.out.println(orgName + "header verified==PASS");
//					}else {
//						System.out.println(orgName + "header is verified==FAIL"); 
						
					//verify header msg expected result get text() is going to capture the (visible text )*dynamic from html tag
						String headerinfo =driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
						if(headerinfo.contains(orgname)) {
							System.out.println(orgname + "is creat==pass");
						}else {
							System.out.println(orgname + "is not created==Fail");
						}
										
					//verify theindustry and type info
//						String actualIndustry = driver.findElement(By.xpath("//span[@id='dtlview_Industry']")).getAttribute("value");
//						if (actualIndustry.equals(Industries)) {
//						    System.out.println(actualIndustry + " information is verified == PASS");
//						} else {
//						    System.out.println(actualIndustry + " information is not verified == FAIL");
//						}

				
					//5.logout
					driver.close();

	}
	}
	

