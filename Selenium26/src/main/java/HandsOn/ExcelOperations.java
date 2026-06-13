package HandsOn;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExcelOperations {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//WebDriver driver=new ChromeDriver();
		//driver.get(null);
		
		File file=new File("C:\\Users\\chapp\\eclipse-workspace\\seleniumtutorial\\Selenium26\\src\\main\\java\\HandsOn\\TestData.xlsx");
		FileInputStream fis=new FileInputStream(file);
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sheet=wb.getSheet("Data");
		XSSFRow r=sheet.getRow(1);
		XSSFCell c=r.getCell(1);
		String value=c.getStringCellValue();
		System.out.println(value);
		
		
		
		

	}

}
