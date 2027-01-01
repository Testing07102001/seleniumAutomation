package com.selenium6;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class EmployeeTable {
    public static void main(String[] args) {


        // Task : Count row,column and data

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement bookTable =driver.findElement(By.xpath("//table[@name='BookTable']"));

        List<WebElement> tableRows =bookTable.findElements(By.xpath("//table[@name='BookTable']//tr"));

        for (WebElement i: tableRows){
            System.out.println(i.getText());
        }

        System.out.println("Table row count: "+tableRows.size());
        System.out.println();

        List<WebElement> tableColumn = bookTable.findElements(By.xpath("//table[@name='BookTable']//th"));

        for (WebElement i: tableColumn){
            System.out.println(i.getText());
        }

        System.out.println("Table Column count :"+tableColumn.size());


        List<WebElement> tableData = bookTable.findElements(By.xpath("//table[@name='BookTable']//td"));

        for (WebElement i: tableData){
            System.out.println(i.getText());
        }

        System.out.println("Table data count :"+tableData.size());

    }
}
