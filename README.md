# selenium-alerts-testng

UI-тесты для https://the-internet.herokuapp.com/ (страница JavaScript Alerts).
Стек: Java 17, Maven, Selenium 4, TestNG, Page Object.

## Требования

- JDK 17+
- Maven 3.8+
- Google Chrome (chromedriver Selenium скачает сам через Selenium Manager)

## Запуск

```bat
mvn test
```

Чтобы видеть окно браузера (по умолчанию тесты идут в headless-режиме):

```bat
mvn test -Dheadless=false
```

## Что проверяют тесты

| # | Тест | Что делает |
|---|---|---|
| 1 | `refreshAndVerifyHeading` | открывает JavaScript Alerts, обновляет страницу, проверяет заголовок |
| 2 | `backToHomeThenForward` | назад на главную, затем вперёд на JavaScript Alerts |
| 3 | `acceptJsConfirm` | JS Confirm, принять диалог, результат `You clicked: Ok` |
| 4 | `acceptJsPrompt` | JS Prompt, ввод `Selenium java`, принять, результат `You entered: Selenium java` |

## Структура

```
src/test/
├── java/com/example/
│   ├── pages/   BasePage, HomePage, JavaScriptAlertsPage
│   └── tests/   BaseTest, JavaScriptAlertsTest
└── resources/   testng.xml
```

Отчёты TestNG: `target/surefire-reports/` (откройте `index.html` или `emailable-report.html`).
