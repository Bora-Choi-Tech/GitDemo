package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

//git commit3 
public class TestNG1 {

	
	@Parameters({"URL", "APIKey/username"})
	@Test(groups= {"Smoke"})
	public void Test1_1(String urlname, String key) {

		System.out.println("Test1_1");
		System.out.println("*****urlname:" + urlname + "  apikey: " +key);
	}
	
	@Test
	public void Test1_2() {
		System.out.println("Test1_2");	
	//commit3 - develop branch
	}
	
	@BeforeTest
	public void prerequiste() {
		System.out.println("==TC1_BeforeTest==");
	}
	
	@AfterTest
	public void aftercheck() {
		System.out.println("==TC1_AfterTest==");
	}
	
	@BeforeMethod
	public void bfmethod() {
		System.out.println("******BeforeMethod******");
	}
	
	@AfterMethod
	public void atmethod() {
		System.out.println("******AfterMethod******");
	}
	
	@BeforeClass
	public void bfclass() {
		System.out.println("@@@@BeforeClass@@@@");
	}
	
	@AfterClass
	public void atclass() {
		System.out.println("@@@@AfterClass@@@@");
	}
	
	@BeforeSuite
	public void bfsuite() {
		System.out.println("==TC1_BeforeSuite==");
	}
	
}
