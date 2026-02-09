package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UnemploymentCalculatorPage extends BtlBasePage {

    @FindBy(id = "StopWorkDate") // יש לוודא מזהה באתר
    private WebElement stopWorkDateInput;

    @FindBy(id = "Age")
    private WebElement ageInput;

    @FindBy(id = "Salary")
    private WebElement salaryInput;

    @FindBy(id = "btnCalculate")
    private WebElement calculateBtn;

    @FindBy(id = "DailyResult")
    private WebElement dailyResult;

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillDetails(int age, String salary) {
        // הזנת תאריך הפסקת עבודה - חודש אחורה
        LocalDate stopDate = LocalDate.now().minusMonths(1);
        stopWorkDateInput.sendKeys(stopDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        // הזנת גיל (מעל 28 לפי ההנחיות)
        ageInput.sendKeys(String.valueOf(age));

        // הזנת שכר
        salaryInput.sendKeys(salary);

        calculateBtn.click();
    }

    public String getDailyUnemploymentAmount() {
        return wait.until(ExpectedConditions.visibilityOf(dailyResult)).getText();
    }
}