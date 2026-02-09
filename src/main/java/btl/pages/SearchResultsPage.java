package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchResultsPage extends BtlBasePage {

    // איתור הכותרת של תוצאות החיפוש
    @FindBy(css = "h1.search-title")
    private WebElement mainTitle;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    // פונקציה שמחזירה את הטקסט של הכותרת כדי שנוכל להשוות בטסט
    public String getResultsTitle() {
        return mainTitle.getText();
    }
}