package practicepackage.screenshots;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromXlTest {
	public static void main(String[] args) throws Exception {

	    System.out.println("hi");

	    FileInputStream fis =
	            new FileInputStream("C:/Users/Sunil/Desktop/New Microsoft Excel Worksheet (2).xlsx");

	    Workbook wb = WorkbookFactory.create(fis);

	    Sheet sh = wb.getSheet("Org");
	    if (sh == null) {
	        System.out.println("Sheet 'Org' not found");
	        return;
	    }

	    Row row = sh.getRow(1);
	    if (row == null) {
	        System.out.println("Row 1 not found");
	        return;
	    }

	    Cell cell = row.getCell(0);
	    if (cell == null) {
	        System.out.println("Cell A2 is empty");
	        return;
	    }

	    DataFormatter df = new DataFormatter();
	    System.out.println(df.formatCellValue(cell));

	    wb.close();
	    fis.close();
	}

	    
	}
	}