package testcases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCheckboxes {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://www.tizag.com/htmlT/htmlcheckboxes.php");
		
		WebElement block = driver.findElement(By.xpath("//div[@class='display'][1]"));
		List<WebElement> allCheckboxes = block.findElements(By.name("sports"));
		System.out.println(allCheckboxes.size());//4
		
		for(WebElement ele:allCheckboxes) {
			String attributeVal=ele.getAttribute("value");
			if(attributeVal.equals("football") || attributeVal.equals("baseball")) {
				ele.click();
			}
			
		}
		
		//driver.close();
	}

}
