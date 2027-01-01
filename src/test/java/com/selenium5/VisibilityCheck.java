package com.selenium5;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityCheck {
    public static void main(String[] args) throws InterruptedException {

        //Task 1 : WebElement Visibility Validation

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://cgttech.in/index.php");

        Thread.sleep(8000);

        driver.findElement(By.xpath("(//button[contains(text(),'Login')])[2]")).click();

        Thread.sleep(5000);

        System.out.println(driver.findElement(By.id("loginBtn")).isDisplayed());

        System.out.println(driver.findElement(By.id("loginBtn")).isEnabled());

        System.out.println(driver.findElement(By.id("rememberMe")).isSelected());







    }
}
