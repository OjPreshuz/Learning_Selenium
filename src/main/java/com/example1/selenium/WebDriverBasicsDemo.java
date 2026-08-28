package com.example1.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.List;
import java.util.Set;

public class WebDriverBasicsDemo {
    public static String browser = "chrome";
    public static WebDriver driver;

    public static void main(String[] args) {
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else {
            System.out.println("Invalid browser specified.");
            return;
        }

        driver.get("https://www.saucedemo.com");
        driver.manage().window().maximize();
        String currentURL = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentURL);
        String currentTitle = driver.getTitle();
        System.out.println("Current Title: " + currentTitle);
        String pageSource = driver.getPageSource();
        System.out.println("Page Source: " + pageSource);
        WebElement userNameField = driver.findElement(By.id("user-name"));
        userNameField.sendKeys("standard_user");
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("secret_sauce");
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();
        List<WebElement> webElements = driver.findElements(By.xpath("//div[@class = 'inventory_list']/div"));
        System.out.println("Number of web elements: " + webElements.size());
        driver.navigate().to("https://www.sugarcrm.com");
        String windowHandle = driver.getWindowHandle();
        System.out.println("Window Handle: " + windowHandle);
        driver.findElement(By.xpath("//*[@id=\"main\"]/div[1]/main/div[2]/div[1]/div[5]/div[1]/a/div[1]/p")).click();
        Set<String> windowHandles = driver.getWindowHandles();
        System.out.println("Window Handles: " + windowHandles);
        // driver.close();
        // driver.navigate().to("https://www.google.com");
        // driver.navigate().back();
        driver.quit();
    }
}
