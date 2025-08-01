package FrameWork;

import org.testng.annotations.Test;

public class Sample8Test {
	
	@Test(invocationCount = 3)
	public void CreatedProduct()
	{
		System.out.println("Product Created");
	}
	
	@Test(invocationCount = 3)
	public void ModifiedProduct()
	{
		System.out.println("Product Modidfied");
	}
	
	@Test(invocationCount = 3)
	public void DeleteProduct()
	{
		System.out.println("Product Delete");
	}

}
