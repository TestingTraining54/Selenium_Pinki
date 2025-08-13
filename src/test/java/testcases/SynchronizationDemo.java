package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronizationDemo {

	public static void main(String[] args) throws InterruptedException {
		/*
		 * ImplicitWait - dynamic wait - NoSuchElementExc - Presence condition
		 * Explicit Wait - particular element
		 * 
		 */
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://gmail.com");
		driver.findElement(By.id("identifierId")).sendKeys("java@way2automation.com");
		driver.findElement(By.xpath("//*[@id=\"identifierNext\"]/div/button/span")).click();
		//Thread.sleep(5000);//static wait - java
		driver.findElement(By.name("Passwd")).sendKeys("hjdgsgfsdj");
		//driver.findElement(By.xpath("//*[@id='passwordNext']/div/button/span")).click();
		WebElement nextBtn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='passwordNext']/div/button/span")));
		nextBtn.click();
		//Thread.sleep(5000);
		System.out.println(driver.findElement(By.xpath("//*[@id=\"c0\"]/div[2]/span")).getText());
		
	}

}
