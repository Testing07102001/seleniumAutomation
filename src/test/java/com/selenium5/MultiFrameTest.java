package com.selenium5;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiFrameTest {
    public static void main(String[] args) {

        //Task 3 : Frames
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/nested_frames");

        //main page to top frame
        driver.switchTo().frame("frame-top");

        //Top to Left frame
        driver.switchTo().frame("frame-left");
        System.out.println("Text from Left frame"+ driver.findElement(By.tagName("body")).getText());

        //Note : cant switch to sibilings
        //Left to parent frame
        driver.switchTo().parentFrame();

        //parent to right frame
        driver.switchTo().frame("frame-right");
        System.out.println("Text from Right frame"+ driver.findElement(By.tagName("body")).getText());

        //right to main frame
        driver.switchTo().defaultContent();

        //main to bottom frame
        driver.switchTo().frame("frame-bottom");
        System.out.println("Text from Bottom frame"+ driver.findElement(By.tagName("body")).getText());


    }
}
