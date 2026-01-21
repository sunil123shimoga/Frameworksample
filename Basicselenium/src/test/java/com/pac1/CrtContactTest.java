package com.pac1;

import org.openqa.selenium.By;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.Crm.generic.baseutility.Baseclass;
import com.cast.crm.objectrepositoryUtility.Contactpage;
import com.cast.crm.objectrepositoryUtility.CreatingNewContactPage;
import com.cast.crm.objectrepositoryUtility.Homepage;

public class CrtContactTest extends Baseclass {
	@Test
	public void createcontactTest()throws Throwable{
		
		//read test script datafromExcel file
		String LastName= elib.getDataFromExcel("contact", 1, 2)+ jlib.getRandomNumber();
		
		//step 2 navigate to contact module
		Homepage hp =new Homepage(driver);
		hp.getContactlnk().click();
		
		//step 3 click on "create contact" Button
		Contactpage cp =new Contactpage(driver);
		cp.getCreateNewcontactBtn().click();
		
		//step 4 enter all the details and create new Contact
		CreatingNewContactPage ccp = new CreatingNewContactPage(driver);
		 ccp.createContact(LastName);
		   
		 //verify header phone number info expected result
		 String actLastName =driver.findElement(By.id("//input[@name='lastname']")).getText();
				 if (actLastName.equals(LastName)) {
					 System.out.println("LastName + information is verified == pass");
					 }else {
					 System.out.println("LastName + information is notverified == fail");
				 }
	}
	@Test
	public void createcontactWithsupportDateTest()throws Throwable{
			//		//read test script datafromExcel file
      String LastName= elib.getDataFromExcel("contact", 4, 2)+ jlib.getRandomNumber();
     
    //step 2 navigate to contact module
    		Homepage hp =new Homepage(driver);
    		hp.getContactlnk().click();
    		
    		//step 3 click on "create contact" Button
    		Contactpage cp =new Contactpage(driver);
    		cp.getCreateNewcontactBtn().click();
    		
    		//step 4 enter all the details and create new Contact
    		String endDate = jlib.getSystemDateYYYYMMDD();
    		String startDate = jlib.getRequiredDateYYYDDMM(30);
    		CreatingNewContactPage ccp = new CreatingNewContactPage(driver);
    		 ccp.
    		 
    		 //verify header phone Number info Expected Result.
    		  String actstartDate = driver.findElement(By.xpath("//input[@name='support_start_date']")).getText();
    				  if (actstartDate.equals(startDate)) {
    					  System.out.println("startDate + information is verifed==pass");
    				  }else {
    						 System.out.println("endDate + information is notverified == fail");
    				  }
	}


}
