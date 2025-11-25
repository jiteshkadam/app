package practical9;

import org.testng.annotations.Test;

public class PriorityDemo36 {
    @Test(priority = 1)
    public void testSecond() {
        System.out.println("This test should run second.");
    }

    @Test(priority = 2)
    public void testThird() {
        System.out.println("This test should run third.");
    }

    @Test(priority = 0)
    public void testFirst() {
        System.out.println("This test should run first.");
    }
}