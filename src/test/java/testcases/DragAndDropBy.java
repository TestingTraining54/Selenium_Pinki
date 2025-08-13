package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropBy {

	public static void main(String[] args) {
		//https://jqueryui.com/resources/demos/resizable/default.html
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://jqueryui.com/resources/demos/slider/default.html");
		WebElement slider = driver.findElement(By.id("slider"));
		Dimension dim = slider.getSize();
		int width=dim.getWidth();
		WebElement button=driver.findElement(By.cssSelector("span.ui-slider-handle"));
		
		Actions act = new Actions(driver);
		act.dragAndDropBy(button, width/2, 0).perform();
		act.dragAndDropBy(button, -width/4, 0).perform();
		
		

	}

}
