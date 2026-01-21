package practice_testNG;

import org.testng.annotations.Test;

public class ContactTest {
	@Test
	public void createContactTest() {
		System.out.println("execute create_ContactTest with --->HDFC");
	}
	@Test
	public void modifyContactTest() {
		System.out.println("execute Query insert contact in DB --->ICICI");
		System.out.println("execute modifyContactTest with --->ICICI=>ICICI_1");
}
	@Test
	public void deleteContactTest() {
		System.out.println("execute Query insert contact in DB ==>UPI");
		System.out.println("execute deleteContactTest UPI");
}
}
