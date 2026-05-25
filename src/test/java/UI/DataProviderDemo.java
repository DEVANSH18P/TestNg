package UI;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderDemo {
	@Test(dataProvider = "dataset1")
	public void test1(String username, String password, String test) {
	  WebDriverManager.chromedriver().setup();
	  ChromeDriver driver = new ChromeDriver();
	  driver.get("https://WWW.saucedemo.com/");
	  driver.findElement(By.id("user-name")).sendKeys(username);
	  driver.findElement(By.id("password")).sendKeys(password);
	  driver.findElement(By.id("login-button")).click();
	  driver.close();
	  
		
	//	System.out.println(username + " "+ password+" "+ test);
		
		
	}
	/*@Test(dataProvider = "dataset")
	public void test(String username, String password) {
			System.out.println(username + " "+ password);
	}*/
	@DataProvider
	public Object[][]dataset1()
	{
		return new Object[][] {
			{"standard_user","secret_sauce","test"},
			{"problem_user","secret_sauce","test1"},
			{"error_user","secret_sauce","test2"}
		};
	}
	
	/*@DataProvider
	public Object[][] dataset(){
		
		Object[][] dataset = new Object[4][2];
		
		dataset[0][0] = "user1";
		dataset[0][1]= "pass1";
		dataset[1][0] = "user2";
		dataset[1][1]= "pass2";
		dataset[2][0] = "user3";
		dataset[2][1]= "pass3";
		dataset[3][0] = "user4";
		dataset[3][1]= "pass4";
		
		return dataset;
	}*/

}
