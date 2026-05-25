package TestNgPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionss {

@Test
	public void Tesst() {
		System.out.println("logged in");
	
		Assert.assertEquals("Google", "Google");
		
		System.out.println("logged out");
		
	}
	
	
	 
}
