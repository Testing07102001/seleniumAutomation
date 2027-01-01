package com.selenium6;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class WebTableStatic {
    public static void main(String[] args) throws InterruptedException {

        // Task : Count row,column , data and Fetch Book Name where Author = Amit and Print only Price column values


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement bookTable =driver.findElement(By.xpath("//table[@name='BookTable']"));

        List<WebElement> tableRows =bookTable.findElements(By.xpath("//table[@name='BookTable']//tr"));

        System.out.println("Table Rows");
        for (WebElement i: tableRows){
            System.out.println(i.getText());
        }

        System.out.println("Table row count: "+tableRows.size());
        System.out.println();


        List<WebElement> tableColumn = bookTable.findElements(By.xpath("//table[@name='BookTable']//th"));

        System.out.println("Table Column");
        for (WebElement i: tableColumn){
            System.out.println(i.getText());
        }

        System.out.println("Table Column count :"+tableColumn.size());
        System.out.println();


        List<WebElement> tableData = bookTable.findElements(By.xpath("//table[@name='BookTable']//td"));

        System.out.println("Table Data");
        for (WebElement i: tableData){
            System.out.println(i.getText());
        }

        System.out.println("Table data count :"+tableData.size());
        System.out.println();

        // Fetch books written by Amit
        System.out.println("Books written by Amit");

        boolean found = false;

        for (int i = 1; i < tableRows.size(); i++) {

            List<WebElement> values = tableRows.get(i).findElements(By.tagName("td"));

            if (values.get(1).getText().equals("Amit")) {

                System.out.println(values.get(0).getText());
            }
            if (values.get(0).getText().equals("Learn Java")){
                found=true;
            }
        }

        //verify learn java is present
        System.out.println("is learn java present :"+found);

        //Print only Price column values
        System.out.println("Book Price only");

        for (int i=1;i<tableRows.size();i++){
            List<WebElement> values = tableRows.get(i).findElements(By.tagName("td"));

            System.out.println(values.get(3).getText());

        }



    }
}
