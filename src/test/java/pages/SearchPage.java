package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.CollectionCondition.allMatch;
import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SearchPage {

    private final SelenideElement header = $("h1"),
            priceFromInput = $("[placeholder='0']"),
            priceToInput = $("[placeholder='250000']");

    private final ElementsCollection searchItems = $$("[data-view='search-item']"),
            pricePresetButtons = $$("[class$='range-presets-btn']");

    public SearchPage checkHeader(String subject) {
        this.header.shouldHave(text(subject));
        return this;
    }

    public SearchPage checkSearchItemsArePresent() {
        this.searchItems.shouldBe(sizeGreaterThan(0));
        return this;
    }

    public SearchPage checkSearchItemsCount(int itemCount) {
        this.searchItems.shouldBe(size(itemCount));
        return this;
    }

    public SearchPage checkSearchItemsContainsSubject(String subject) {
        this.searchItems.first(3).shouldHave(allMatch("Первые 3 элемента коллекции содержат тест: " + subject,
                element -> element.getText().contains(subject)));
        return this;
    }

    public SearchPage setPriceFrom(String price) {
        this.priceFromInput.setValue(price).pressEnter();
        return this;
    }
}
