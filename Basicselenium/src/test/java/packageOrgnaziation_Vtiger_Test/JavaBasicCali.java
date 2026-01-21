package packageOrgnaziation_Vtiger_Test;

import java.text.SimpleDateFormat;
import java.util.Date;

public class JavaBasicCali {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date dateobj =new Date();
		System.out.println(dateobj.toString());
		 
		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		String actDate = sim.format(dateobj);
		System.out.println(actDate);

	}

}
