package TestNgHandson;

import org.testng.annotations.Test;

public class SkippingTestCases {
	
	@Test
	public void a_Test()
	{
		System.out.println("a block");
	}
	
	@Test
	public void d_Test()
	{
		System.out.println("d block");
	}
	
	@Test
	public void f_Test()
	{
		System.out.println("f block");
	}
	
	@Test 
	public void c_Test()
	{
		System.out.println("c block");
	}
	
	@Test
	public void e_Test()
	{
		System.out.println("e block");
	}
	
	@Test
	public void b_Test()
	{
		System.out.println("b block");
	}

}
