package com.example.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertsPage extends BasePage {

    private final By heading = By.cssSelector("div.example h3");
    private final By confirmButton = By.cssSelector("button[onclick='jsConfirm()']");
    private final By promptButton = By.cssSelector("button[onclick='jsPrompt()']");
    private final By result = By.id("result");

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

    /** Нажимает «Click for JS Confirm» и принимает диалог (OK). */
    public JavaScriptAlertsPage acceptConfirm() {
        click(confirmButton);
        waitForAlert().accept();
        return this;
    }

    /** Нажимает «Click for JS Prompt», вводит текст и принимает диалог (OK). */
    public JavaScriptAlertsPage acceptPromptWith(String text) {
        click(promptButton);
        Alert prompt = waitForAlert();
        prompt.sendKeys(text);
        prompt.accept();
        return this;
    }

    public String getResult() {
        return textOf(result);
    }
}
