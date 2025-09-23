package testngtestcases;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class TestNGListener implements ITestListener {

	public void onTestStart(ITestResult result) {
	    System.out.println("Testcase has been started: " + result.getName());
	  }
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("Testcase has been passed: " + result.getName());
	  }
	
	public void onTestFailure(ITestResult result) {
		System.out.println("Testcase has been failed: " + result.getName());
		Reporter.log("Testcase has failed");
	  }
	
	public void onTestSkipped(ITestResult result) {
		System.out.println("Testcase has been skipped: " + result.getName());
		Reporter.log("Testcase has failed");
	  }
	
}
