package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class FileUtility {
	
	public String getdatafrompropertiesFile(String key) throws Throwable   {
		   
		 FileInputStream fis = new FileInputStream("./ConFigApDta/common.properties");
		 
		 Properties pobj =new Properties();
		 pobj.load(fis);
		 String data =pobj.getProperty(key);
		
		return data;
	 }

}
