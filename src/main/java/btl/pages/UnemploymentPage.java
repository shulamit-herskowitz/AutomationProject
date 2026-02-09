package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UnemploymentPage extends BtlBasePage {

    @FindBy(partialLinkText = "מחשבוני דמי אבטלה")
    private WebElement calculatorsLink;

    @FindBy(partialLinkText = "חישוב סכום דמי אבטלה")
    private WebElement specificCalcLink;

    public UnemploymentPage(WebDriver driver) {
        super(driver);
    }

    public UnemploymentCalculatorPage goToCalculator() {
        wait.until(ExpectedConditions.elementToBeClickable(calculatorsLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(specificCalcLink)).click();
        return new UnemploymentCalculatorPage(driver);
    }
}