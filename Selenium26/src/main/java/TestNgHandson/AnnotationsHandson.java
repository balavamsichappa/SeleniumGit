package TestNgHandson;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.*;

public class AnnotationsHandson {
	
	@Test
	public void method()
	{
		System.out.println("TestMethod");
	}
	@Test
	public void methodtest()
	{
		System.out.println("TestMethod2");
	}
	@BeforeTest
	public void method1() {
		
		System.out.println("BeforeTest");
	}
	
	@AfterTest
	public void method2()
	{
		System.out.println("AfterTest");
	}
	
	@BeforeMethod
	public void method3()
	{
		System.out.println("BeforeMethod");
	}
	
	@AfterMethod
	
	public void method4()
	{
		System.out.println("AfterMethid");
		
	}
	@BeforeGroups
	public void method5() {
		
		System.out.println("BeforeGroups");
	}
	@AfterGroups
	public void method6()
	{
		System.out.println("AfterGroups");
	}
	@BeforeClass
	public void method7()
	{
		System.out.println("BforeClass");
	}
	@AfterClass
	public void method8()
	{
		System.out.println("After class");
	}
}

	
	
