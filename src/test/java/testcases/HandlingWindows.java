package testcases;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWindows {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		String parentWindow = driver.getWindowHandle();
		System.out.println(parentWindow);
		
		driver.findElement(By.xpath("//a[text()='Meta Pay']")).click();
		driver.findElement(By.xpath("//a[text()='Meta Store']")).click();
		driver.findElement(By.xpath("//a[text()='Meta Quest']")).click();
		Set<String> allWindows=driver.getWindowHandles();
		Iterator<String> it = allWindows.iterator();
		String p_Window=it.next();
		String child1=it.next();
		String child2=it.next();
		String child3=it.next();
		
		
		System.out.println("Parent Window URL:" + driver.getCurrentUrl());
		driver.switchTo().window(child1);
		System.out.println("First Child Window MetaPay url: " +driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(child2);
		System.out.println("Second Child Window MetaStore url: " +driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(child3);
		System.out.println("Third Child Window MetaQuest url: " +driver.getCurrentUrl());
		driver.close();
		
		driver.switchTo().window(parentWindow);
		System.out.println("Parent Window Title: " + driver.getTitle());
		driver.close();
	}

}
