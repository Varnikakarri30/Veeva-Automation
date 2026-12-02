package org.example.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MultipleBrowsers {

    public static void main(String[] args) {

        // Chrome Browser
        WebDriver driver1 = new ChromeDriver();

        driver1.get("https://www.google.com");

        System.out.println("Chrome Title: " + driver1.getTitle());


        // Edge Browser
        WebDriver driver2 = new EdgeDriver();

        driver2.get("https://www.google.com");

        System.out.println("Edge Title: " + driver2.getTitle());


        // Firefox Browser
        WebDriver driver3 = new FirefoxDriver();

        driver3.get("https://www.google.com");

        System.out.println("Firefox Title: " + driver3.getTitle());


        // Close all browsers
        // driver1.quit();
        // driver2.quit();
        // driver3.quit();

    }
}