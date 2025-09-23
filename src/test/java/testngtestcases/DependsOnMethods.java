package testngtestcases;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {

	@Test
	public void doRegister() {
		System.out.println("Registration Test");
		Assert.fail("Register is failing");
	}
	
	@Test(dependsOnMethods = {"doRegister"})
	public void doLogin() {
		System.out.println("Login Test");
	}
}
