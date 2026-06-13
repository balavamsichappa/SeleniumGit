package TestNgHandson;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FailedTc {
	
	@Test
	public void test1()
	{
		System.out.println("Test1 pass ");
	}
	
	@Test
	public void test2()
	{
		System.out.println("Test2 pass ");
	}
	
	@Test
	public void test3()
	{
		System.out.println("Test3 pass ");
	}
	
	@Test
	public void test4()
	{
		System.out.println("Test4 pass ");
	}
	
	@Test
	public void test5()
	{
		Assert.assertTrue(true);
	}
	
	@Test
	public void test6()
	{
		Assert.assertTrue(false);
	}
	
	@Test
	public void test7()
	{
		Assert.assertTrue(true);
	}
	
	@Test
	public void test8()
	{
		Assert.assertTrue(false);
	}
	
	

}
