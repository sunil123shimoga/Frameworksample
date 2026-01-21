package com.cast.crm.objectrepositoryUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;



public class RewritingCreateOrganisationUsingPom {

	public static void main(String[] args) throws Throwable {
 
		//Create object
		FileUtility flib =new FileUtility();
		ExcelUtility elib =new ExcelUtility();
		WebDriverUtility wlib =new WebDriverUtility();
		JavaUtility jlib=new JavaUtility();
		
		  String BROWSER = flib.getdatafrompropertiesFile("browser");
		  String URL = flib.getdatafrompropertiesFile("url");
		  String USERNAME = flib.getdatafrompropertiesFile("username");
		  String PASSWORD = flib.getdatafrompropertiesFile("password");
	
	String OrgName=elib.getDataFromExcel("Org", 1, 2)+jlib.getRandomNumber();
	WebDriver driver = null;
	if (BROWSER.equals("chrome")) {
		driver = new ChromeDriver();
	} else if (BROWSER.equals("firefox")) {
		driver = new FirefoxDriver();
	
	}
	// login
	driver.get(URL);
    driver.manage().window().maximize();
   // wlib.waitForpagetoLoad(driver);
    
    Loginpage lp= PageFactory.initElements(driver, Loginpage.class);
    lp.loginToapp(URL, USERNAME, PASSWORD);
    //step 2 navigate to Organization module
    driver.findElement(By.linkText("Organizations")).click();
     //step3 click on "create Organizations" button
    driver.findElement(By.xpath("//img[contains(@title,'Create Organization...')]")).click();
    //enter all the details and create new organization
    driver.findElement(By.name("accountname")).sendKeys(OrgName);
    driver.findElement(By.name("ship_street")).sendKeys("malleshwaram5");
    driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
     
    // verify Header OrgName info Expected Result
    Thread.sleep(5000);
    String actorgName = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
    if(actorgName.equals(OrgName)) {
    	  System.out.println(OrgName+"is created ==Pass");
      }
      else { 
    	  System.out.println(OrgName+"is not created ==Fail");
      }
      driver.close();
      }
    }
    



