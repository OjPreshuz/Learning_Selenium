package com.example1.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import java.util.List;

public class SelectDropdown {
    public static String browser = "chrome";
    public static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {
    //   if (browser.equalsIgnoreCase("chrome")) {
    //         WebDriverManager.chromedriver().setup();
    //         driver = new ChromeDriver();
    //     } else if (browser.equalsIgnoreCase("firefox")) {
    //         WebDriverManager.firefoxdriver().setup();
    //         driver = new FirefoxDriver();
    //     } else if (browser.equalsIgnoreCase("edge")) {
    //         WebDriverManager.edgedriver().setup();
    //         driver = new EdgeDriver();
    //     } else {
    //         System.out.println("Invalid browser specified.");
    //         return;
    //     }  

    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.get("https://practice.expandtesting.com/dropdown#google_vignette");
    driver.manage().window().maximize();
    // WebElement countryDropdown = driver.findElement(By.name("country"));
    // Select select = new Select(countryDropdown);
    // select.selectByValue("AD");
    // Thread.sleep(2000);
    // select.selectByVisibleText("Andorra");
    // Thread.sleep(2000);
    // select.selectByIndex(6);
    // Thread.sleep(2000);
    // driver.close();

    // MULTIPLE SELECT DROPDOWN by using select class "ID"
    WebElement countryDropdown = driver.findElement(By.id("country"));
    Select select = new Select(countryDropdown);
    select.selectByIndex(15);
    Thread.sleep(2000);
    List<WebElement> selectedOptions = select.getAllSelectedOptions();

    for (WebElement option : selectedOptions) {
        System.out.println(option.getText());
    }

    }
}
