package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class HandlingGestures {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.carwale.com/");
		WebElement newCars=driver.findElement(By.xpath("//div[text()='NEW CARS']"));
		
		Actions act = new Actions(driver);
		act.moveToElement(newCars).perform();
		
		driver.findElement(By.xpath("//div[text()='Find New Cars']")).click();
		if(driver.getCurrentUrl().contains("new-cars/")){
			System.out.println("Pass -- Navigated to new Cars Page");
		}
		else {
			System.out.println("Failure");
		}

	}

}
