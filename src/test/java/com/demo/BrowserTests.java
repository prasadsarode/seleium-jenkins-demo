package com.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserTests {

    @Test
    public void verifyTitleOnChrome() {
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://google.com");
            Assert.assertTrue(driver.getTitle().contains("Google"), "Chrome title mismatch!");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void verifyTitleOnFirefox() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get("https://google.com");
            Assert.assertTrue(driver.getTitle().contains("Google"), "Firefox title mismatch!");
        } finally {
            driver.quit();
        }
    }
}
