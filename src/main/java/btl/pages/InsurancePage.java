package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InsurancePage extends BtlBasePage {

    @FindBy(tagName = "h1")
    private WebElement mainHeader;

    @FindBy(partialLinkText = "מחשבון לחישוב דמי ביטוח")
    private WebElement calculatorLink;

    public InsurancePage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOf(mainHeader)).getText();
    }

    public InsuranceCalculatorPage goToCalculator() {
        wait.until(ExpectedConditions.elementToBeClickable(calculatorLink)).click();
        return new InsuranceCalculatorPage(driver);
    }
}