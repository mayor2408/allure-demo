package com.example;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

@Epic("UI тестирование")
@Feature("Поиск")
public class SearchTest {

    @Test
    @Story("Пользователь ищет товар")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Тест проверяет, что поиск на DuckDuckGo выдает релевантные результаты")
    public void searchTest() {
        open("https://duckduckgo.com");
        enterSearchQuery("Selenide");
        submitSearch();
        verifyResultsContain("Selenide");
    }

    @Step("Ввести поисковый запрос: {query}")
    public void enterSearchQuery(String query) {
        $("[name='q']").setValue(query);
    }

    @Step("Нажать кнопку поиска")
    public void submitSearch() {
        $("[type='submit']").click();
    }

    @Step("Проверить, что результаты содержат текст: {expectedText}")
    public void verifyResultsContain(String expectedText) {
        Selenide.sleep(1000);
        $("[data-testid='result']").shouldHave(text(expectedText));
    }
}