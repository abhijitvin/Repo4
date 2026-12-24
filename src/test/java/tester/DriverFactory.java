package tester;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> tdriver=new ThreadLocal<>();

    public static WebDriver setDriver(boolean headless)
    {
        ChromeOptions options=new ChromeOptions();

        if(headless)
        {
           options.addArguments("--Headless=new","--no-sandbox","--disable-dev-shm-usage","--window-size=1920,1080");
        }
        else {
            options.addArguments("--start-maximized");
        }

        WebDriver driver=new ChromeDriver();
        tdriver.set(driver);
       return driver;
    }

    public static WebDriver getDriver()
    {
        return tdriver.get();
    }

    public static void quitDriver()
    {
        WebDriver driver=tdriver.get();
        if(driver !=null)
        {
            driver.quit();
            tdriver.remove();
        }
    }

}
