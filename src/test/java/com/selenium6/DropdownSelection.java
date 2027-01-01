package com.selenium6;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownSelection {
    public static void main(String[] args) throws InterruptedException {

        //Task 1 : dropdown selection

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement country = driver.findElement(By.id("country"));

        Select select = new Select(country);

        select.selectByValue("india");

        Thread.sleep(2000);

        select.selectByVisibleText("United States");

        Thread.sleep(2000);

        select.selectByIndex(1);
    }
}
