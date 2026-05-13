package com.base;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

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
        //URL LAUNCH
        protected static void launchUrl(String url) {
            try {
                driver.get(url);
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING URL LAUNCH");
            }
        }
        //PASS INPUT
        protected static void passInput(WebElement element,String value){
            try{
                element.sendKeys(value);
            }catch (Exception e){
                Assert.fail("ERROR : OCCURE VALUE PASSING");
            }
        }
        //clickOnElement
        public static void clickOnElement(WebElement element) {
            try {
                element.click();
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURRED DURING CLICK ACTION");
            }
        }
        //windowHandling
        protected  static  void windowHandling(int number){
            try{
                List<String >allWindow = new ArrayList<>(driver.getWindowHandles());
                driver.switchTo().window(String.valueOf(allWindow));
            }catch (Exception e){
                Assert.fail("ERROR : OCCUR DURING HANDLING");
            }
        }
        //BrowserTermination
        protected static void browserTermination() {
            try {
                driver.quit();
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURRED DURING BROWSER TERMINATION");
            }
        }
        //selectOptions
        protected  static  void selectOptions(WebElement element, String type, String value){
            try{
                Select select = new Select(element);
                boolean multiple = select. isMultiple();
                System.out.println(multiple);
                if(type.equalsIgnoreCase("TEXT")){
                    select.selectByVisibleText(value);
                } else if (type.equalsIgnoreCase("INDEX")){
                    select.selectByIndex(Integer.parseInt(value));
                } else if (type.equalsIgnoreCase("VALUE")) {
                    select.selectByValue(value);
                }
            }catch (Exception e){
                Assert.fail("ERROR : OCCURE DURING VALUE SELECTON");
            }
        }
        //deselect options
        protected  static  void deSelectOptions(WebElement element, String type, String value){
            try{
                Select select = new Select(element);
                boolean multiple = select. isMultiple();
                System.out.println(multiple);
                if(type.equalsIgnoreCase("TEXT")){
                    select.deselectByVisibleText(value);
                } else if (type.equalsIgnoreCase("INDEX")){
                    select.deselectByIndex(Integer.parseInt(value));
                } else if (type.equalsIgnoreCase("VALUE")) {
                    select.deselectByValue(value);
                }
            }catch (Exception e){
                Assert.fail("ERROR : OCCURE DURING VALUE DESELECTON");
            }
        }
        //navigateto
        protected static void navigateto(String url){
            try{
                driver.navigate().to(url);
            }catch (Exception e){
                Assert.fail("ERROR: OCCUR DURING NAVIGATING TO URL");
            }
        }
        //navigateback

    protected static void navigateBack(){
        try{
            driver.navigate().back();
        }catch (Exception e){
            Assert.fail("ERROR: OCCUR DURING NAVIGATE BACK");
        }
}

    //NAVIGATE FORWARD
    protected static void navigateForward() {
        try {
            driver.navigate().forward();
        } catch (Exception e) {
            Assert.fail("ERROR: OCCUR DURING NAVIGATE FORWARD");
        }
    }
    //refreshPage
    protected static void refreshPage(){
            try{
                driver.navigate().refresh();
            }catch(Exception e){
              Assert.fail("ERROR: OCCUR DURING REFRESHING PAGE");
        }
    }
    //Accept alert
    protected static void acceptAlert(){
            try{
                Alert a = driver.switchTo().alert();
                a.accept();
            }catch(Exception e){
                Assert.fail("ERROR: OCCUR DURING ACCEPT ALERT");
            }
    }
    //dismissAlert
    protected static void dismisstAlert(){
        try{
            Alert a = driver.switchTo().alert();
            a.dismiss();
        }catch(Exception e){
            Assert.fail("ERROR: OCCUR DURING DISMISS ALERT");
        }
    }
    //alertvaluePass
    protected static void sendkeys(String value){
        try{
            Alert a = driver.switchTo().alert();
            a.sendKeys("Hi");
        }catch(Exception e){
            Assert.fail("ERROR: OCCUR DURING SENDKEYS");
        }
    }
    //elementEnabled
    protected static void elementEnabled(WebElement element){
            try{
                element.isEnabled();
            }catch (Exception e){
                Assert.fail("ERROR OCCUR DURING CHECKING ELEMENT IS ENABLED");
            }
    }
    //elementDisplayed
    protected static void elementDisplayed(WebElement element){
        try{
            element.isDisplayed();
        }catch (Exception e){
            Assert.fail("ERROR OCCUR DURING CHECKING ELEMENT IS DISPLAYED");
        }
    }
    // Get Text
    protected static String getText(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return element.getText();
        } catch (Exception e) {
            return "Unable to get text";
        }
    }
    // Get Current URL
    protected static String getCurrentUrl() {
        try {
            return driver.getCurrentUrl();
        } catch (Exception e) {
            return "Unable to get current URL";
        }
    }
    // Get Title
    protected static String getTitle() {
        try {
            return driver.getTitle();
        } catch (Exception e) {
            return "Unable to get title";
        }
    }
    // Click Element
    protected static void clickElement(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            element.click();
        } catch (Exception e) {
            Assert.fail("ERROR: OCCUR DURING CLICK ACTION");
        }
    }


}



