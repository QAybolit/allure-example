package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.allMatch;
import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SearchPage {

    private final SelenideElement header = $("h1");
    private final SelenideElement priceFromInput = $("[placeholder='0']");
    private final SelenideElement priceToInput = $("[placeholder='250000']");

    private final ElementsCollection searchItems = $$("[data-view='search-item']");
    private final ElementsCollection pricePresetButtons = $$("[class$='range-presets-btn']");

    @Step("Проверить, что заголовок страницы поиска содержит '{subject}'")
    public SearchPage checkHeader(String subject) {
        this.header.shouldHave(text(subject));
        return this;
    }

    @Step("Проверить, что отображаются результаты поиска")
    public SearchPage checkSearchItemsArePresent() {
        this.searchItems.shouldBe(sizeGreaterThan(0));
        return this;
    }

    @Step("Проверить, что число найденых результатов равно '{itemCount}'")
    public SearchPage checkSearchItemsCount(int itemCount) {
        this.searchItems.shouldBe(size(itemCount));
        return this;
    }

    @Step("Проверить, что каждый найденый результат содержит '{subject}'")
    public SearchPage checkSearchItemsContainsSubject(String subject) {
        this.searchItems.first(3).shouldHave(allMatch("Первые 3 элемента коллекции содержат тест: " + subject,
                element -> element.getText().contains(subject)));
        return this;
    }

    @Step("Установить цену курса от '{price}'")
    public SearchPage setPriceFrom(String price) {
        this.priceFromInput.setValue(price).pressEnter();
        return this;
    }
}
