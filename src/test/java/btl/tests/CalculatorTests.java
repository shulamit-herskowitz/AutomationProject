package btl.tests;

import btl.pages.HomePage;
import btl.pages.InsuranceCalculatorPage;
import btl.pages.InsurancePage;
import btl.pages.UnemploymentPage;
import btl.pages.UnemploymentCalculatorPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTests extends BaseTest {

    @Test
    public void testStudentInsurance() {
        HomePage home = new HomePage(driver);
        InsurancePage insurancePage = home.goToInsurancePage();
        Assertions.assertEquals("דמי ביטוח לאומי", insurancePage.getPageTitle());

        InsuranceCalculatorPage calculator = insurancePage.goToCalculator();
        calculator.fillFormStep1();
        calculator.fillFormStep2();

        String result = calculator.getFinalResult();
        Assertions.assertTrue(result.contains("163"), "הסכום הצפוי 163 לא הופיע");
    }

    @Test
    public void testUnemploymentCalculation() {
        HomePage home = new HomePage(driver);
        UnemploymentPage unemploymentPage = home.goToUnemploymentPage();
        UnemploymentCalculatorPage calcPage = unemploymentPage.goToCalculator();

        calcPage.fillDetails(30, "10000"); // גיל 30 ושכר 10,000

        String dailyAmount = calcPage.getDailyUnemploymentAmount();
        Assertions.assertNotNull(dailyAmount, "סכום האבטלה היומי לא חושב");
        System.out.println("סכום אבטלה יומי: " + dailyAmount);
    }
}