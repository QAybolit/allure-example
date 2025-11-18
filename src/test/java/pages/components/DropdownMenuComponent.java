package pages.components;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class DropdownMenuComponent {

    private final SelenideElement root = $(".rubricator-plane");

    private final ElementsCollection rubrics = $$(".rubricator-subjects__menu .menu-item");
    private final ElementsCollection subjectList = $$(".rubricator-meta-category__course-lists .menu-item");

    @Step("Проверить, что выпадающее меню отображается")
    public void shouldBeVisible() {
        this.root.shouldBe(visible);
    }

    @Step("Выбрать '{subject}'")
    public void selectRubricInMenu(String subject) {
        this.rubrics.find(text(subject)).click();
    }

    @Step("Выбрать '{course}' в рубрике")
    public void selectSubjectInRubric(String course) {
        this.subjectList.find(text(course)).click();
    }
}
