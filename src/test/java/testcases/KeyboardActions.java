package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {

	public static void main(String[] args) {
		//https://jqueryui.com/resources/demos/resizable/default.html
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		WebElement uname = driver.findElement(By.id("email"));
		Actions act = new Actions(driver);
		act.keyDown(Keys.SHIFT)
			.sendKeys(uname, "hari")
			.keyUp(Keys.SHIFT)
			.doubleClick(uname)
			.contextClick(uname)
			.build()
			.perform();
		

	}

}
