package test;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class TestNG3 {
	
	@Parameters({"URL"})
	
	@Test(groups= {"Smoke"})
	public void Weblogin_CarLoan(String urlname) {

		System.out.println("Weblogin_CardLoan!!!");
		System.out.println("*****urlname:" + urlname);
	}
	
	@Test(dependsOnMethods= {"Weblogin_CarLoan", "APILoginAPI_CarLoans"})
	public void MobileLogin_CarLoan() {

		System.out.println("MobileLogin_CarLoan~~~~~~~~");
	}
	
	@Test(dataProvider = "getData")
	public void MobileLogout_CarLoan(String username, String password) {

		System.out.println("MobileLogout_CarLoan");
		System.out.println("##Username :" + username + "  ##Password :" + password);
	}
	
	@Test
	public void APILoginAPI_CarLoan() {

		System.out.println("APILoginAPI_CarLoan");
	}
	
	@Test
	public void APILoginAPI_CarLoans() {

		System.out.println("APILoginAPI_CarLoans!!!");
	}
	
	@BeforeTest
	public void prerequiste() {
		System.out.println("==TC3_BeforeTest==");
	}
	
	@AfterTest
	public void aftercheck() {
		System.out.println("==TC3_AfterTest==");
	}
	
	@BeforeSuite
	public void bfsuite() {
		System.out.println("==TC3_BeforeSuite==");
	}
	
	@AfterSuite
	public void atsuite() {
		System.out.println("==TC3_AfterSuite==");
	}
	
	@DataProvider()
	public Object[][] getData() {
		//1st combination = username + password - good credit history
		//2nd - username passsword - no credit history
		//3rd - fraudelent credit history
		Object[][] data = new Object[3][2];
		data[0][0] = "first user";
		data[0][1] = "first password";
		
		data[1][0] = "second user";
		data[1][1] = "second password";
		
		data[2][0] = "third user";
		data[2][1] = "third password";
		
		return data;
	}
	

}
