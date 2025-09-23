package testngtestcases;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Annotations {

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Before Method");
	}
	
	@BeforeClass
	public void beforeClassMethod() {
		System.out.println("Before Class");
	}
	@Test(priority=0)
	public void doRegister() {
		System.out.println("Registration Test");
	}
	
	@Test(priority=120)
	public void doLogin() {
		System.out.println("Login Test");
	}
	
	@Test
	public void CartInfo() {
		System.out.println("Cart Test");
	}
	
	@AfterMethod
	public void afterMethod() {
		System.out.println("After Method");
	}
	
	@AfterClass
	public void afterClassMethod() {
		System.out.println("After Class");
	}
	
}
