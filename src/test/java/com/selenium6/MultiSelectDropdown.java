package com.selenium6;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class MultiSelectDropdown {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement colors = driver.findElement(By.id("colors"));
        Select select = new Select(colors);

        System.out.println(select.isMultiple());

        select.selectByVisibleText("Red");
        select.selectByVisibleText("Blue");
        select.selectByVisibleText("Green");

        List<WebElement> selectedOptions = select.getAllSelectedOptions();
        for (WebElement i : selectedOptions){
            System.out.println(i.getText());
        }

        System.out.println("first selected value before deselect: "+select.getFirstSelectedOption().getText());
        select.deselectByIndex(0);
        select.deselectByVisibleText("Blue");
        select.deselectAll();

    }
}
