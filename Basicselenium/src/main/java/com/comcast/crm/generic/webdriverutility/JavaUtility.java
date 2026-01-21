package com.comcast.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

		public int getRandomNumber() {
			Random random=new Random();
		  int  ranDomNumber=random.nextInt(5000);
		   return ranDomNumber;
		 }
		public String getSystemDateYYYYMMDD() {	
			
			Date dateObj=new Date();
			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
			String date=sdf.format(dateObj);
			return date;
		}
		public String getRequiredDateYYYDDMM(int days) {
			SimpleDateFormat sim1=new SimpleDateFormat("yyyy-MM-dd");
		    
		    Calendar cal= sim1.getCalendar();
		    cal.add(Calendar.DAY_OF_MONTH,days);
		  String reqDate = sim1.format(cal.getTime());
		    return reqDate;
		}
	

	}


