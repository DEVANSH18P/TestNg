package TestNgPractice;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertDemo {

    @Test
    public void test() {

        SoftAssert sa = new SoftAssert();

        System.out.println("Logged in");

        sa.assertEquals("google", "google");
        sa.assertNotEquals(10, 20);
        sa.assertTrue(10 > 5);

        sa.assertFalse(10 <5);

        sa.assertNull(null);

        sa.assertNotNull("TCS");
        System.out.println("After Assertion");
        
        String a = new String("Hi");
        String b = new String("Hii");
       // String aa = "Hello";
        //String bb = aa;

     //   sa.assertNotSame(aa, bb);
        sa.assertNotSame(a, b);   // Checks whether both references not  point to SAME object.
        String ab = "Hello";
        String ba = ab;

        sa.assertSame(ab, ba);  //Checks whether both references point to SAME object.
       // Assert.fail();
        
        
        String name = "TCS";

        Assert.assertNotNull(name);
        String namee = null;

        Assert.assertNull(namee);
        
        
        
        
        
        sa.assertAll();
    }
}