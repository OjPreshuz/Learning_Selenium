package com.example1.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class PrintAllLinks {
    public static void main(String[] args) {
        // Code to print all links will go here
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/links.php");
        driver.manage().window().maximize();
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total number of links: " + links.size());
        for (int i = 0; i < links.size();  i++ ) {
            System.out.println("Links on page are:" + links.get(i).getText());
            String link = links.get(i).getAttribute("href");
            System.out.println("Link URL is: " + link);
        }
    }
}
