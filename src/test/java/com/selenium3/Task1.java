package com.selenium3;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Task1 {
    public static void main(String[] args) throws InterruptedException, AWTException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.com/");
        Actions action = new Actions(driver);

        Thread.sleep(6000);

        WebElement element2 = driver.findElement(By.xpath("//input[@data-action-type='DISMISS']"));

        System.out.println(element2.isDisplayed());

        element2.click();

        Thread.sleep(2000);

        WebElement element1 = driver.findElement(By.id("nav-link-accountList"));

        System.out.println(element1.getText());

        action.moveToElement(element1).perform();

        //Task 2
//        driver.switchTo().newWindow(WindowType.TAB);

//        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
//        WebElement element4 = driver.findElement(By.xpath("//span[text()='right click me']"));
//        action.contextClick(element4).perform();

        //Task 3
//        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
//        WebElement element5 = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
//        action.doubleClick(element5).perform();

        //Task 4
//        driver.get("https://demoqa.com/droppable");
//        WebElement element6 = driver.findElement(By.xpath("//div[@id='draggable']"));
//        WebElement dropArea = driver.findElement(By.xpath("(//div[@id='droppable'])[1]"));
////        WebElement dropArea = driver.findElement(By.xpath("//p[text()='Drop Here']"));
//        Thread.sleep(2000);
//        action.dragAndDrop(element6, dropArea).perform();
//        System.out.println(element6.getText());
//        System.out.println(dropArea.getText());


        //Task 5
//        driver.switchTo().newWindow(WindowType.TAB);
//        driver.get("https://www.google.com/");
////        WebElement element7 = driver.findElement(By.xpath("//textarea[@name='q']"));
//        WebElement element7 = driver.findElement(By.name("q"));
//        element7.sendKeys("Career Guidance Technologies");
//        Robot robot = new Robot();
//        robot.delay(1000);
//        robot.keyPress(KeyEvent.VK_CONTROL);
//        robot.keyPress(KeyEvent.VK_A);
//        robot.keyRelease(KeyEvent.VK_A);
//        robot.keyRelease(KeyEvent.VK_CONTROL);
    }
}
