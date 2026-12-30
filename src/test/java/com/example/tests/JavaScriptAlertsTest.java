package com.example.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.example.pages.HomePage;
import com.example.pages.JavaScriptAlertsPage;

public class JavaScriptAlertsTest extends BaseTest {

    private static final String ALERTS_HEADING = "JavaScript Alerts";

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
}
