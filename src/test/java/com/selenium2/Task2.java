package com.selenium2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.goibibo.com/");

        // 1. ID
        WebElement from = driver.findElement(By.id("fromCity"));
        System.out.println(from.getAttribute("value"));

        // 2. Name
        WebElement phone = driver.findElement(By.name("phone"));
        System.out.println(phone.getAttribute("type"));

        // 3. ClassName
        WebElement classElement = driver.findElement(
                By.className("fsw_inputField"));
        //will get the first input
        System.out.println(classElement.getAttribute("value"));

        // 4. XPath
        WebElement heading = driver.findElement(
                By.xpath("//input[@id ='toCity']"));
        System.out.println(heading.getAttribute("value"));

        // 5. LinkText
        WebElement hotels = driver.findElement(
                By.linkText("Hotels"));
        System.out.println(hotels.getText());

        // 6. PartialLinkText
        WebElement trains = driver.findElement(
                By.partialLinkText("Train"));
        System.out.println(trains.getText());

        // 7. TagName
        WebElement tagElement = driver.findElement(By.tagName("h1"));
        System.out.println(tagElement.getText());

        // 8. CSS Selector
        WebElement destination = driver.findElement(
                By.cssSelector("#toCity"));
        System.out.println(destination.getAttribute("value"));


    }
}
