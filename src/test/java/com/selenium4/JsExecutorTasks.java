package com.selenium4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class JsExecutorTasks {

    public static void main(String[] args) throws InterruptedException {

//        //Task 1
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        Actions actions = new Actions(driver);
//        driver.get("https://www.facebook.com");
//        WebElement email = driver.findElement(By.name("email"));
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        actions.sendKeys(email,"aravindh").perform();
////        js.executeScript("arguments[0].setAttribute('value','aravindh')", email); //value is disappearing in the input box of email field
////        Object value = js.executeScript("return arguments[0].getAttribute('value')", email);
////        System.out.println(value);
//
//        WebElement passField = driver.findElement(By.name("pass"));
////        js.executeScript("arguments[0].value='Aravindh@123'", passField);
////        passField.sendKeys("Aravindh@123");
//        actions.sendKeys(passField, "Aravindh@123").perform();

//        Object passValue = js.executeScript("return arguments[0].value", passField);
//        System.out.println(passValue);

//        WebElement loginButton = driver.findElement(By.xpath("//span[text()='Log in']"));
//        js.executeScript("arguments[0].click()", loginButton);


        //Task 2
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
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

        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

        WebElement englishlink = driver.findElement(By.xpath("//span[text()='English (UK)']"));

        js.executeScript("arguments[0].scrollIntoView(true)", englishlink);
        Thread.sleep(2000);
        js.executeScript("window.scrollTo(0, 0);");

    }
}
