package practice_testNG;

import org.testng.annotations.Test;

public class OrderTest {
 @Test(invocationCount = 10)
 public void createOrderTest() {
	 System.out.println("execute createOrderTest==>123");
 }
 @Test(dependsOnMethods = "createOrderTest")
 public void billingAnOrderTest() {
	 System.out.println("execute billing an orderTest==>123");
}
}
