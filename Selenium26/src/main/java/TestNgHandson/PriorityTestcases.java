package TestNgHandson;

import org.testng.annotations.Test;

public class PriorityTestcases {

	@Test(priority=2)
	public void a_Test()
	{
		System.out.println("a block");
	}
	
	@Test(priority=1)
	public void d_Test()
	{
		System.out.println("d block");
	}
	
	@Test
	public void f_Test()
	{
		System.out.println("f block");
	}
	
	@Test(priority=-1)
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
