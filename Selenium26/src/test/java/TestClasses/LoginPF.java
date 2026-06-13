package TestClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import POMPracticePages.LoginPFM;

public class LoginPF {
	
	WebDriver dr;
	LoginPFM lp;
	
	@BeforeMethod
	public void init()
	{
		
		dr=new ChromeDriver();
		dr.get("https://practicetestautomation.com/practice-test-login/");
		dr.manage().window().maximize();
		
	}
	
	@Test
	public void validLogin()
	{
		lp=new LoginPFM(dr);
		lp.login("student", "Password123");
		lp.logout();
		dr.quit();
	}

}
