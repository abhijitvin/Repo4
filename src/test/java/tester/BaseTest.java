package tester;

import org.testng.annotations.AfterMethod;

public class BaseTest {
    @AfterMethod(alwaysRun = true)
    public void tearDown()
    {
        DriverFactory.quitDriver();
    }
}
