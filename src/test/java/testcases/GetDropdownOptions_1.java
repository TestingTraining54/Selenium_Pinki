package testcases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetDropdownOptions_1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.wikipedia.org/");
		
		WebElement lang= driver.findElement(By.id("searchLanguage"));
		List<WebElement> allOptions = lang.findElements(By.tagName("option"));
		for(WebElement ele:allOptions) {
			System.out.println(ele.getText());
		}
		
		

	}

}
