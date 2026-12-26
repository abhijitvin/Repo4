package tester;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> tdriver=new ThreadLocal<>();

    public static WebDriver setDriver(boolean runHeadless)
    {
        // GitHub Actions sets CI=true automatically, so the pipeline always runs headless
        //boolean runHeadless = headless || "true".equalsIgnoreCase(System.getenv("CI"));
        ChromeOptions options=new ChromeOptions();

        if(runHeadless)
        {
           options.addArguments("--headless=new"); //,"--no-sandbox","--disable-dev-shm-usage","--window-size=1920,1080");
        }
        else {
            options.addArguments("--start-maximized");
        }

        WebDriver driver=new ChromeDriver(options);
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
            driver.close();
            tdriver.remove();
        }
    }

}
