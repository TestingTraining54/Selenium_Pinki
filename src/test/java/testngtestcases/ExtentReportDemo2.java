package testngtestcases;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import extentlisteners.ExtentListeners;

public class ExtentReportDemo2 {

	
	
	@Test
	public void doLogin() {
		ExtentListeners.test.info("Enter username");
		ExtentListeners.test.info("Enter password");
		ExtentListeners.test.info("click login");	
	}
	
	@Test
	public void doRegister() {
		ExtentListeners.test.info("Enter firstname");
		ExtentListeners.test.info("Enter lastname");
		ExtentListeners.test.info("Click register");
		Assert.fail("Register Test failed");	
	}
	
	@Test
	public void doSkip() {
		
		throw new SkipException("Skipping the testcase");	
	}
	
	
	
	
}
