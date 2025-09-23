package testcases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleRadioButton {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://www.tizag.com/htmlT/htmlradio.php");
		WebElement block = driver.findElement(By.xpath("//div[@class='display'][1]"));
		System.out.println(block.getText());
		List<WebElement> foodRadios = block.findElements(By.xpath(".//input[@type='radio'][@name='food']"));
		System.out.println("No. of radio buttons: " + foodRadios.size());

		foodRadios.get(1).click();

		// driver.close();
	}

}
