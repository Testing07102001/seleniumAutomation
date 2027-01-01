package com.selenium4;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class ScreenShotsTasks {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();


        //Task 1
//        driver.get("https://www.google.com/");
//        TakesScreenshot ts = (TakesScreenshot) driver;
//        File source = ts.getScreenshotAs(OutputType.FILE);
//        File destination = new File("D:\\selenium practice area\\SeleniumDependency\\target\\Google.png");
//         FileHandler.copy(source, destination);

        //Task 2

        driver.get("https://www.facebook.com");
        WebElement email = driver.findElement(By.name("email"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].setAttribute('value','aravindh')", email); //value is disappearing in the input box of email field
        Object value = js.executeScript("return arguments[0].getAttribute('value')", email);
        System.out.println(value);

        WebElement passField = driver.findElement(By.name("pass"));
        js.executeScript("arguments[0].value='Aravindh@123'", passField);
        Object passValue = js.executeScript("return arguments[0].value", passField);
        System.out.println(passValue);

        WebElement loginButton = driver.findElement(By.xpath("//span[text()='Log in']"));
        js.executeScript("arguments[0].click()", loginButton);

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File destination = new File("D:\\selenium practice area\\SeleniumDependency\\target\\login.png");
        FileHandler.copy(source, destination);

    }
}
