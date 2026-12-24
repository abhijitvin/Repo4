package tester;

import org.testng.annotations.Test;

public class TestHeadlessMode extends BaseTest {

//    private static ThreadLocal<WebDriver> tdriver=new ThreadLocal<>();
//    WebDriver driver;
//    ChromeOptions options;
//    @BeforeMethod
//    public void setUp() {
//
//         options = new ChromeOptions();
//    }
//
//
//     public void setDriver(WebDriver driver)
//    {
//      tdriver.set(driver);
//    }
//
//
//    public WebDriver getDriver()
//    {
//    return tdriver.get();
//    }


    @Test(priority = 1)
    public void testHeadedMode()
    {
//        driver =new ChromeDriver();
//        tdriver.set(driver);
        DriverFactory.setDriver(true).get("https://www.amazon.in/");;
        System.out.println(DriverFactory.getDriver().getTitle());

        System.out.println("Headed Mode Executed - Test Pass");
       // getDriver().close();
    }

    @Test(priority = 0)
    public void testHeadlessMode()
    {
//        options.addArguments("--Headless");
//        driver=new ChromeDriver(options);
//        tdriver.set(driver);
        DriverFactory.setDriver(true).get("https://www.amazon.in/");;
       // DriverFactory.getDriver()
        System.out.println(DriverFactory.getDriver().getTitle());
        System.out.println("Headless Mode Executed - Test Pass");

    }


}
