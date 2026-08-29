package com.example1.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintAllLinks {
    public static void main(String[] args) {
        // Code to print all links will go here
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/links.php");
        driver.manage().window().maximize();
        driver.findElements(By.tagName(null)); 
    }
}
