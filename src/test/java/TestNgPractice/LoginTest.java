package TestNgPractice;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.cucumber.java.Before;

public class LoginTest {
//	 @BeforeTest
//	    public void connectToDB() {
//
//	        System.out.println("DB Connection is done");
//	    }
//
//	    @BeforeMethod
//	    public void beforeMethod() {
//
//	        System.out.println("Before Method");
//	    }
//
  @Test(priority = 1)
  @BeforeSuite
	    public void login() {

	        System.out.println("Logged in");
    }
//
	    @Test(priority = 3)
	    @AfterSuite
	    public void logout() {

	        System.out.println("Logged out successfully");
	    }
//
//	    @AfterMethod
//	    public void afterMethod() {
//
//	        System.out.println("After Method");
//	    }
//
//	    @AfterTest
//	    public void disconnectToDB() {
//
//	        System.out.println("DB DISCONNECTED");
//	    }
@Test(priority = 2)
	public void payment () {
		System.out.println("payment done ");
	}
}
