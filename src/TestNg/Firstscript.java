package TestNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Firstscript {
//	@BeforeSuite
//	public void testBeforeSuite() {
//		System.out.println("Before Suite");
//		
//	}
//	@AfterSuite
//	public void testAfterSuite() {
//		System.out.println("After suite");
//	}
//	
//	@AfterTest
//	public void testAfterTest() {
//		System.out.println("After test");
//	}
//	@BeforeTest
//	public void testBeforeTest() {
//		System.out.println("Before test");
//	}
	@BeforeClass
	public void testBeforeclass() {
		System.out.println("before class");
		
	}
	@AfterClass
	public void testAfterclass() {
		System.out.println("after class");
	}
	@BeforeMethod
	public void testBeforeMethod() {
		System.out.println("before method");
	}
	@AfterMethod
	public void testAfterMethod() {
		System.out.println("after method");
	}
	
  @Test()
  public void C_method() {
	  
	  System.out.println("Method C");
  }  
  @Test()
	public void B_method() {
		System.out.println("Method B");
	}
  @Test()
	public void A_method() {
		
		System.out.println("Method A");
  }
}
