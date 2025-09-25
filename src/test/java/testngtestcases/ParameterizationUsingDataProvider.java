package testngtestcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utility.ExcelReader;

public class ParameterizationUsingDataProvider {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://facebook.com");
	}

	@Test(dataProvider = "dp")
	public void doLogin(String username,String password) {
		//System.out.println(username + " " + password);
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
	}
	
	@AfterMethod
	public void tearDown() {
		driver.close();
	}
	@DataProvider(name="dp")
	public Object[][] getData(){
		
		ExcelReader excel = new ExcelReader("./src/test/resources/data/testData.xlsx");
		String sheetName="login";
		int noOfRows=excel.getRowCount(sheetName);
		int noOfCols= excel.getColumnCount(sheetName);
		System.out.println(noOfRows + " " + noOfCols); //4 2 
		Object[][] data = new Object[noOfRows-1][noOfCols];
		/*
		 * data[0][0] = "username1"; data[0][1] = "password1";
		 * 
		 * data[1][0] = "username2"; data[1][1] = "password2";
		 * 
		 * data[2][0] = "username3"; data[2][1] = "password3";
		 */
		
		for(int row=2;row<=noOfRows;row++) {//row ==3
			for(int col=0;col<noOfCols;col++) {//col=1
				data[row-2][col]=excel.getCellData(sheetName,col,row);
				//data[0][0] = testuser1@gmail.com
				//data[0][1] = password1

				//data[1][0] = testuser2@gmail.com
				//data[1][1] = password2	
				
			}
		}
		return data;
	}
}
