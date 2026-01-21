package practice_test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com_cast.crm.basetest.Base_Class;

@Listeners 
public class Invoice_test extends Base_Class {
	@Test
	public void create_Invoicetest() {
		System.out.println("execute create invoce");
		String actTitle =driver.getTitle();
		Assert.assertEquals(actTitle, "Login");
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");

	}
	@Test
	public void create_InvoiceWithContacttest() {
		System.out.println("execute create InvoiceWithContacttest");
		
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
}
	}
