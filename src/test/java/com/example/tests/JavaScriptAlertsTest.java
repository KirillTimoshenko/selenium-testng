package com.example.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.example.pages.HomePage;
import com.example.pages.JavaScriptAlertsPage;

public class JavaScriptAlertsTest extends BaseTest {

    private static final String ALERTS_HEADING = "JavaScript Alerts";
    private static final String HOME_HEADING = "Welcome to the-internet";

    // В TestNG порядок: assertEquals(фактическое, ожидаемое, сообщение)

    @Test(priority = 1,
          description = "1. Открыть JavaScript Alerts, обновить страницу и проверить заголовок")
    public void refreshAndVerifyHeading() {
        JavaScriptAlertsPage alertsPage = new HomePage(driver)
                .open()
                .openJavaScriptAlerts();

        assertEquals(alertsPage.getHeading(), ALERTS_HEADING, "Заголовок до обновления");

        alertsPage.refresh();

        assertEquals(alertsPage.getHeading(), ALERTS_HEADING, "Заголовок после обновления");
        assertTrue(alertsPage.getCurrentUrl().endsWith("/javascript_alerts"),
                "Должны остаться на странице JavaScript Alerts, а URL: " + alertsPage.getCurrentUrl());
    }

    @Test(priority = 2,
          description = "2. Вернуться на главную, затем вперёд на JavaScript Alerts")
    public void backToHomeThenForward() {
        HomePage homePage = new HomePage(driver).open();
        JavaScriptAlertsPage alertsPage = homePage.openJavaScriptAlerts();
        assertEquals(alertsPage.getHeading(), ALERTS_HEADING);

        // Назад -> главная страница
        driver.navigate().back();
        assertEquals(homePage.getHeading(), HOME_HEADING, "После «Назад» должна быть главная");

        // Вперёд -> JavaScript Alerts
        driver.navigate().forward();
        assertEquals(alertsPage.getHeading(), ALERTS_HEADING,
                "После «Вперёд» должна быть JavaScript Alerts");
        assertTrue(alertsPage.getCurrentUrl().endsWith("/javascript_alerts"));
    }

    @Test(priority = 3,
          description = "3. JS Confirm: принять диалог и проверить результат")
    public void acceptJsConfirm() {
        JavaScriptAlertsPage alertsPage = new HomePage(driver)
                .open()
                .openJavaScriptAlerts();

        alertsPage.acceptConfirm();

        assertEquals(alertsPage.getResult(), "You clicked: Ok");
    }

    @Test(priority = 4,
          description = "4. JS Prompt: ввести текст, принять и проверить результат")
    public void acceptJsPrompt() {
        String text = "Selenium java";

        JavaScriptAlertsPage alertsPage = new HomePage(driver)
                .open()
                .openJavaScriptAlerts();

        alertsPage.acceptPromptWith(text);

        assertEquals(alertsPage.getResult(), "You entered: " + text);
    }
}
