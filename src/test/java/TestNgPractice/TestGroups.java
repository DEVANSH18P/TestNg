package TestNgPractice;

import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

import io.cucumber.java.Before;

public class TestGroups {

	@Test (groups= "1")
	public void test1() {
		System.out.println("running group1 test1");
	}
	
	@Test (groups= "1")
	public void test2() {
		System.out.println("running group1 test2");
	}
	
	@Test (groups= "2")
	@BeforeGroups(value = "1")
	public void test3() {
		System.out.println("running group2 test3");
	}
	
	@Test (groups= "2")
	@AfterGroups(value = "1")
	public void test4() {
		System.out.println("running group2 test4");
	}
	@Test (groups= "3")
	public void test5() {
		System.out.println("running group3 test5");
	}
	@Test (groups= "3")
	public void test6() {
		System.out.println("running group3 test6");
	}
}
