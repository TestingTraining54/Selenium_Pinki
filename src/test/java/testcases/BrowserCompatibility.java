package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserCompatibility {
	static WebDriver driver;
	static String browserName="edge";
	public static void main(String[] args) {
		
		if(browserName.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browserName.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browserName.equals("safari"))
		{
			driver=new SafariDriver();
		}
		else if(browserName.equals("edge")) {
			driver=new EdgeDriver();
		}
		
		
		
		driver.get("https://google.com");
		
		String expectedURL="google.com";
		String actualurl=driver.getCurrentUrl();
		if(actualurl.contains(expectedURL)) {
			System.out.println("URL of the webpage: " + driver.getCurrentUrl());
			System.out.println("Test case passed");
		}
		
		else {
			System.out.println("Test case failed");
		}
			
		
		
		System.out.println("Title of the webpage: " + driver.getTitle());
		driver.close();

	}

}
