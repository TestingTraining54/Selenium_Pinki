package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class GoogleSearch {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://google.com");
//		Options opt = driver.manage();
//		Window win = opt.window();
//		win.maximize();
		
		driver.manage().window().maximize();
//		WebElement searchBox = driver.findElement(By.name("q"));
//		searchBox.sendKeys("selenium");
		//method chaining
		driver.findElement(By.name("q")).sendKeys("selenium");
		
		String str="hello world";
		String afterReplace=str.replace('l', 's');
		System.out.println(afterReplace.length());
		
		System.out.println(str.replace('l','d').length());
		
		
	}

}
