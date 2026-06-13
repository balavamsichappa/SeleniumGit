package HandsOn;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Snapshot2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.linkedin.com/feed/");
		driver.manage().window().maximize();
		getSnapshot(driver,"LinkedIn");
		
		driver.get("https://www.google.com/feed/");
		driver.manage().window().maximize();
		getSnapshot(driver,"Google");
		
		driver.get("https://www.facebook.com/feed/");
		driver.manage().window().maximize();
		getSnapshot(driver,"fb");
		
		driver.quit();

	}
	
	public static void getSnapshot(WebDriver driver,String name) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\chapp\\eclipse-workspace\\seleniumtutorial\\Selenium26\\Snapshots\\"+name+".jpg"));
		return;
	}

}
