package TestClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import POMPracticePages.LoginPage;

public class LoginTest {
	
	WebDriver driver;
	LoginPage log;
	
	
	@BeforeMethod
	public void initial()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	/*Username: student
	Password: Password123*/
	
	@Test
	public void validLogin()
	{
		log=new LoginPage(driver);
		log.login("student", "Password123");
		log.logout();
	}
	
	@Test
	public void invalidLogin()
	{
		log=new LoginPage(driver);
		log.login("student", "Password1ww23");
		log.logout();
		System.out.println("Invalid logib validated");
		
		
	}
	
	@AfterMethod
	public void tearDown()
	{
		System.out.println("execution done");
		driver.quit();
	}

}
