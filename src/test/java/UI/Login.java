package UI;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println("login succefful");
		LoginTest();
		LogoutTest();
	}
	@BeforeMethod
	public void connectToDB() {
		System.out.println("DB CONNECTED done");
	}
	@AfterMethod
	public void disconnectToDB() {
		System.out.println("DB DISCONNECTED done");
	}
	@BeforeTest
	public void loginToApplication() {
	
		System.out.println("login to application is done");
	}
	@AfterTest
	public void loginOutApplication() {
		System.out.println("logout	 to application is done");
	}
	@Test(priority=1, description = "thi is login test")
	public static void LoginTest() {
		System.out.println("loggedin");
	}
    @Test
	public static void LogoutTest() {
		System.out.println("loggedout");
	}

	
	
}
