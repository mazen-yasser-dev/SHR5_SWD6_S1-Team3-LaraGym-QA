package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BillingCycleFormPage extends BasePage {

    protected static final By INPUT_NAME = By.name("name");
    protected static final By INPUT_DURATION = By.name("num_days");
    protected static final By INPUT_DESCRIPTION = By.name("description");
    protected static final By SUBMIT_BTN = By.cssSelector("main form button[type='submit']");

    protected BillingCycleFormPage(WebDriver driver) {
        super(driver);
    }

    public void fillForm(String name, String duration) {
        visible(SUBMIT_BTN);
        type(INPUT_NAME, name);
        type(INPUT_DURATION, duration);
        if (!findAll(INPUT_DESCRIPTION).isEmpty()) {
            type(INPUT_DESCRIPTION, "Automated test billing cycle");
        }
    }

    public void submit() {
        click(SUBMIT_BTN);
    }

    public void waitForUpdateToast() {
        visible(TOAST);
    }
}
