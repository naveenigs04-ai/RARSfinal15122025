import org.testng.Assert;

import file.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJson { 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		JsonPath js = new JsonPath(payload.ComplexRequest());
		//Print No of courses returned by API
	   int coursecoutn =js.getInt("courses.size()");// Here we use "size()" method to get size
	   System.out.println(coursecoutn);
	   
	   //Print Purchase Amount
	   
	 int purchaseamount=  js.getInt("dashboard.purchaseAmount");
	 System.out.println(purchaseamount);
	 
	 // to Print Title of the first course
	 
	String FirstcourseTitle= js.getString("courses[0].title");
	System.out.println(FirstcourseTitle);
	
	
	//Print All course titles and their respective Prices
	
for(int i=0; i<coursecoutn;i++)
{
	String courseTitle=js.get("courses["+i+"].title");
	int courseprize=js.get("courses["+i+"].price");
	System.out.println(courseTitle);
	System.out.println(courseprize);
}
	   
//Print no of copies sold by RPA Course

for (int i=0; i<coursecoutn; i++)
{
	String courseTitle=js.get("courses["+i+"].title");
	if (courseTitle.equalsIgnoreCase("RPA"))
	{
		int noofcopies=js.get("courses["+i+"].copies");
		System.out.println(noofcopies);
		break;
		
	}
}
	
	
	// Verify if Sum of all Course prices matches with Purchase Amount
	int sum =0;
	for (int i=0; i< coursecoutn; i++)
	{
		int price =js.get("courses["+i+"].price");
		//System.out.println(price);
		
		int coursecopies=js.get("courses["+i+"].copies");
		//System.out.println(coursecopies);
		
		int Total =price*coursecopies;
		System.out.println(Total);	
		sum = sum + Total;
	}
 
	System.out.println(sum);
	int purAmount= js.get("dashboard.purchaseAmount");
	Assert.assertEquals(purAmount, sum);
 

	}

}
