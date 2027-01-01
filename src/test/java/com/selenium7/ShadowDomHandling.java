package com.selenium7;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDomHandling {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://selectorshub.com/iframe-in-shadow-dom/");

        WebElement host = driver.findElement(By.id("userName"));

//       SearchContext root =host.getShadowRoot();
//
//       WebElement nameInput =root.findElement(By.id("kils"));
//
//       nameInput.sendKeys("aravindh");


        //using Javascriptexecutor

        JavascriptExecutor js = (JavascriptExecutor) driver;
        Thread.sleep(3000);
        WebElement rootelement = (WebElement) js.executeScript("return arguments[0].shadowRoot.querySelector('#kils');", host);

        js.executeScript("arguments[0].value='aravindh'", rootelement);
        Thread.sleep(3000);
        System.out.println(js.executeScript("arguments[0].value",rootelement));

    }
}
