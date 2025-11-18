package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import pages.components.DropdownMenuComponent;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class StepikMainPage {

    private final SelenideElement navBar = $("#main-navbar"),
            catalogButton = $("[aria-label='Rubricator']"),
            searchInput = $(".search-form__input"),
            organizationsHeader = $("[data-kind='organizations'] h1"),
            popularCoursesHeader = $$("[data-kind='simple_course_lists'] h1").findBy(text("Часто ищут")),
            popularAuthorsHeader = $("[data-kind='authors'] h1");

    private final ElementsCollection organizations = $$(".catalog-block-organizations__list a"),
            authors = $$(".user-card"),
            popularCourses = popularCoursesHeader.parent().$$(".course-list-card__link-wrapper");

    private final DropdownMenuComponent menuComponent = new DropdownMenuComponent();

    public StepikMainPage openPage() {
        open("");
        this.navBar.shouldBe(visible);
        return this;
    }

    public SearchPage searchPopularCoursesByName(String subject) {
        this.popularCoursesHeader.shouldBe(visible).scrollTo();
        this.popularCourses.findBy(text(subject)).click();
        return new SearchPage();
    }

    public OrganizationPage selectOrganizationByName(String organizationName) {
        this.organizationsHeader.shouldBe(visible).scrollTo();
        this.organizations.findBy(attribute("title", organizationName)).click();
        Selenide.switchTo().window(1);
        return new OrganizationPage();
    }

    public AuthorPage selectPopularAuthorByName(String authorName) {
        this.popularAuthorsHeader.shouldBe(visible).scrollTo();
        this.authors.findBy(text(authorName)).click();
        return new AuthorPage();
    }

    public SearchPage searchSubjectBySearchField(String subject) {
        this.searchInput.setValue(subject).pressEnter();
        return new SearchPage();
    }

    public StepikMainPage openCatalogDropdown() {
        this.catalogButton.click();
        return this;
    }

    public StepikMainPage selectItRubricInCatalog() {
        this.menuComponent.selectRubricInMenu("Информационные технологии");
        return this;
    }

    public SearchPage selectSubjectInRubric(String subject) {
        this.menuComponent.selectSubjectInRubric(subject);
        return new SearchPage();
    }
}
