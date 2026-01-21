package practice_test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com_cast.crm.basetest.Base_Class;

public class SimTest extends Base_Class {
	@Test(retryAnalyzer= com.comcast.com.listenerutility.RetryListenerImp.class)
	public void activateSim() {
		System.out.println("execute createInvoiceTest");
		Assert.assertEquals("","Login");
		System.out.println("Step-1");
		System.out.println("Step-2");
		System.out.println("Step-3");

	}

}
