package com.example1.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class AutoSuggestionDropDown {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.makemytrip.global/?cc=ng");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Close the login popup if it appears
        try {
            WebElement closeBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.className("commonModalClose"))
            );
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No login popup appeared, continuing...");
        }

        // Now interact with the "From" field
        WebElement fromElement = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='From']"))
        );
        fromElement.click();
        fromElement.sendKeys("New Delhi, India");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("react-autosuggest__suggestion")));
        fromElement.sendKeys(Keys.ARROW_DOWN);
        fromElement.sendKeys(Keys.ENTER);
    }
}