package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MemberLoginPage extends BasePage {

    private static final By EMAIL_INPUT = By.cssSelector("input[name='email'], input[type='email']");
    private static final By PASSWORD_INPUT = By.cssSelector("input[name='password'], input[type='password']");
    private static final By LOGIN_BUTTON = By.xpath("//button[normalize-space()='Sign In' or @type='submit']");

    public MemberLoginPage(WebDriver driver) {
        super(driver);
    }

    public MemberLoginPage open(String baseUrl) {
        driver.get(baseUrl + "/login");
        visible(EMAIL_INPUT);
        return this;
    }

    public MemberDashboardPage login(String email, String password) {
        submitCredentials(email, password);
        try {
            waitForLeaveLogin();
        } catch (TimeoutException e) {
            String origin = driver.getCurrentUrl().replaceFirst("^(https?://[^/]+).*$", "$1");
            driver.get(origin + "/login");
            visible(EMAIL_INPUT);
            submitCredentials(email, password);
            waitForLeaveLogin();
        }
        return new MemberDashboardPage(driver);
    }

    private void submitCredentials(String email, String password) {
        type(EMAIL_INPUT, email);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
    }

    private void waitForLeaveLogin() {
        new WebDriverWait(driver, Duration.ofSeconds(25))
                .until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
    }
}
