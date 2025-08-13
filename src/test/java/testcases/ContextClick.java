package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class ContextClick {

	public static void main(String[] args) {
		//https://jqueryui.com/resources/demos/resizable/default.html
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://deluxe-menu.com/popup-mode-sample.html");
		WebElement image = driver.findElement(By.cssSelector("img[src*='popup_pic.gif']"));
		Actions act = new Actions(driver);
		act.contextClick(image).perform();
		act.moveToElement(driver.findElement(By.xpath("//td[text()='Product Info']"))).perform();
		act.moveToElement(driver.findElement(By.xpath("//td[text()='Installation']"))).perform();
		act.click(driver.findElement(By.xpath("//td[text()='How To Setup']"))).perform();
		
		

	}

}
