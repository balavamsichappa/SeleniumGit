package Listners;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Listners.ListerersTestNG.class)
public class ITListnerimplement {
	
	@Test
	public void firstTest()
	{
		System.out.println("First Test");
	}
	
	@Test
	public void secondTest()
	{
		System.out.println("Second Test");
	}

}
