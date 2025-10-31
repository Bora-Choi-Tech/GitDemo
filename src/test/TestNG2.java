package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG2 {

	@Test(groups= {"Smoke"})
	public void Test2_1() {

		System.out.println("Test2_1");
	}
	
	@Test(enabled=true)
	public void Test2_2() {

		System.out.println("Test2_2");
	}
	
	@BeforeTest
	public void prerequiste() {
		System.out.println("==TC2_BeforeTest==");
	}
	
	
	
}
