package practical9;

import org.testng.annotations.Test;

public class EnabledDisabledDemo36 {
    @Test
    public void enabledTestOne() {
        System.out.println("Executing Enabled Test One.");
    }

    @Test
    public void enabledTestTwo() {
        System.out.println("Executing Enabled Test Two.");
    }
    
    @Test(enabled = false)
    public void disabledTest() {
        System.out.println("This test should not be executed.");
    }
}