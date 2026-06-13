package TestNgHandson;

import org.testng.annotations.Test;

public class DependsOn {
	
	@Test
	public void z_openBrowser() {
		System.out.println("Browser is opened");
	}
	
	@Test(dependsOnMethods={"c_login"})
	public void b_logOut()
	{
		System.out.println("Logout");
	}
	
	@Test(dependsOnMethods= {"z_openBrowser"})
	public void c_login()
	{
		System.out.println("login");
	}

}
