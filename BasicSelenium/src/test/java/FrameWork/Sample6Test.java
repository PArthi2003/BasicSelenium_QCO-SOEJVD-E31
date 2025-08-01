package FrameWork;

import org.testng.annotations.Test;

public class Sample6Test {
	
	@Test(priority = 2)
	public void CreatedProject()
	{
		System.out.println("Product Created");
	}
	
	@Test(dependsOnMethods = "CreatedProject", priority = 3)
	public void ModifiedProduct()
	{
		System.out.println("Product Modified");
	}
	
	@Test(dependsOnMethods = "CreatedProject", priority = 1)
	public void DeleteProdudct()
	{
		System.out.println("Product Delete");
	}

}
