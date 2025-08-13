package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropDowns {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.wikipedia.org/");
		
		WebElement languageDropdown=driver.findElement(By.id("searchLanguage"));
		Select slang = new Select(languageDropdown);
		//slang.selectByVisibleText("Deutsch");
		//slang.selectByIndex(8);//Català
		slang.selectByValue("ar");

	}

}
