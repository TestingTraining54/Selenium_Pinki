package testcases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReadDataFromProperties {
	static FileInputStream fis;
	static WebDriver driver;
	static WebDriverWait wait;
	public static void main(String[] args) throws IOException {
		fis = new FileInputStream("./src/test/resources/properties/config.properties");
		Properties config = new Properties();
		config.load(fis);
		
		if(config.getProperty("browser").equals("chrome")) {
			driver=new ChromeDriver();
		}
		
		else if(config.getProperty("browser").equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(config.getProperty("browser").equals("edge")) {
			driver=new EdgeDriver();
		}
		
		driver.get(config.getProperty("testsiteurl"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(config.getProperty("implicit.wait"))));
		wait=new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(config.getProperty("explicit.wait"))));
		
		
		fis = new FileInputStream("./src/test/resources/properties/or.properties");
		Properties or = new Properties();
		or.load(fis);
		
		driver.findElement(By.id(or.getProperty("username_ID"))).sendKeys("testuser1@gmail.com");
		driver.findElement(By.name(or.getProperty("password_NAME"))).sendKeys("password1");
		driver.findElement(By.xpath(or.getProperty("login_XPATH"))).click();
		
		

	}

}
