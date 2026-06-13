package HandsOn;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class MouseOperations {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();
		WebElement drag=driver.findElement(By.xpath("//div[@class='collapse navbar-collapse pull-right']//a[normalize-space()='Home']"));
		//drag.click();
		Actions a=new Actions(driver);
		/*Action act=a.moveToElement(drag).build();
		act.perform();
		//System.out.println("Drag and dorpp");
		Thread.sleep(3000);*/
		
		//context clic
		Action right=a.contextClick().build();
		right.perform();
		Thread.sleep(5000);
		
		
		
		
		driver.close();
	}

}
