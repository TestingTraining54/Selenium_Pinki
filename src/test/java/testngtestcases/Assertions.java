package testngtestcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class Assertions {
/*Hard Assert: failure > will not execute further lines of code
 * Assert.assertEquals(actual,expected)
 * Assert.assertTrue(condition) > cond(true) -- Testcase PASS 
 * Assert.assertFalse(condition)> cond(false) -- Testcase PASS 
 * 
 * Soft Assert:
 * 
 * 
 */
	@Test
	public void A() {
		int a=10;
		int b=20;
		Assert.assertEquals(a+b,40,"Sum of 2 integers is not correct");
		System.out.println("I have validated the sum");
	}
	
	
	//@Test
	public void validateTitle() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		Assert.assertTrue(driver.getTitle().contains("Faebook"),"Titles are not matching. please verify");
		
	}
	

	@Test
	public void validateAssertFalse() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		Assert.assertFalse(driver.getTitle().contains("Faebook"),"Titles are matching. please verify");
	}
	
	@Test
	public void doFail() {
		Assert.fail("Intentionally Fail Testcase");
	}
	
	@Test()
	public void doSkip() {
		throw new SkipException("Intentionally skip testcase");
	}
}
