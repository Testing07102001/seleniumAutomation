package com.det;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartHome {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver1 = new ChromeDriver();
//        WebDriver driver2= new ChromeDriver();

        //for separate windows we can use two drivers and open two different websites in them
//        driver1.get("https://www.flipkart.com/");
//        driver2.get("https://www.amazon.com/");
//        driver1.manage().window().maximize();
//        driver2.manage().window().maximize();
//        System.out.println(driver1.getCurrentUrl());
//        System.out.println(driver1.getTitle());
//        System.out.println(driver1.getPageSource());
//        System.out.println(driver2.getCurrentUrl());
//        System.out.println(driver2.getTitle());
//        System.out.println(driver2.getPageSource());


        //for single window we can use one driver and use navigate to different websites in the same window
        driver1.get("https://www.flipkart.com/");
        driver1.navigate().to("https://www.amazon.com/");
        driver1.manage().window().maximize();
        System.out.println(driver1.getWindowHandle());

        System.out.println(driver1.getWindowHandles());
        driver1.manage().window().maximize();
        driver1.navigate().back();
        driver1.navigate().forward();
        driver1.navigate().refresh();
//        driver1.manage().window().minimize();
//        driver1.close();
//        driver1.quit();


        //second tab
//        driver1.switchTo().newWindow(WindowType.TAB);
//        driver1.get("https://www.amazon.in");
//        driver1.quit();

        //Hi i made a change in user1 branch

    }

}
