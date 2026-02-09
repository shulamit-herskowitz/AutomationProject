package btl.pages;

import infra.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BtlBasePage extends BasePage {

    // אלמנטים משותפים לכל דפי האתר
    @FindBy(css = ".breadcrumb")
    protected WebElement breadcrumbsBar;

    @FindBy(id = "search_query")
    protected WebElement searchInput;

    @FindBy(className = "search-btn")
    protected WebElement searchButton;

    protected WebDriverWait wait;

    public BtlBasePage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // מחזיר את הטקסט מנתיב הניווט (עבור ParametricTests)
    public String getBreadcrumbsText() {
        return wait.until(ExpectedConditions.visibilityOf(breadcrumbsBar)).getText();
    }

    // פונקציית עזר ללחיצה על קישורים לפי טקסט
    public void clickOnLink(String linkText) {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(linkText))).click();
    }

    // ניווט לדף דמי ביטוח
    public InsurancePage goToInsurancePage() {
        clickOnLink("דמי ביטוח");
        return new InsurancePage(driver);
    }

    // ניווט לדף אבטלה (פותר את השגיאה ב-CalculatorTests)
    public UnemploymentPage goToUnemploymentPage() {
        clickOnLink("קצבאות והטבות");
        clickOnLink("אבטלה");
        return new UnemploymentPage(driver);
    }

    public void performSearch(String term) {
        wait.until(ExpectedConditions.visibilityOf(searchInput)).sendKeys(term);
        searchButton.click();
    }
}