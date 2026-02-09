package btl.tests;

import btl.pages.HomePage;
import btl.pages.SearchResultsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SearchTests extends BaseTest {

    @Test
    public void testSearchMaternity() {
        // 1. יוצרים מופע של דף הבית
        HomePage homePage = new HomePage(driver);

        // 2. מבצעים את החיפוש (הפונקציה נמצאת ב-BtlBasePage וזמינה כאן בירושה)
        homePage.performSearch("חישוב סכום דמי לידה ליום");

        // 3. יוצרים מופע של דף התוצאות כדי לבדוק אותו
        SearchResultsPage resultsPage = new SearchResultsPage(driver);

        // 4. מוודאים שהכותרת מכילה את המילים שחיפשנו
        String title = resultsPage.getResultsTitle();
        Assertions.assertTrue(title.contains("חישוב סכום דמי לידה ליום"), "החיפוש נכשל!");
    }
}