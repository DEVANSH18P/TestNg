package TestNgPractice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class DataDrivenTesting {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }

    @Test(dataProvider = "loginData")
    public void login(String username, String password)
            throws InterruptedException {

        driver.get("https://practicetestautomation.com/practice-test-login/");

        driver.findElement(By.id("username"))
              .sendKeys(username);

        driver.findElement(By.id("password"))
              .sendKeys(password);

        driver.findElement(By.id("submit"))
              .click();

        System.out.println("Login Attempted with: "
                           + username + " " + password);

        Thread.sleep(2000);
    }

    @DataProvider(name= "loginData")
    public Object[][] data() {

        return new Object[][] {

            {"student", "Password123"},
            {"wronguser", "Password123"},
            {"student", "wrongpass"}

        };
    }

    @AfterClass
    public void closeBrowser() {

        driver.quit();

}
}