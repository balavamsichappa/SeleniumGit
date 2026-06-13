package POMPracticePages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	By username=By.xpath("//input[@name='username']");
	By pass=By.xpath("//input[@name='password']");
	By loginbtn=By.xpath("//button[@id='submit']");
	By logout=By.xpath("//a[@class='wp-block-button__link has-text-color has-background has-very-dark-gray-background-color']");
	
	public void login(String user, String passw)
	{
		driver.findElement(username).sendKeys(user);
		driver.findElement(pass).sendKeys(passw);
		driver.findElement(loginbtn).click();
		System.out.println("Logged in Haha!! ");
	}
	
	public void logout()
	{
		driver.findElement(logout).click();
		return; 
		
	}
	
	

}
