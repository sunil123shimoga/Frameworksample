package com.comcast.crm.ContactTest;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.cast.crm.objectrepositoryUtility.Contactpage;
import com.cast.crm.objectrepositoryUtility.CreatingNewContactPage;
import com.cast.crm.objectrepositoryUtility.CreatingNewOrganizationPage;
import com.cast.crm.objectrepositoryUtility.Homepage;
import com.cast.crm.objectrepositoryUtility.OrganizationsPage;

import com_cast.crm.basetest.Base_Class;

public class CreateContactTest extends Base_Class  {
	@Test

	public void createContactTest() throws Throwable {

		// read testScript data from Excel file
		String LastName = elib.getDataFromExcel("Contacts", 1, 2) + jlib.getRandomNumber();

		// step 2 navigate to contactmodule
		Homepage hp = new Homepage(driver);
		//Thread.sleep(2000);
	    hp.getContactlnk().click();
	//driver.findElement(By.xpath("//a[contains(text(),'Contacts')]")).click();

		// step3 click on "create contact" button
		Contactpage cp = new Contactpage(driver);
		cp.getCreateNewcontactBtn().click();

		// step4 enter all the details and create new contact
		CreatingNewContactPage ccp = new CreatingNewContactPage(driver);
		ccp.createContactwithOrg(LastName);

		// verify header phone Number info Expected Result
		String actLastName = driver.findElement(null).getText();
		if (actLastName.equals(LastName)) {
			System.out.println(LastName + "info is verified== pass");
		} else {
			System.out.println(LastName + "info is not verified== fail");
		}

	}

	@Test
	public void createcontactWithsupportDateTest() throws Throwable {
		// //read test script datafromExcel file
		String LastName = elib.getDataFromExcel("Contacts", 4, 2) + jlib.getRandomNumber();

		// step 2 navigate to contact module
		Homepage hp = new Homepage(driver);
		hp.getContactlnk().click();

		// step 3 click on "create contact" Button
		Contactpage cp = new Contactpage(driver);
		cp.getCreateNewcontactBtn().click();

		// step 4 enter all the details and create new Contact
		String endDate = jlib.getSystemDateYYYYMMDD();
		String startDate = jlib.getRequiredDateYYYDDMM(30);
		CreatingNewContactPage ccp = new CreatingNewContactPage(driver);
		ccp.createContact(LastName, startDate, endDate);

		// verify header phone Number info Expected Result.
		String actstartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if (actstartDate.equals(startDate)) {
			System.out.println(startDate + "information is verifed==pass");
		} else {
			System.out.println(endDate + "information is notverified == fail");
		}
	}

	@Test
	public void createcontactWithsupportOrgTest() throws Throwable {
		// read testsCRIPT DATA FROM EXCEL FILE
		String orgName = elib.getDataFromExcel("Contacts", 7, 2) + jlib.getRandomNumber();
		String contactLastName = elib.getDataFromExcel("Contact", 7, 3) + jlib.getRandomNumber();

		// step2 navigate to Organization module
		Homepage hp = new Homepage(driver);
		hp.getOrgLnk().click();

		// step3 click on "create organization" button
		OrganizationsPage cnp = new OrganizationsPage(driver);
		cnp.getCreateNeworgBtn().click();

		// step 4 enter all the details and the create new Organization
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createorg(orgName);

		// verify Header orgName info EXpected Result
		String actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if (actOrgName.trim().equals(orgName)) {
			System.out.println(actOrgName + "information is verifed==pass");
		} else {
			System.out.println(actOrgName + "information is notverified == fail");
		}
	}
}
