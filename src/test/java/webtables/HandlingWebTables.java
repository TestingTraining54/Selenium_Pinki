package webtables;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingWebTables {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		
		
		List<WebElement> allHeaders= driver.findElements(By.xpath("//table/thead/tr/th"));
		System.out.println("No. of table headers are: " + allHeaders.size());
		
		List<WebElement> allBodyRows=driver.findElements(By.xpath("//table/tbody/tr"));
		System.out.println("No of body rows: " + allBodyRows.size());
		
		List<WebElement> allColContent=driver.findElements(By.xpath("//table/tbody/tr/td"));//35
		for(WebElement e:allColContent) {
			System.out.println(e.getText());
			if(e.getText().equals("Gentry")) {
				System.out.println("Gentry last name is present");
				break;
			}
		}
		
		WebElement aldenEdit = driver.findElement(By.xpath("//tr[4]/td[text()='Alden']/following-sibling::td/a[2]"));
		aldenEdit.click();
	
		
		
		
		//driver.quit();

	}

}
