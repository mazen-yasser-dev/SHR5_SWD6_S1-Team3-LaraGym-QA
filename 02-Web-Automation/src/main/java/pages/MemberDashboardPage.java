package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MemberDashboardPage extends BasePage {

    private static final By DASHBOARD_WELCOME = By.xpath("//p[normalize-space()='Welcome back,']");
    private static final By PROFILE_LINK = By.cssSelector("a[href='/profile']");
    private static final By SUBSCRIPTION_LINK = By.cssSelector("a[href='/subscription']");
    private static final By BRANCHES_LINK = By.cssSelector("a[href='/branches']");
    private static final By ATTENDANCE_LINK = By.cssSelector("a[href='/attendance']");

    public MemberDashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardDisplayed() {
        return visible(DASHBOARD_WELCOME).isDisplayed();
    }

    public void waitForLoginToastToDisappear() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(TOAST));
    }

    public MemberProfilePage goToProfile() {
        click(PROFILE_LINK);
        waitForUrlContains("/profile");
        return new MemberProfilePage(driver);
    }

    public void goToSubscription() {
        click(SUBSCRIPTION_LINK);
        waitForUrlContains("/subscription");
    }

    public void goToBranches() {
        click(BRANCHES_LINK);
        waitForUrlContains("/branches");
    }

    public void goToAttendance() {
        click(ATTENDANCE_LINK);
        waitForUrlContains("/attendance");
    }
}
