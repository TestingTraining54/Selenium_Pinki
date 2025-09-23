package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExceuteJavascript {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_submit_get");
		
		WebElement frameEle = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
		driver.switchTo().frame(frameEle);
		//action on the elements that are present inside the frame
		WebElement tryit=driver.findElement(By.xpath("//button[text()='Try it']"));
		WebElement submit = driver.findElement(By.id("mySubmit"));
		((JavascriptExecutor) driver).executeScript("myFunction()");
		((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('style', 'background: green; border: 4px solid red;');", submit);
		

	}

}
