package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG4 {
	
	@Test(timeOut = 2000)
	public void Weblogin_HomeLoan() throws InterruptedException {

		System.out.println("Weblogin_HomedLoan");
		//Thread.sleep(3000);
	}
	
	@Test
	public void MobileLogin_HomeLoan() {

		System.out.println("MobileLogin_HomeLoan");
	}
	
	@Test
	public void LoginAPI_HomeLoan() {

		System.out.println("LoginAPI_HomeLoan");
	}
	
	@BeforeTest
	public void prerequiste() {
		System.out.println("==TC4_BeforeTest==");
	}
	

}
