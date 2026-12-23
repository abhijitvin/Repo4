package Tester;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UserLoginBase {

    public static WebDriver driver;

    public UserLoginBase()
    {
        this.driver= new ChromeDriver();

        //System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir") + "/src/ChromeDriver/chromedriver.exe");

    }   

    public static void NavigateToLoginPage(String url) throws Exception
    {
        driver.get(url);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    public static void LoginVerify(String username, String password)
    {

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        WebElement usernameText= driver.findElement(By.xpath("//input[@id='user-name']"));
        WebElement passwordText =driver.findElement(By.xpath("//input[@id='password']"));
       // WebElement usernameCSS=driver.findElement(By.cssSelector("#ti6dpd"));
        usernameText.sendKeys(username);
        passwordText.sendKeys(password);

          WebElement submitButton =driver.findElement(By.xpath("//*[@id='login-button']"));
      //  WebElement userText =driver.findElement(By.xpath("//input[@id='user-name']"));
      //  JavascriptExecutor jse= (JavascriptExecutor)driver;

    //    jse.executeScript("arguments[0].value('weer')", userText);

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
        //submitButton.click();


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait2= new WebDriverWait(driver,Duration.ofSeconds(10));

//        wait.until(ExpectedConditions.elementToBeClickable(userText));
//        userText.click();


    }

    public static void scrollDownTillItem() throws Exception
    {
        WebDriverWait waittillRedAdded= new WebDriverWait(driver,Duration.ofSeconds(5));
        WebElement redTshirt=driver.findElement(By.xpath("//*[contains(@id,\"shirt-(red)\")]"));
        JavascriptExecutor jse= (JavascriptExecutor)(driver) ;
        waittillRedAdded.until(ExpectedConditions.elementToBeClickable(redTshirt));
        jse.executeScript("arguments[0].scrollIntoView(true);",redTshirt);

        Actions act=new Actions(driver);
        act.keyDown(Keys.CONTROL).click(redTshirt).perform();

        //redTshirt.click();
        driver.switchTo().newWindow(WindowType.TAB);
        System.out.println("Switched to new window");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        handleMultipleWindows();

    }

    public static void handleMultipleWindows()
    {
//        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.elementToBeClickable());

//        Set<String> windowHandles=driver.getWindowHandles();
//        List<String> windowList =new ArrayList<>(windowHandles);
        List<String> windowList=new ArrayList<>(driver.getWindowHandles());

       // driver.switchTo().window(windowList.get(1));

        driver.switchTo().window(windowList.get(0));

        System.out.println("Switched to Main window back");

    }

    public static void HandleWindows()
    {
        WebElement redTshirt=driver.findElement(By.xpath("//*[contains(@id,\"shirt-(red)\")]"));
        Set<String> windowsHandles =driver.getWindowHandles(); // Allows only unique values + order is not confirmed
        List<String> handles=new ArrayList<>(windowsHandles); // Allows duplicate values + in fifo sequence

        driver.switchTo().window(handles.get(0));


        Actions act=new Actions(driver);
        act.keyDown(Keys.CONTROL).click(redTshirt).perform();
    }
}
