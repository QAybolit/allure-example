package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import pages.components.DropdownMenuComponent;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class StepikMainPage {

    private final SelenideElement navBar = $("#main-navbar");
    private final SelenideElement  catalogButton = $("[aria-label='Rubricator']");
    private final SelenideElement searchInput = $(".search-form__input");
    private final SelenideElement organizationsHeader = $("[data-kind='organizations'] h1");
    private final SelenideElement popularCoursesHeader = $$("[data-kind='simple_course_lists'] h1").findBy(text("Часто ищут"));
    private final SelenideElement popularAuthorsHeader = $("[data-kind='authors'] h1");

    private final ElementsCollection organizations = $$(".catalog-block-organizations__list a");
    private final ElementsCollection authors = $$(".user-card");
    private final ElementsCollection popularCourses = popularCoursesHeader.parent().$$(".course-list-card__link-wrapper");

    private final DropdownMenuComponent menuComponent = new DropdownMenuComponent();

    @Step("Открыть главную страницу")
    public StepikMainPage openPage() {
        open("");
        this.navBar.shouldBe(visible);
        return this;
    }

    @Step("Найти курс по '{subject}' в списке полпулярных курсов")
    public SearchPage searchPopularCoursesByName(String subject) {
        this.popularCoursesHeader.shouldBe(visible).scrollTo();
        this.popularCourses.findBy(text(subject)).click();
        return new SearchPage();
    }

    @Step("Выбрать '{organizationName}' в списке организаций")
    public OrganizationPage selectOrganizationByName(String organizationName) {
        this.organizationsHeader.shouldBe(visible).scrollTo();
        this.organizations.findBy(attribute("title", organizationName)).click();
        Selenide.switchTo().window(1);
        return new OrganizationPage();
    }

    @Step("Выбрать '{authorName}' в списке авторов")
    public AuthorPage selectPopularAuthorByName(String authorName) {
        this.popularAuthorsHeader.shouldBe(visible).scrollTo();
        this.authors.findBy(text(authorName)).click();
        return new AuthorPage();
    }

    @Step("Ввести '{subject}' в поле поиска и нажать Enter")
    public SearchPage searchSubjectBySearchField(String subject) {
        this.searchInput.setValue(subject).pressEnter();
        return new SearchPage();
    }

    @Step("Нажать на кнопку 'Каталог'")
    public StepikMainPage openCatalogDropdown() {
        this.catalogButton.click();
        return this;
    }

    @Step("Выбрать рубрику 'Информационные технологии' в списке рубрик")
    public StepikMainPage selectItRubricInCatalog() {
        this.menuComponent.selectRubricInMenu("Информационные технологии");
        return this;
    }

    @Step("Выбрать '{subject}' в выбранной рубрике")
    public SearchPage selectSubjectInRubric(String subject) {
        this.menuComponent.selectSubjectInRubric(subject);
        return new SearchPage();
    }
}
