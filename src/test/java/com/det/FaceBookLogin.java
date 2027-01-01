package com.det;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBookLogin {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com");
        driver.manage().window().maximize();

//        System.out.println("Title of the page: " + driver.getTitle());
//        System.out.println("url"+ driver.getCurrentUrl());
//        System.out.println("page source"+driver.getPageSource());
//        driver.close();


//        driver.findElement(By.linkText("Create new account")).click();
//        driver.navigate().back();
        WebElement emailElement = driver.findElement(By.id("_R_32ekqtmappb6amH1_"));
//        emailElement.sendKeys("Chennai@gmail.com");
//        driver.findElement(By.name("pass")).sendKeys("Aravindh@123");
//        driver.findElement(By.partialLinkText("Log")).click();
        WebElement spanElement = driver.findElement(By.tagName("span"));
        System.out.println(spanElement.getText());
        System.out.println(spanElement.isDisplayed());
        System.out.println(emailElement.getAttribute("value"));

        //css selector
        WebElement cssEmailElement = driver.findElement(By.cssSelector("#_R_32ekqtmappb6amH1_"));
        System.out.println(cssEmailElement.getAttribute("value"));
        driver.findElement(By.cssSelector("input[name='pass']")).sendKeys("Aravindh@123");
//        driver.findElement(By.cssSelector("input[id='_R_33ekqtmappb6amH1_']")).sendKeys("Aravindh@123");
        driver.findElement(By.cssSelector("input#_R_32ekqtmappb6amH1_")).sendKeys("Chennai@gmail.com");

        //xpath
        WebElement xpathEmailElement1 = driver.findElement(By.xpath("//input[@id='_R_32ekqtmappb6amH1_']"));
        System.out.println(xpathEmailElement1.getAttribute("value"));

        WebElement xpath2 =  driver.findElement(By.xpath("//span[text()='Forgotten password?']"));
        System.out.println(xpath2.getText());
//        xpath2.click();
        WebElement xpath3 = driver.findElement(By.xpath("//span[contains(text(),'Forgotten password?')]"));
        System.out.println(xpath3.getText());
    }
}
