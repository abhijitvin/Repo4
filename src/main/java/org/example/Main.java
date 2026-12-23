package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Timer;
import java.util.concurrent.TimeUnit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        //src/ChromeDriver/chromedriver.exe
        try {
            WebDriver driver = new ChromeDriver();
            WebDriverWait explicitwait=new WebDriverWait(driver,Duration.ofSeconds(10));

            System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/ChromeDriver/chromedriver.exe");

            driver.get("https://www.saucedemo.com/");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}