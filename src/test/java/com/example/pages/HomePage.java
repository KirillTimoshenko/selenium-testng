package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public static final String URL = "https://the-internet.herokuapp.com/";

    private final By javaScriptAlertsLink = By.linkText("JavaScript Alerts");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(URL);
        return this;
    }

    public JavaScriptAlertsPage openJavaScriptAlerts() {
        click(javaScriptAlertsLink);
        return new JavaScriptAlertsPage(driver);
    }
}
