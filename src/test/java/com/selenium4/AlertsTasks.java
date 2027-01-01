package com.selenium4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsTasks {

    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //Task 1
//        driver.get("https://demoqa.com");
//        driver.findElement(By.xpath("//h5[text()=\"Alerts, Frame & Windows\"]")).click();
//        Thread.sleep(2000);
//        driver.findElement(By.xpath("//span[text()=\"Alerts\"]")).click();
//        Thread.sleep(2000);
//        driver.findElement(By.id("confirmButton")).click();
//        Thread.sleep(2000);
//        Alert alert = driver.switchTo().alert();
//        alert.accept();
//        System.out.println(driver.findElement(By.id("confirmResult")).getText());


        //Task 2
//        driver.get("https://demoqa.com");
//        driver.findElement(By.xpath("//h5[text()=\"Alerts, Frame & Windows\"]")).click();
//        Thread.sleep(2000);
//        driver.findElement(By.xpath("//span[text()=\"Alerts\"]")).click();
//        Thread.sleep(2000);
//        driver.findElement(By.id("confirmButton")).click();
//        Thread.sleep(2000);
//        Alert alert = driver.switchTo().alert();
//        alert.dismiss();
//        String result = driver.findElement(By.id("confirmResult")).getText();
//        if (result.equals("You selected Cancel")) {
//            System.out.println("Test Passed");
//        } else {
//            System.out.println("Test Failed");
//        }


        //Task 3
        driver.get("https://demoqa.com");
        driver.findElement(By.xpath("//h5[text()=\"Alerts, Frame & Windows\"]")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()=\"Alerts\"]")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("promtButton")).click();
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();
        String name="aravindh";
        alert.sendKeys(name);
        Thread.sleep(2000);
        System.out.println(alert.getText()); // why value not entered in the input box of alert
        alert.accept();
        String result = driver.findElement(By.id("promptResult")).getText();
        if (result.equals("You entered "+name)) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }

    }
}
