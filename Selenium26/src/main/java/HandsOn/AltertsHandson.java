package HandsOn;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AltertsHandson {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		driver.manage().window().maximize();
		
		//single alert
		driver.findElement(By.xpath("//button[normalize-space()='Alert']")).click();
		Thread.sleep(3000);
		Alert al=driver.switchTo().alert();
		System.out.println(al.getText());
		al.accept();
		
		//alert with ok and cancel
		driver.findElement(By.xpath("//button[@onclick='myDesk()']")).click();
		Alert al2=driver.switchTo().alert();
		Thread.sleep(3000);
		System.out.println(al2.getText());
		al2.dismiss();
		
		//alert with textbox
		driver.findElement(By.xpath("//button[@onclick='myPromp()']")).click();
		Alert alert=driver.switchTo().alert();
		alert.sendKeys("chappa");
		Thread.sleep(2000);
		alert.accept();
		
		
		
		driver.quit();
		

	}

}
