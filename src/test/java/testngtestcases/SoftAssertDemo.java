package testngtestcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertDemo {
	SoftAssert sa = new SoftAssert();
	@Test(groups = {"sanity"})
	public void demo1() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		sa.assertEquals(12,13);
		sa.assertFalse(true);
		sa.assertAll();
		
	}
	@Test
	public void demo2() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		sa.assertTrue(driver.getTitle().contains("gmail"));
	}
	
	@AfterClass
	public void allTest() {
		sa.assertAll();
	}
	
}
