import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import file.payload;

public class Add {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String resp=given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(payload.addPlace()).when().post("/maps/api/place/add/json")// We are calling body by another class file called "payload.addplace"
		.then().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println(resp);
		JsonPath Js = new JsonPath(resp); // Used to parse JSON
		String PlaceID=Js.getString("place_id");
		System.out.println(PlaceID);
		
		
		String updateadd = "70 winter walk, USA";
		String UpdateResp= given().log().all().queryParam("key","qaclick123")
				.header("Content-Type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+PlaceID+"\",\r\n"
				+ "\"address\":\""+updateadd+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}")
		.when().put("/maps/api/place/update/json")
		.then().assertThat().log().all().statusCode(200).extract().response().asString();
		System.out.println(UpdateResp);
		
		String getRESp=given().log().all().queryParam("place_id", PlaceID).queryParam("key", "qaclick123")
				.header("Content-Type","application/json")
		.when().get("/maps/api/place/get/json")
		.then().assertThat().statusCode(200).extract().response().asString();
		System.out.println(getRESp);
		
		JsonPath qs = new JsonPath(getRESp);
		String UpdateAdd=qs.getString("address");
		System.out.println(UpdateAdd);
		
		
	}

}
