package pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class OrganizationPage {

    private final SelenideElement header = $("h1");

    @Step("Проверить, что заголовок страницы организации содержит '{header}'")
    public OrganizationPage checkHeader(String header) {
        this.header.shouldHave(text(header));
        return this;
    }

    @Step("Проверить, что URL страницы организации равен '{url}'")
    public OrganizationPage checkPageUrl(String url) {
        String currentUrl = WebDriverRunner.getWebDriver().getCurrentUrl();
        Assertions.assertEquals(url, currentUrl,
                "Текущий URL страницы '%s' не соотвествует ожидаемому '%s'".formatted(currentUrl, url));
        return this;
    }
}
