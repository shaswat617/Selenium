package TestNgScreenShotListener;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static TestNgScreenShotListener.P2BaseClass.closure;
import static TestNgScreenShotListener.P2BaseClass.initialization;

@Listeners(P3CustomListener.class)
public class P1TestClass {
    @BeforeTest
    public void setUp()
    {
        initialization();
    }

    @Test
    public static void testTitle()
    {
        System.out.println("Title verification");
        int i = 0;
        System.out.println(9/i);
    }


    @Test
    public static void logoTest()
    {
        System.out.println("Logo verification");
        int i = 0;
        System.out.println(9/i);
    }


    @Test
    public static void someElementTest()
    {
        System.out.println("Some element verification");
        int i = 0;
        System.out.println(9/i);
    }

    @AfterTest
    public void tearDown()
    {
        closure();
    }
}
