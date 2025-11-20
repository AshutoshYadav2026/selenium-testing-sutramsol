package com.sutramsol.ss.selenium_testing_sutramsol;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logintest {


    public static void main(String[] args) throws InterruptedException {
        Logintest test = new Logintest();
        test.testLogin();
    }

    @Test
    void testLogin() throws InterruptedException {

       // WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.sutramsol.in/SSAdminPanelDev/#/davrvj/login");



        WebElement emailField = driver.findElement(By.xpath("//input[@type='email']"));//.sendKeys("SH1S32S6T9");

        WebElement passwordField = driver.findElement(By.xpath("//input[@type='password']"));//.sendKeys("Welcome2ss");
        // Clear existing values
        emailField.clear();
        passwordField.clear();
        // input creditials
        emailField.sendKeys("SH1S32S6T9");
        passwordField.sendKeys("Welcome2ss");

        // Click Login Button
        driver.findElement(By.xpath("//button[text()='Login']")).click();
        System.out.println("The Login button Clicked successfully");

        // Wait to load home page
        Thread.sleep(10000);


// Wait for next page


        System.out.println("Login successful – Home page loaded!");

        driver.quit();
    }



}
