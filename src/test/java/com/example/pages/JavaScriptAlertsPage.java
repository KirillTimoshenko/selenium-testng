package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertsPage extends BasePage {

    private final By heading = By.cssSelector("div.example h3");

    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
    }

    public String getHeading() {
        return textOf(heading);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public JavaScriptAlertsPage refresh() {
        driver.navigate().refresh();
        return this;
    }
}
