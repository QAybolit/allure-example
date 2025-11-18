package pages.components;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class DropdownMenuComponent {

    private final SelenideElement root = $(".rubricator-plane");

    private ElementsCollection rubrics = $$(".rubricator-subjects__menu .menu-item"),
            subjectList = $$(".rubricator-meta-category__course-lists .menu-item");

    public void shouldBeVisible() {
        this.root.shouldBe(visible);
    }

    public void selectRubricInMenu(String subject) {
        this.rubrics.find(text(subject)).click();
    }

    public void selectSubjectInRubric(String course) {
        this.subjectList.find(text(course)).click();
    }
}
