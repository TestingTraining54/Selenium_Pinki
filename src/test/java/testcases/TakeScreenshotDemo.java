package testcases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenshotDemo {
	
	static ChromeDriver driver;
	public static void takesScreenshot() throws IOException {
		Date d = new Date();
		String fileName=d.toString().replace(" ","_").replace(":","_")+ ".jpg";
		File src = driver.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("./screenshot/" + fileName));
	}
	
	public static void takesElementScreenshot(WebElement ele) throws IOException {
		Date d = new Date();
		String fileName="Ele_"+ d.toString().replace(" ","_").replace(":","_")+ ".jpg";
		File src = ele.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("./screenshot/" + fileName));
	}

	public static void main(String[] args) throws IOException {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_submit_get");
		takesScreenshot();
		
		
		WebElement frameEle = driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
		driver.switchTo().frame(frameEle);
		WebElement tryit=driver.findElement(By.xpath("//button[text()='Try it']"));
		tryit.click();
		WebElement submit = driver.findElement(By.id("mySubmit"));
		takesScreenshot();
		takesElementScreenshot(tryit);
		takesElementScreenshot(submit);

	}

}
