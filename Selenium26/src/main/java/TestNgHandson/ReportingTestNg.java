package TestNgHandson;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ReportingTestNg {

	@Test
	public void googleTitle()
	{
		WebDriver driver = new ChromeDriver();
		Reporter.log("Launch the browser");
		driver.get("https://www.google.com/");
		Reporter.log("get the title");
		String title=driver.getTitle();
		String expected="Google";
		Reporter.log("Match the expected title vs actual title of the page");
		Assert.assertEquals(title, expected);
		
		driver.quit();
		
	}
}
