package com.selenium5;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxTest {
    public static void main(String[] args) {

        //Task 2 : checkbox test
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));

        System.out.println("Before selection: " + checkbox.isSelected());

        if (!checkbox.isSelected()){
            checkbox.click();
        }

        if (checkbox.isSelected()){
            System.out.println("Test passed");
        }else {
            System.out.println("Test failed");
        }
    }
}
