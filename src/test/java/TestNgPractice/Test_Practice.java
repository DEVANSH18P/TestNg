package TestNgPractice;

import org.testng.annotations.Test;

public class Test_Practice {
	
	@Test
	public void login () {
		System.out.println("logged in");
		
	}
	
	@Test(enabled = true)
	public void payment () {
		System.out.println("payment done ");
		
	}

}
