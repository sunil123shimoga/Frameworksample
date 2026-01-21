package practice_testNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContact_DD_Test {
	 @Test(dataProvider ="getData")
	 
	 public void CreateContactTest(String firstname,String lastname) {
		 System.out.println("FirstName:"+firstname+",LastName:"+lastname );
	 }
	 @DataProvider
	 public Object[][]getData(){
		 Object[][] objArr=new Object[3][2]; 
		 objArr[0][0] ="Sun";
		 objArr[0][1] ="hr";
		 
		 objArr[1][0] ="Neel";
		 objArr[1][1] ="mgr";
		 
		 objArr[2][0] ="Sun";
		 objArr[2][1] ="tryny";

return objArr;

	 }

}
