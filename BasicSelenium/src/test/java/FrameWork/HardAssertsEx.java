package FrameWork;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertsEx {
	
	@Test
	public void m1()
	{
		System.out.println("step1");
		System.out.println("step2");
		
		Assert.assertEquals(true, false);
		System.out.println("step3");
		System.out.println("step4");
		System.out.println("step5");
	}

	@Test
	public void m2()
	{
		String expData = "Arthi";
		String actData = "P.Arthi";
		Assert.assertEquals(actData, expData);
	}
	
	@Test
	public void m3()
	{
		String expData = "Arthi";
		String actData = "P.Arthi";
		Assert.assertEquals(actData, expData, "Assert is Fail");
		System.out.println("Assert is Pass");
	}
	
}
