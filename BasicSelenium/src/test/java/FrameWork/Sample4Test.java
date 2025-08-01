package FrameWork;

import org.testng.annotations.Test;

public class Sample4Test {
	
	@Test
	public void CreatedProduct()
	{
		System.out.println("Product Created");
	}
	
	@Test(dependsOnMethods = "CreatedProduct")
	public void ModifiedProduct()
	{
		System.out.println("Product Modified");
	}
	
	@Test(dependsOnMethods = "CreatedProduct")
	public void DeleteProduct()
	{
		System.out.println("Product Delete");
	}

}
