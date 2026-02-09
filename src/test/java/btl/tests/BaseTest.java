package btl.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.btl.gov.il/");
    }

    @AfterEach
    public void tearDown(TestInfo testInfo) {
        // אם הטסט נכשל (או בכל סיום טסט, תלוי בהגדרת המרצה)
        // כאן הוספנו לוגיקה שתצלם מסך בכל מקרה כדי שיהיה לך תיעוד
        takeScreenshot(testInfo.getDisplayName());

        if (driver != null) {
            driver.quit();
        }
    }

    private void takeScreenshot(String testName) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            // יצירת תיקיית screenshots אם היא לא קיימת
            FileUtils.copyFile(srcFile, new File("screenshots/" + testName + "_" + timestamp + ".png"));
        } catch (IOException e) {
            System.out.println("נכשלה שמירת צילום מסך: " + e.getMessage());
        }
    }
}