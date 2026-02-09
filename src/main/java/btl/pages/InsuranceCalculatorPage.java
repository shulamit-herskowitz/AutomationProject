package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class InsuranceCalculatorPage extends BtlBasePage {

    @FindBy(xpath = "//label[contains(text(),'תלמיד')]")
    private WebElement studentRadio;

    @FindBy(id = "BirthDate")
    private WebElement birthDateInput;

    @FindBy(id = "btnNext")
    private WebElement nextButton;

    @FindBy(xpath = "//input[@value='No']")
    private WebElement disabilityNoRadio;

    @FindBy(className = "total-sum")
    private WebElement finalAmount;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillFormStep1() {
        wait.until(ExpectedConditions.elementToBeClickable(studentRadio)).click();

        Random random = new Random();
        int age = 18 + random.nextInt(52);
        LocalDate date = LocalDate.now().minusYears(age).minusDays(1);
        birthDateInput.sendKeys(date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        nextButton.click();
    }

    public void fillFormStep2() {
        wait.until(ExpectedConditions.elementToBeClickable(disabilityNoRadio)).click();
        nextButton.click();
    }

    public String getFinalResult() {
        return wait.until(ExpectedConditions.visibilityOf(finalAmount)).getText();
    }
}