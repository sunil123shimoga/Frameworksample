package practice.homepagetest;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageSampleTest {
	@Test
	public void homepagetest(Method mtd) {
		System.out.println(mtd.getName() + "Test Start");
		System.out.println("step-1");
		System.out.println("step-2");
		Assert.assertEquals("Home", "Home");
		
		// forfail
		//Assert.assertEquals("Home", "Home-Page");

		System.out.println("step-3");
		Assert.assertEquals("Home-CRM", "Home-CRM");
		System.out.println("step-4");
		System.out.println(mtd.getName() + "Test End");
	}

	@Test
	public void verifyLogohomepagetest(Method mtd) {
		System.out.println(mtd.getName() + "Test Start");
		System.out.println("step-1");
		System.out.println("step-2");
		Assert.assertTrue(true);
		System.out.println("step-3");
		System.out.println("step-4");
		System.out.println(mtd.getName() + "Test End");
	}
}
