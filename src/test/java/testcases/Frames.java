package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_submit_get");
			//switch to the frame 
			/* 
			 * driver.switchTo().frame(id or name)
			 * driver.switchTo().frame(index)
			 * driver.switchTo().frame(WebElement)
			 * frame 1 > frame 2
			 */
		WebElement frameEle = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
		driver.switchTo().frame(frameEle);
		//action on the elements that are present inside the frame
		WebElement tryit=driver.findElement(By.xpath("//button[text()='Try it']"));
		tryit.click();
		
	driver.switchTo().defaultContent();
	driver.findElement(By.xpath("//a[@onclick='openMenu()']")).click();
	}

}
