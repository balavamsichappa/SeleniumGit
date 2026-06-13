package HandsOn;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PropertyFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		FileInputStream fis=new FileInputStream("C:\\Users\\chapp\\eclipse-workspace\\seleniumtutorial\\Selenium26\\src\\main\\java\\HandsOn\\prop2.Properties");
		Properties p=new Properties();
		p.load(fis);
		System.out.println(p.getProperty("URL"));
		driver.get(p.getProperty("URL"));
		
		driver.close();

	}

}
