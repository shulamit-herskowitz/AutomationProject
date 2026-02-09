package btl.tests;

import btl.pages.HomePage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ParametricTests extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "אבטלה",
            "זיקנה",
            "דמי לידה",
            "ילדים",
            "נכות"
    })
    public void testBreadcrumbsOnMultiplePages(String pageName) {
        HomePage homePage = new HomePage(driver);

        // 1. לחיצה על שם הדף מתוך דף הבית
        homePage.clickOnLink(pageName);

        // 2. קבלת הטקסט מה-Breadcrumbs
        String breadcrumbText = homePage.getBreadcrumbsText();

        // 3. אימות ששם הדף מופיע בנתיב הניווט
        Assertions.assertTrue(breadcrumbText.contains(pageName),
                "הדף " + pageName + " לא מופיע ב-Breadcrumbs! נמצא: " + breadcrumbText);
    }
}