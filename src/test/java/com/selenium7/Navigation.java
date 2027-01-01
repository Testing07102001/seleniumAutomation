package com.selenium7;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation {

    public static void main(String[] args) {

        //Task : navigation commands

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");
        String firstPageTitle =driver.getTitle();
        String firstUrl = driver.getCurrentUrl();

        driver.findElement(By.xpath("//span[contains(text(),\"Create new account\")]")).click();
        String secondTitle = driver.getTitle();
        String secondUrl = driver.getCurrentUrl();
        driver.navigate().back();

        //verify firstpage
        System.out.println("firstpage ?: "+driver.getCurrentUrl().equals(firstUrl));

        // go forawrd and verify second page title
        driver.navigate().forward();
        System.out.println("secondPage ?: "+driver.getTitle().equals(secondTitle));

        //reload
        driver.navigate().refresh();
        System.out.println("after refresh same ?: "+driver.getCurrentUrl().equals(secondUrl));



    }
}
