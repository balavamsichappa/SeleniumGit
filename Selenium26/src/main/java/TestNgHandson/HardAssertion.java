package TestNgHandson;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	
	@Test
	public void hassert()
	{
		WebDriver dr=new ChromeDriver();
		dr.get("https://www.google.com/");
		String title="Google";
		
		Assert.assertEquals(true, true);
		Assert.assertEquals("Baa:", "Baa:");
		//Assert.assertEquals(true,false);
		Assert.assertEquals(title, dr.getTitle());
		
		dr.quit();
	}

}
