import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojo.CreateOrd;
import pojo.CreateorderCo;
import pojo.EcomLoginReq;
import pojo.EcomLoginResp;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

public class EcommerceAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		RequestSpecification Req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();
		
		EcomLoginReq li = new EcomLoginReq();
		li.setUserEmail("naveen.igs04@gmail.com");
		li.setUserPassword("Indian@01");
		
		
		RequestSpecification Requ =given().spec(Req).log().all().body(li);
		
		EcomLoginResp AB= Requ.when().post("/api/ecom/auth/login").then().extract().response()
				.as(EcomLoginResp.class);
		
		System.out.println(AB.getToken());
		String TOKEN =AB.getToken();
		System.out.println(AB.getUserId());
		String USERID = AB.getUserId();
		System.out.println(AB.getMessage());
		
		// Creat Product
		
		RequestSpecification BaseReqcreat=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
		.addHeader("Authorization", TOKEN).build();
		
		RequestSpecification CreatProdReq= given().log().all().spec(BaseReqcreat)
		.param("productName", "SUPERBIKE")
		.param("productAddedBy", USERID)
		.param("productCategory", "toys")
		.param("productSubCategory", "Bikes")
		.param("productPrice", "11500")
		.param("productDescription", "Triumph")
		.param("productFor", "Men")
		.multiPart("productImage",new File("C://Users//Naveen//Downloads//Triumph.jpg"));
		
		String CreatProdResp=CreatProdReq.when().post("/api/ecom/product/add-product")
				.then().log().all().extract().response().asString();
		System.out.println(CreatProdResp);
		JsonPath js = new JsonPath(CreatProdResp);
		String ProdID =js.get("productId");
		System.out.println(ProdID);
		
		
		//Create Order
		
		RequestSpecification BaseCreatOrderReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", TOKEN)
		.setContentType(ContentType.JSON).build();
	
		
		CreateorderCo Co = new CreateorderCo();
		Co.setCountry("country");
		Co.setProductOrderedId(ProdID);
		
		List<CreateorderCo> ORD = new ArrayList<CreateorderCo> ();
		ORD.add(Co);
		
		
		CreateOrd or = new CreateOrd();
		or.setOrders(ORD);
		
		
		RequestSpecification CreateOrderReq=given().spec(BaseCreatOrderReq).body(or);
		
		String CreResp= CreateOrderReq.when().post("/api/ecom/order/create-order").then().log().all()
				.extract().response().asString();
		
		System.out.println(CreResp);
		
		// Delete product
		
		RequestSpecification DelBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization",TOKEN ).setContentType(ContentType.JSON).build();
		


		RequestSpecification DelReq = given().log().all().spec(DelBaseReq).pathParam("productId",ProdID);
		
		String delresp=  DelReq.when().delete("/api/ecom/product/delete-product/{productId}")
		.then().log().all().extract().response().asString();
		
		JsonPath ks = new JsonPath(delresp);
		String msg = ks.getString("message");
		System.out.println(msg);
		Assert.assertEquals("Product Deleted Successfully", msg);
		
	}

}
