import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import resources.dataDriven;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class Hashmaplibdatadrivenexcel {
	 	 
	@Test
	public void datadriven() throws IOException
	{
		
		dataDriven NL = new dataDriven();  // Need to give same name(dataDriven) of class file
		ArrayList data =NL.getData("RestAssuredBook","RestAssured");  // Need to give same Name(RestAssuredBook) which pick in XL sheet
		
		
		
		// Need to create HashMap object syntax
		HashMap<String,Object> RL = new HashMap<>(); 
		RL.put("name", data.get(1));
		RL.put("isbn", data.get(2));
		RL.put("aisle", data.get(3));
		RL.put("author", data.get(4));
		
		
//		RL.put("name", "Learn Appium Automation with Java"); // Here one is String and another is Object
//		RL.put("isbn", "bcdm"); 
//		RL.put("aisle", "2627"); 
//		RL.put("author", "John foer");
		
		// If you have nested Json Create another HashMap Object and pass in parent
		
		
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String Resp=given().header("Content-Type","application/json")
		.body(RL)  // Just in body pass "RL" which is declared in HashMap
		.when().post("/Library/Addbook.php")
		.then().assertThat().statusCode(200).extract().response().asString();
		System.out.println(Resp);
		JsonPath nl = new JsonPath(Resp);
		String id=nl.get("ID");
		System.out.println(id);
			
	}

}
