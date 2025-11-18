package pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class AuthorPage {

    private final SelenideElement header = $("h1"),
            authorInfo = $(".show-more");

    public AuthorPage checkHeader(String header) {
        this.header.shouldHave(text(header));
        return this;
    }

    public AuthorPage checkPageUrl(String url) {
        String currentUrl = WebDriverRunner.getWebDriver().getCurrentUrl();
        Assertions.assertEquals(url, currentUrl,
                "Текущий URL страницы '%s' не соотвествует ожидаемому '%s'".formatted(currentUrl, url));
        return this;
    }

    public AuthorPage checkInfoAboutAuthor(String info) {
        this.authorInfo.shouldHave(text(info));
        return this;
    }
}
