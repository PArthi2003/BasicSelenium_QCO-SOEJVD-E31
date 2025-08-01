package FrameWork;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class Sample7Test {
	@Ignore
	@Test
	public void CreatedProduct()
	{
		System.out.println("Product Created");
	}
	
	@Test(enabled = false)
	public void ModifiedProduct()
	{
		System.out.println("Product Modified");
	}
	
	@Test(enabled = true)
	public void DeleteProduct()
	{
		System.out.println("Product Delete");
	}

}
