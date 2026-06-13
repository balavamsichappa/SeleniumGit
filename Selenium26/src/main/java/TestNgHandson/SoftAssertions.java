package TestNgHandson;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {
	
	@Test
	public void softAssertionTest()
	{
		WebDriver dr=new ChromeDriver();
		dr.get("https://www.google.com/");
		String title="Google";
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(title, dr.getTitle());
		System.out.println("Last Line printing");
		sa.assertAll();
		dr.quit();
		
	}

}
