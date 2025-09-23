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

public class ExtentReportDemo {

	public ExtentSparkReporter htmlReport;//html report generation
	public ExtentReports extent;//creation of testcase/configuration
	public ExtentTest test;//status of the test
	
	@BeforeTest
	public void setReport() {
		htmlReport = new ExtentSparkReporter("./src/test/resources/reports/extentReport.html");
		htmlReport.config().setEncoding("utf-8");
		htmlReport.config().setDocumentTitle("Extent Report Demo");
		htmlReport.config().setReportName("automation using selenium");
		htmlReport.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(htmlReport);
		extent.setSystemInfo("Automation Tester", "Bhagya");
		extent.setSystemInfo("Project Name", "Testing Skill");
		extent.setSystemInfo("Project Version", "1.0");		
		
	}
	
	@Test
	public void doLogin() {
		test.info("Enter username");
		test.info("Enter password");
		test.info("click login");
		test=extent.createTest("Login Test");
	}
	
	@Test
	public void doRegister() {
		test=extent.createTest("Register Test");
		Assert.fail("Register Test failed");
		
	}
	
	@Test
	public void doSkip() {
		test=extent.createTest("Skip Test");
		throw new SkipException("Skipping the testcase");	
	}
	
	@AfterMethod
	public void getResult(ITestResult result) {
		if(result.getStatus() == ITestResult.SUCCESS) {
			test.pass("Testcase has passed: " + result.getMethod().getMethodName());
		}
		else if(result.getStatus() == ITestResult.FAILURE) {
			test.fail("Testcase has failed: " + result.getMethod().getMethodName());
		}
		else if(result.getStatus() == ITestResult.SKIP) {
			test.skip("Testcase has skipped: " + result.getMethod().getMethodName());
		}
		
	}
	
	
	@AfterTest
	public void endReport() {
		extent.flush();
	}
	
	
}
