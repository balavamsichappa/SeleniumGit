package TestNgHandson;

import org.testng.annotations.Test;

public class Grouping {
	
	@Test(groups= {"smoke"})
	public void smoke()
	{
		System.out.println("smoke Test");
	}
	@Test(groups= {"smoke"})
	public void smoke1()
	{
		System.out.println("smoke Test1");
	}
	

	@Test(groups= {"smoke"})
	public void smoke2()
	{
		System.out.println("smoke Test2");
	}
	
	@Test(groups= {"reg"})
	public void reg()
	{
		System.out.println("Reg Test");
	}
	
	@Test(groups= {"reg"})
	public void reg1()
	{
		System.out.println("reg Test1");
	}
	

	@Test(groups= {"reg"})
	public void reg2()
	{
		System.out.println("red Test2");
	}
	
	@Test(groups= {"reg","smoke"})
	public void smokeandreg()
	{
		System.out.println("smoke and reg");
	}

}
