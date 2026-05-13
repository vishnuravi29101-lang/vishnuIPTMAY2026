package com.runner;
import com.base.Base_Class;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TestRunner extends Base_Class {
    public static void main(String[] args) {

        launchBrowser("chrome");
        launchUrl("https://www.google.com");
        WebElement element = driver.findElement(By.name("q"));
        passInput(element, "Rose");
        //windowHandling(1);
        //selectOptions(element,  "INDEX",  "4");
        navigateto("https://www.flipkart.com");
        navigateBack();
        navigateForward();
        acceptAlert();
        dismisstAlert();
        sendkeys("Hi Vishnu");
        elementDisplayed(element);
        elementEnabled(element);
        //getText();
        getCurrentUrl();
        getTitle();
        //clickElement();
        browserTermination();






    }
}