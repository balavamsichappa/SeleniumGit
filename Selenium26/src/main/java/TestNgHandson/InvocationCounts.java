package TestNgHandson;

import org.testng.annotations.Test;

public class InvocationCounts {
	
	@Test(invocationCount=3)
	public void test()
	{
		System.out.println("Test1_invocation Count");
	}
	@Test
	public void test2()
	{
		System.out.println("Test2");
	}
	@Test
	public void test3()
	{
		System.out.println("Test3t");
	}

}
