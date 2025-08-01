package FrameWork;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class DataProviderEX {
	
	@Test(dataProvider = "getData")
	public void bookingTickests(String src, String dest)
	{
		System.out.println("book tickets from "+src+ " to-----> "+dest);
	}
	
	
	@DataProvider
	public Object[][] getData()
	{
		 Object[][] objArr = new Object[3][2];
		 
		 objArr[0][0]="Hyderabad";
		 objArr[0][1]="Goa";
		 
		 objArr[1][0]="Hyderabad";
		 objArr[1][1]="Bangalore";
		 
		 objArr[2][0]="Hyderabad";
		 objArr[2][1]="Pune";
		 
		return objArr;
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
	}
	

}
