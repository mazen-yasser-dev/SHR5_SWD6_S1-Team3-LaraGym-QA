package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminLoginPage extends BasePage {

    private static final By EMAIL_INPUT = By.cssSelector("input[name='email'], input[type='email']");
    private static final By PASSWORD_INPUT = By.cssSelector("input[name='password'], input[type='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("form button[type='submit']");
    private static final By SIDEBAR = By.id("sidebar-left");

    public AdminLoginPage(WebDriver driver) {
        super(driver);
    }

    public AdminLoginPage open(String baseUrl) {
        driver.get(baseUrl + "/login");
        visible(EMAIL_INPUT);
        return this;
    }

    public AdminDashboardPage login(String email, String password) {
        submitCredentials(email, password);
        try {
            waitForDashboard();
        } catch (org.openqa.selenium.TimeoutException e) {
            String origin = driver.getCurrentUrl().replaceFirst("^(https?://[^/]+).*$", "$1");
            driver.get(origin + "/login");
            visible(EMAIL_INPUT);
            submitCredentials(email, password);
            waitForDashboard();
        }
        return new AdminDashboardPage(driver);
    }

    private void submitCredentials(String email, String password) {
        type(EMAIL_INPUT, email);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
    }

    private void waitForDashboard() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.and(
                        ExpectedConditions.not(ExpectedConditions.urlContains("/login")),
                        ExpectedConditions.visibilityOfElementLocated(SIDEBAR)));
    }

    public boolean isDisplayed() {
        return isDisplayed(EMAIL_INPUT) && isDisplayed(PASSWORD_INPUT);
    }
}
