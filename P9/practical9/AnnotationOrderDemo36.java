package practical9;

import org.testng.annotations.*;

public class AnnotationOrderDemo36 {
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Executing Before Suite");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Executing Before Test");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Executing Before Class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Executing Before Method");
    }

    @Test
    public void actualTest() {
        System.out.println("Executing The Actual Test Method");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("Executing After Method");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("Executing After Class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("Executing After Test");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("Executing After Suite");
    }
}