package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	 public String getDataFromExcel(String sheetname, int rowNum, int celNum) throws EncryptedDocumentException, IOException {
 
		 FileInputStream fis = new FileInputStream("./TestDta/Org.xlsx");
         Workbook wb = WorkbookFactory.create(fis);
         String data= wb.getSheet(sheetname).getRow(rowNum).getCell(celNum).getStringCellValue();
    	 wb.close();
         return data ;
}
	 public int getRowcount (String sheetname) throws Throwable, IOException {
	 FileInputStream fis = new FileInputStream("./TestDta/Org.xlsx");
     Workbook wb = WorkbookFactory.create(fis);
     int rowNum= wb.getSheet(sheetname).getLastRowNum();
     wb.close();
     return rowNum;
}
	 public void setDataIntoExcel(String sheetname, int rowNum, int celNum,String data) throws EncryptedDocumentException, IOException {
		 FileInputStream fis = new FileInputStream("./TestDta/Org.xlsx");
         Workbook wb = WorkbookFactory.create(fis);
         wb.getSheet(sheetname).getRow(rowNum).createCell(celNum);
         
    	 FileOutputStream fos = new FileOutputStream("./TestDta/Org.xlsx");
    	 wb.write(fos);
    	 wb.close();
		
	 }
}
