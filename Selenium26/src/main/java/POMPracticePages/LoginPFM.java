package POMPracticePages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPFM {
	
	/*By username=By.xpath("//input[@name='username']");
	By pass=By.xpath("//input[@name='password']");
	By loginbtn=By.xpath("//button[@id='submit']");
	By logout=By.xpath("//a[@class='wp-block-button__link has-text-color has-background has-very-dark-gray-background-color']");*/
	
	WebDriver driver;
	@FindBy(xpath="//input[@name='username']")
	WebElement username;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement passcode;
	
	@FindBy(xpath="//button[@id='submit']")
	WebElement login;
	
	@FindBy(xpath="//a[@class='wp-block-button__link has-text-color has-background has-very-dark-gray-background-color']")
	WebElement logout;
	
	
	
	public LoginPFM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}
	
	public void login(String un, String pw)
	{
		username.sendKeys(un);
		passcode.sendKeys(pw);
		login.click();
	}
	
	
	public void logout()
	{
		logout.click();
	}
	
	
	
		
}
