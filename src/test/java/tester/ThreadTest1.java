package tester;

import org.testng.annotations.Test;

public class ThreadTest1 extends BaseTest {
  //  private static ThreadLocal<WebDriver> tdriver = new ThreadLocal<>();

 //   WebDriver driver;//= new ChromeDriver();
//    public ThreadTest1(WebDriver driver)
//    {
//       // this.driver=new ChromeDriver();
//       // System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir") + "/src/ChromeDriver/chromedriver.exe");
//    }

//    public void setDriver(WebDriver driver)
//    {
//        tdriver.set(driver);
//    }
//
//    public WebDriver getDriver()
//    {
//        return tdriver.get();
//    }

    @Test
    public void myTest1()
    {

       // driver=new ChromeDriver();
      //  DriverFactory.setDriver(true);
        DriverFactory.setDriver(false).get("https://www.google.com");
       // tdriver.set(driver);
    //    getDriver().get("https://www.google.com");
        System.out.println(DriverFactory.getDriver().getTitle());
      //  getDriver().quit();
    }

    @Test
    public void myTest2()
    {
        //driver=new ChromeDriver();
       // tdriver.set(driver);
      //  getDriver().get("https://www.bing.com");
        //System.out.println(getDriver().getTitle());
       // getDriver().quit();

       // DriverFactory.setDriver(true);
        DriverFactory.setDriver(false).get("https://www.bing.com");
        System.out.println(DriverFactory.getDriver().getTitle());

    }



    //driver.setP
}
