package com.selenium6;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class DynamicWebTable {
    public static void main(String[] args) {

        //Dynamic webtable

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/webtables");

       WebElement table = driver.findElement(By.xpath("//table[@class ='-striped -highlight table table-striped table-bordered table-hover']"));

       //row count
        List<WebElement> tablerows = table.findElements(By.tagName("tr"));

        for (WebElement i: tablerows){
            System.out.println(i.getText());
        }
        System.out.println("Total number of rows: "+tablerows.size());

        //print all records
        List<WebElement> tableData = table.findElements(By.tagName("td"));
        for (WebElement j: tableData) {
            System.out.println(j.getText());
        }

        //search for Cierra in first name
        String email ="";
        for (int i=1; i<tablerows.size();i++){

            List<WebElement> values =tablerows.get(i).findElements(By.tagName("td"));
            if (values.get(0).getText().equals("Cierra")){
                System.out.println("First name :Cierra is found");

                //email search
                email=values.get(3).getText();

                //deleting the record
                tablerows.get(i).findElement(By.xpath("//span[@title='Delete']")).click();
                break;
            }
        }

        //get email id of a specific person
        System.out.println("email of the person we search : "+email);

        //Delete a record and re-count rows
        List<WebElement> afterDeleted  = table.findElements(By.tagName("tr"));
        System.out.println("number of rows after delete "+ afterDeleted.size());


        //add new person
        driver.findElement(By.id("addNewRecordButton")).click();

        driver.findElement(By.id("firstName")).sendKeys("Arun");
        driver.findElement(By.id("lastName")).sendKeys("Kumar");
        driver.findElement(By.id("userEmail")).sendKeys("arun@gmail.com");
        driver.findElement(By.id("age")).sendKeys("25");
        driver.findElement(By.id("salary")).sendKeys("35000");
        driver.findElement(By.id("department")).sendKeys("Testing");

        driver.findElement(By.id("submit")).click();

    }
}
