package com.selenium5;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class BrowserWindowTest {
    public static void main(String[] args) {


        //Task 4: windowHandles

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.google.com/");
        String parentWindow = driver.getWindowHandle();

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.flipkart.com/");

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.amazon.in/");

        Set<String> windowIds= driver.getWindowHandles();

        for (String i : windowIds){
            driver.switchTo().window(i);

            System.out.println("window title "+ driver.getTitle());
            System.out.println("window id "+ driver.getWindowHandle());
            System.out.println();
        }
        driver.switchTo().window(parentWindow);




    }
}
