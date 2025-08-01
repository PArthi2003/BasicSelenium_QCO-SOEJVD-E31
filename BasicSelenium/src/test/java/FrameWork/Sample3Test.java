package FrameWork;

import org.testng.annotations.Test;

public class Sample3Test {
	
	
	@Test(priority = -1)
	public void CreatedProduct()
	{
		System.out.println("Product Created");
	}
	
	@Test(priority = 0)
	public void ModifiedProduct()
	{
		System.out.println("Product Modified");
	}
	
	@Test(priority = 1)
	public void DeleteProduct()
	{
		System.out.println("Product Delete");
	}

}
