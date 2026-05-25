	package UI;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class VerifyTitle {
@Test
	public void titleTest() {
	SoftAssert softassert= new SoftAssert();
	String actualTitle ="Electronics, Cars, Fashion, Collectibles & More | eBay";
		WebDriverManager.chromedriver().setup();
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://WWW.ebay.com/");
	String expectedTitle= driver.getTitle();
	softassert.assertEquals(actualTitle, expectedTitle)	;
	String ActualclassName = "flex flex-col defaultGap";
	String ExpectedClassName= driver.findElement(By.xpath("//*[@id=\"mainContent\"]/div[1]/div")).getAttribute("class");
	
	softassert.assertEquals(ActualclassName, ExpectedClassName,"failed" );
	
	softassert.assertAll();
	driver.close();
}
    //	String expectedTitle = driver.
}
