import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import file.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class Dynamictest {
	
	@Test(dataProvider="dataneedtopass")
	public void addbook(String isbn ,String asilevalue  )
	{
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String resp=given().header("Content-Type","application/json")
		.body(payload.AddBookpayload(isbn,asilevalue))
		.when().post("/Library/Addbook.php")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println(resp);
		
		JsonPath js = new JsonPath(resp);
		String BookID= js.get("ID");
		System.out.println(BookID);
		
	}
	
	@DataProvider(name="dataneedtopass")
	
	public Object[][] Bookdata()
	{
		return new Object[][]  {{"akke","11242"},{"sadlh","2666"},{"bnte","754353"}};
		
	}
	
	

}
