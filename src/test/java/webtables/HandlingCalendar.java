package webtables;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingCalendar {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		//Thread.sleep(4000);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='lbl_input appendBottom10'][contains(text(),'Departure')]"))).click();
		Thread.sleep(4000);
		WebElement target_ele=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='DayPicker-Month'][1]//div[@class='DayPicker-Day']//p[text()='28']")));
		driver.executeScript("arguments[0].scrollIntoView(true);",target_ele);
		target_ele.click();

		String s=driver.findElement(By.xpath("//p[@data-cy='departureDate']/span[@class='font30 latoBlack']")).getText();
		if(s.equals("28")) {
			System.out.println("Date 28 is being selected");
		}
	}

}
