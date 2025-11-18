package tests;

import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.StepikMainPage;

@Owner("Dina")
@Story("Поиск информации о курсах на сайте Stepik")
public class StepikTests extends BaseTest {

    StepikMainPage stepikMainPage = new StepikMainPage();

    @Test
    @DisplayName("Поиск курсов по 'Java' через каталог")
    @Tag("Smoke")
    public void findCoursesBySubjectNameInCatalogTest() {
        String subject = "Java";

        stepikMainPage.openPage()
                .openCatalogDropdown()
                .selectItRubricInCatalog()
                .selectSubjectInRubric(subject)
                .checkHeader(subject)
                .checkSearchItemsArePresent();
    }

    @Test
    @DisplayName("Поиск курсов по 'Python' по цене, большей 100000")
    @Tag("Smoke")
    public void findCoursesBySubjectNameAndPriceTest() {
        String subject = "Python";
        String price = "100000";
        int searchItemCount = 3;

        stepikMainPage.openPage()
                .searchSubjectBySearchField(subject)
                .setPriceFrom(price)
                .checkSearchItemsArePresent()
                .checkSearchItemsCount(searchItemCount);
    }

    @Test
    @DisplayName("Просмотр самых полпулярных курсов по 'Linux'")
    @Tag("Regress")
    public void findPopularCoursesBySubjectNameTest() {
        String subject = "Linux";

        stepikMainPage.openPage()
                .searchPopularCoursesByName(subject)
                .checkHeader(subject)
                .checkSearchItemsArePresent()
                .checkSearchItemsContainsSubject(subject);
    }

    @Test
    @DisplayName("Просмотр информации о компании 'Computer Science Center', размещающей курсы на Stepik")
    @Tag("Regress")
    public void viewInfoAboutOrganizationThatOfferCoursesTest() {
        String organizationName = "Computer Science Center";
        String url = "https://stepik.org/org/compscicenter";
        String pageTitle = "Computer Science Center (CS центр)";

        stepikMainPage.openPage()
                .selectOrganizationByName(organizationName)
                .checkPageUrl(url)
                .checkHeader(pageTitle);
    }

    @Test
    @DisplayName("Просмотр информации об авторе курсов")
    @Tag("Regress")
    public void viewInfoAboutCourseAuthorTest() {
        String authorName = "Влад Бурмистров";
        String url = "https://stepik.org/users/vlad/teach";
        String authorInfo = "Победитель конкурса Stepik Awards в номинации \"Прорыв года\"!";

        stepikMainPage.openPage()
                .selectPopularAuthorByName(authorName)
                .checkHeader(authorName)
                .checkPageUrl(url)
                .checkInfoAboutAuthor(authorInfo);
    }
}
