import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import file.payload;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.http.ContentType;


public class RequesrSpec {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		
		RequestSpecification  Requ= new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addQueryParam("key", "qaclick123")
		.setContentType(ContentType.JSON).build();
		
		ResponseSpecification  Resp =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
		
		
		
		RequestSpecification Res= given().spec(Requ).body(payload.addPlace());
		
		Response rep=Res.when().post("/maps/api/place/add/json")
				.then().log().all().spec(Resp).extract().response();
		
		System.out.println(rep);

	}
	

}
