package testngtestcases;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestNGGrouping {

	@Test(groups = {"regression","sanity"})
	public void Method1() {
		System.out.println("Regression and Sanity Method1");
		Reporter.log("Executed Method 1 from the group");
	}
	
	@Test(groups = {"regression"})
	public void Method2() {
		System.out.println("Regression Method2");
		Reporter.log("Executed Method 2 from the group");
	}
	
	@Test(groups = {"sanity"})
	public void Method3() {
		System.out.println("Sanity Method3");
		Reporter.log("Executed Method 3 from the group");
	}
	
}
