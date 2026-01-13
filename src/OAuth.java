import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import pojo.MOBILE;
import pojo.getCoursesname;
import pojo.webMethods;

import static io.restassured.RestAssured.*;

import java.util.List;

public class OAuth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String Resp1=given().log().all().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		.when().post("/oauthapi/oauth2/resourceOwner/token")
		.then().log().all().statusCode(200).extract().response().asString();
		
		System.out.println(Resp1);
		
		JsonPath js = new JsonPath(Resp1);
		String Token=js.get("access_token");
		System.out.println(Token); 
		
		
		getCoursesname AB = given().log().all().queryParam("access_token", Token)
		.when().get("/oauthapi/getCourseDetails")
		.then().log().all().statusCode(401).extract().response().as(getCoursesname.class);
		System.out.println(AB); 
		
		System.out.println(AB.getLinkedIn());
		System.out.println(AB.getInstructor());
		
		//Selenium Webdriver Java
		
		System.out.println(AB.getCourses().getWebAutomation().get(0).getCourseTitle());
		
		// get prize of Selenium Webdriver Java
		
		List<webMethods> NV= AB.getCourses().getWebAutomation();
		
		for(int i=0; i<NV.size(); i++)
		{
			if(NV.get(i).getCourseTitle().equalsIgnoreCase("Selenium Webdriver Java"));
			{
				System.out.println( NV.get(i).getPrice());
				break;
			}
			
		}
		
		
		//get Appium-Mobile Automation using Java
		
		 System.out.println(AB.getCourses().getMobile().get(0).getCourseTitle());
		 
		 // Prize of Appium-Mobile Automation using Java
		 
		 List<MOBILE> MO = AB.getCourses().getMobile();
		 
		 for (int i=0; i<MO.size();i++)
				 {
					if(MO.get(i).getCourseTitle().equalsIgnoreCase("Appium-Mobile Automation using Java"));
					{
						System.out.println(MO.get(i).getPrice());
					}
					 
				 }
		 
		 // Print all course of webmethos
		 
		 List<webMethods> OK= AB.getCourses().getWebAutomation();
		 
		 for (int j=0; j<OK.size(); j++)
		 {
			System.out.println(OK.get(j).getCourseTitle());
		 }
		 
		 
		 // Print SoapUI Webservices testing
		 
		System.out.println(AB.getCourses().getApi().get(1).getCourseTitle());
		
		// Print Rest Assured Automation using Java prize
		
		List<webMethods> HY= AB.getCourses().getWebAutomation();
		
		for (int h=0; h<HY.size();h++)
		{
			
		if(HY.get(h).getCourseTitle().equalsIgnoreCase("Rest Assured Automation using Java"));	
		{
			System.out.println(HY.get(h).getPrice());
			break;
		}
		
		}
		
		
		

	}
	
	

}
