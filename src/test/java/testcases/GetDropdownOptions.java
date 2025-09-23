package testcases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetDropdownOptions {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.wikipedia.org/");
		
		WebElement languageDropdown=driver.findElement(By.id("searchLanguage"));
		Select slang = new Select(languageDropdown);
		List<WebElement> allLanguages = slang.getOptions();
		System.out.println("No of languages: " + allLanguages.size());
		for(int i=0;i<allLanguages.size();i++) 
		{ 
			//WebElement option= allLanguages.get(i);
			System.out.println(allLanguages.get(i).getText()); 
		}
		 
		

	}

}
