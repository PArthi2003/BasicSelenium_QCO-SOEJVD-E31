package FrameWork;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HaradAssertEx2Test {
	
	@Test
	public void m1() 
	{
		System.out.println("Step1");
		System.out.println("Step2");
		Assert.assertEquals("A", "B", "Assert is FAIL");
		System.out.println("Assert is PASS");
		System.out.println("Step3");
		System.out.println("Step4");
		System.out.println("Step5");
	}
	
	
	@Test
	public void m2()
	{
		int expData = 10;
		int actData = 20;
		Assert.assertEquals(expData, actData);
		
	}
	
	

}
