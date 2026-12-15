package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class AdminDashboardPage extends BasePage {

    private static final By DASHBOARD_MARKER = By.cssSelector("div.statistics .stat-card");
    private static final By KPI_CARDS = By.cssSelector("div.statistics .stat-card-title");
    private static final By SUBSCRIPTIONS_NAV = By.cssSelector("#sidebar-left a[href='/subscriptions']");
    private static final By LOGOUT_LINK = By.cssSelector("#sidebar-left a[href='/logout']");

    private static final By KIOSK_SEARCH_INPUT = By.xpath(
            "//div[contains(@class,'card') and .//div[normalize-space()='Member Login']]//div[contains(@class,'svelte-select')]//input[not(@type='hidden')]");
    private static final By KIOSK_MEMBER_INFO = By.xpath("//div[normalize-space()='Member Information']");
    private static final By KIOSK_TYPE_SELECT = By.cssSelector("select[name='type']");
    private static final By KIOSK_LOG_STATUS_BTN = By.xpath("//button[normalize-space()='Log Status']");
    private static final By LATEST_ATTENDANCE_BODY = By.xpath(
            "//div[contains(@class,'card') and .//div[normalize-space()='Latest Attendance']]//table//tbody");

    public AdminDashboardPage(WebDriver driver) {
        super(driver);
    }

    public AdminDashboardPage waitUntilLoaded() {
        visible(DASHBOARD_MARKER);
        return this;
    }

    public boolean isDisplayed() {
        return isDisplayed(DASHBOARD_MARKER);
    }

    public boolean areKpisDisplayed() {
        visible(KPI_CARDS);
        return findAll(KPI_CARDS).size() >= 4;
    }

    public SubscriptionsPage goToSubscriptions() {
        click(SUBSCRIPTIONS_NAV);
        waitForUrlContains("/subscriptions");
        return new SubscriptionsPage(driver);
    }

    public void openSubscriptionsDirectly(String adminBaseUrl) {
        driver.get(adminBaseUrl + "/subscriptions");
    }

    public AdminDashboardPage searchKioskMember(String memberName) {
        By option = By.xpath(
                "//div[contains(@class,'svelte-select-list')]//div[contains(@class,'list-item')]//div[contains(@class,'item') and normalize-space()='"
                        + memberName + "']");
        for (int attempt = 0; attempt < 2; attempt++) {
            WebElement input = clickable(KIOSK_SEARCH_INPUT);
            scrollToCenter(input);
            input.click();
            input.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"));
            input.sendKeys(org.openqa.selenium.Keys.BACK_SPACE);
            input.sendKeys(memberName);
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                        .ignoring(StaleElementReferenceException.class)
                        .until(d -> d.findElements(option).stream().anyMatch(WebElement::isDisplayed));
                click(option);
                visible(KIOSK_MEMBER_INFO);
                return this;
            } catch (org.openqa.selenium.TimeoutException e) {
                if (attempt == 1) {
                    throw e;
                }
            }
        }
        return this;
    }

    public String logKioskStatus(String typeValue) {
        String normalized = typeValue.toLowerCase();
        String expectedFragment = "login".equals(normalized) ? "has logged in" : "has logged out";
        WebElement selectEl = clickable(KIOSK_TYPE_SELECT);
        scrollToCenter(selectEl);
        new Select(selectEl).selectByValue(normalized);
        click(KIOSK_LOG_STATUS_BTN);
        return wait.until(d -> {
            for (WebElement toast : d.findElements(TOAST)) {
                try {
                    String text = toast.getText().trim();
                    if (toast.isDisplayed() && text.contains(expectedFragment)) {
                        return text;
                    }
                } catch (StaleElementReferenceException ignored) {
                }
            }
            return null;
        });
    }

    public boolean waitForLatestAttendanceToContain(String expectedText) {
        return wait.until(d -> {
            try {
                WebElement tbody = d.findElement(LATEST_ATTENDANCE_BODY);
                return tbody.isDisplayed() && tbody.getText().contains(expectedText);
            } catch (StaleElementReferenceException | org.openqa.selenium.NoSuchElementException e) {
                return false;
            }
        });
    }

    public void clickLogout() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(LOGOUT_LINK));
        jsClick(link);
        waitForUrlContains("/login");
    }

    public boolean isRedirectedToLogin() {
        waitForUrlContains("/login");
        return driver.getCurrentUrl().contains("/login");
    }
}
