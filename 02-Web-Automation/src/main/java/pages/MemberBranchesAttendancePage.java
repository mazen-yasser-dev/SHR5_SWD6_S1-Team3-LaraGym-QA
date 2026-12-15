package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MemberBranchesAttendancePage extends BasePage {

    private static final By BRANCHES_CARD = By.cssSelector("a[href='/branches']");
    private static final By SUBSCRIPTIONS_CARD = By.cssSelector("a[href='/subscription']");
    private static final By ATTENDANCE_CARD = By.cssSelector("a[href='/attendance']");

    private static final By BRANCHES_TITLE = By.xpath("//h1[normalize-space()='Gym Branches']");
    private static final By BRANCH_NAMES = By.cssSelector("div.card.rounded-2xl h3");
    private static final By YOUR_BRANCH_BADGES = By.cssSelector("div.card.rounded-2xl span.badge");

    private static final By ATTENDANCE_TITLE = By.xpath("//h1[normalize-space()='Attendance']");
    private static final By MONTH_FILTER = By.cssSelector("input[type='month']");
    private static final By NO_RECORDS_MESSAGE = By.xpath("//p[normalize-space()='No attendance records']");
    private static final By NO_RECORDS_DESC = By.xpath("//p[normalize-space()='No visits recorded for this month.']");
    private static final By ATTENDANCE_ROWS = By.cssSelector("div.card.overflow-hidden > div.flex.items-center");

    private static final By SUBSCRIPTIONS_TITLE = By.xpath("//h1[normalize-space()='Subscriptions']");
    private static final By ACTIVE_PLAN_CARD = By.cssSelector("div.card.bg-gradient-to-br");
    private static final By PACKAGE_NAME = By.cssSelector("p.text-xl.font-bold.text-white");
    private static final By PLAN_STATUS = By.cssSelector("span.badge");
    private static final By EXPIRY_DATE = By.xpath("//p[normalize-space()='Expiry Date']/following-sibling::p[1]");
    private static final By NO_ACTIVE_SUBSCRIPTION = By.xpath("//*[normalize-space()='No Active Subscription']");

    private static final By NO_HISTORY_MESSAGE = By.xpath("//p[normalize-space()='No subscription history yet.']");
    private static final By HISTORY_CARDS = By.xpath(
            "//h2[normalize-space()='History']/following-sibling::div//div[contains(@class,'card')]");

    public MemberBranchesAttendancePage(WebDriver driver) {
        super(driver);
    }

    public void openBranches() {
        click(BRANCHES_CARD);
    }

    public boolean isBranchesPageDisplayed() {
        return visible(BRANCHES_TITLE).isDisplayed();
    }

    public List<String> getBranchNames() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(BRANCH_NAMES));
        return findAll(BRANCH_NAMES).stream().map(el -> el.getText().trim()).toList();
    }

    public boolean isYourBranchBadgeDisplayed() {
        return visible(YOUR_BRANCH_BADGES).isDisplayed();
    }

    public void openAttendance() {
        click(ATTENDANCE_CARD);
    }

    public boolean isAttendancePageDisplayed() {
        return visible(ATTENDANCE_TITLE).isDisplayed();
    }

    public String selectAttendanceMonth(String month) {
        WebElement filter = visible(MONTH_FILTER);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].value = arguments[1];"
                        + "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));"
                        + "arguments[0].dispatchEvent(new Event('change', {bubbles: true}));",
                filter, month);
        return (String) js.executeScript("return arguments[0].value;", filter);
    }

    public boolean isAttendanceResultLoaded() {
        wait.until(d -> !d.findElements(NO_RECORDS_MESSAGE).isEmpty()
                || !d.findElements(ATTENDANCE_ROWS).isEmpty());
        return !findAll(NO_RECORDS_MESSAGE).isEmpty() || !findAll(ATTENDANCE_ROWS).isEmpty();
    }

    public boolean isNoAttendanceRecordsDisplayed() {
        return !findAll(NO_RECORDS_MESSAGE).isEmpty() && findAll(NO_RECORDS_MESSAGE).get(0).isDisplayed();
    }

    public boolean isNoAttendanceDescriptionDisplayed() {
        try {
            return visible(NO_RECORDS_DESC).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openSubscriptions() {
        click(SUBSCRIPTIONS_CARD);
    }

    public boolean isSubscriptionsPageDisplayed() {
        return visible(SUBSCRIPTIONS_TITLE).isDisplayed();
    }

    public boolean isSubscriptionResultLoaded() {
        wait.until(d -> !d.findElements(NO_ACTIVE_SUBSCRIPTION).isEmpty()
                || !d.findElements(ACTIVE_PLAN_CARD).isEmpty());
        return !findAll(NO_ACTIVE_SUBSCRIPTION).isEmpty() || !findAll(ACTIVE_PLAN_CARD).isEmpty();
    }

    public boolean isNoActiveSubscriptionDisplayed() {
        return !findAll(NO_ACTIVE_SUBSCRIPTION).isEmpty()
                && findAll(NO_ACTIVE_SUBSCRIPTION).get(0).isDisplayed();
    }

    public String getPackageName() {
        WebElement card = visible(ACTIVE_PLAN_CARD);
        return card.findElement(PACKAGE_NAME).getText().trim();
    }

    public String getPlanStatus() {
        WebElement card = visible(ACTIVE_PLAN_CARD);
        return card.findElement(PLAN_STATUS).getText().trim();
    }

    public String getExpiryDate() {
        return getText(EXPIRY_DATE);
    }

    public boolean isHistorySectionLoaded() {
        wait.until(d -> !d.findElements(NO_HISTORY_MESSAGE).isEmpty()
                || !d.findElements(HISTORY_CARDS).isEmpty());
        return !findAll(NO_HISTORY_MESSAGE).isEmpty() || !findAll(HISTORY_CARDS).isEmpty();
    }
}
