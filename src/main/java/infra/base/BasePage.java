package infra.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        // אתחול האלמנטים באמצעות PageFactory כפי שנדרש במצגת
        PageFactory.initElements(driver, this);
    }
}