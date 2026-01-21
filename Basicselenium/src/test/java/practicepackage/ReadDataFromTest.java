package practicepackage;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromTest {

	public static void main(String[] args) throws Throwable, IOException, ParseException {
		
		//step1: parse json physical file in to java object using Jsonparse class
    JSONParser parser = new JSONParser();
    //parse covert one object in to another object physical json file into java json file.
   Object obj= parser.parse(new FileReader("‪‪C:\\Users\\Sunil\\Desktop\\sjava\\yappaaa‪"));
    // convert json physical object into java object.
   //json is exactly like hash map key always should be string. value can be any thing.
   
   //step2:java object into json object (downcasting) in json we have method get. by using this we can get json file.(key)
   JSONObject map = (JSONObject)obj;
  System.out.println( map.get("url"));
  System.out.println( map.get("browser"));

  System.out.println( map.get("username"));

  System.out.println( map.get("password"));

	}
}
 