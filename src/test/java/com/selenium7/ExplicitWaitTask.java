package com.selenium7;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWaitTask {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");

        //implicit wait
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name=\"email\"]"))
        );

        emailInput.sendKeys("aravindh@gmail.com");
        System.out.println(emailInput.getAttribute("value"));

        System.out.println("Email field is visible and entered successfully");


        //for pratice fluent wait

//        Wait<WebDriver> wait1 = new FluentWait<>(driver)
//                .withTimeout(Duration.ofSeconds(10))
//                .pollingEvery(Duration.ofSeconds(3))
//                .ignoring(NoSuchElementException.class);
//
//        WebElement emailInput1 = (WebElement) wait1.until(
//                i->i.findElements(By.xpath("//input[@name=\"email\"]"))
//        );

    }
}
