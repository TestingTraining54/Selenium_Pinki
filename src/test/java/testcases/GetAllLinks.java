package testcases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//CTRL+SHIFT+O
public class GetAllLinks {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.wikipedia.org/");
		WebElement block = driver.findElement(By.xpath("//nav[@class='other-projects']"));
		
		List<WebElement> allLinks=block.findElements(By.tagName("a"));
		System.out.println("No. of links are: " +allLinks.size());//13
		for(WebElement ele:allLinks) {
			System.out.println(ele.getText());
		}

	}

}
