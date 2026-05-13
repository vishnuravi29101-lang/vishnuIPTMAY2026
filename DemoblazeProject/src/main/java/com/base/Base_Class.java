package com.base;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


    public abstract class Base_Class {
        public static WebDriver driver;

        //BROWSER LAUNCH
        protected static WebDriver launchBrowser(String browserName) {
            try {
                if (browserName.equalsIgnoreCase("chrome")) {
                    driver = new ChromeDriver();
                } else if (browserName.equalsIgnoreCase("firefox")) {
                    driver = new FirefoxDriver();
                } else if (browserName.equalsIgnoreCase("edge")) {
                    driver = new EdgeDriver();
                }
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING BROWSER LAUNCH");
            }
            driver.manage().window().maximize();
            return driver;
        }
    }

