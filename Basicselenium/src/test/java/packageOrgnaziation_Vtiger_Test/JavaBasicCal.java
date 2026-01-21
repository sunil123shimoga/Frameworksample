package packageOrgnaziation_Vtiger_Test;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class JavaBasicCal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date dateobj =new Date();
		System.out.println(dateobj.toString());
		 
		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		String actDate = sim.format(dateobj);
		Calendar cal =sim.getCalendar();
		cal.add(Calendar. DAY_OF_MONTH,3);
		String daterequires = sim.format(cal.getTime());
		System.out.println(daterequires);

		System.out.println(actDate);

	}

}
