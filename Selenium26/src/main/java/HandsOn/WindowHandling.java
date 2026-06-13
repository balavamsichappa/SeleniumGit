package HandsOn;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://vinothqaacademy.com/multiple-windows/");
		driver.findElement(By.xpath("//button[@name='145newbrowsertab234']")).click();
		String pw=driver.getWindowHandle();
		Set<String> all=driver.getWindowHandles();
		System.out.println(pw);
		
		System.out.println("-----------------------------------------");
		for(String i : all)
		{
			System.out.println(i);
		}
		
		driver.quit();

	}

}
