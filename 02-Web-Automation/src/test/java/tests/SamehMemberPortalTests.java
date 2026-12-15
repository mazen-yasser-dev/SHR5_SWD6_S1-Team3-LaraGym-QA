package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MemberBranchesAttendancePage;
import pages.MemberDashboardPage;
import pages.MemberLoginPage;
import pages.MemberProfilePage;
import utils.TestConfig;

import java.time.Duration;
import java.util.List;

public class SamehMemberPortalTests extends BaseTest {

    @Test(priority = 1, description = "Flow 9 (Sameh): Member self-service profile update and refresh persistence (exposes real SUT bug on /profile)")
    public void memberSelfServiceProfileUpdate() {
        MemberDashboardPage dashboard = new MemberLoginPage(driver)
                .open(MEMBER_URL)
                .login(TestConfig.SAMEH_MEMBER_EMAIL, TestConfig.SAMEH_MEMBER_PASSWORD);

        Assert.assertTrue(dashboard.isDashboardDisplayed(), "Member dashboard was not displayed");
        dashboard.waitForLoginToastToDisappear();

        MemberProfilePage profile = dashboard.goToProfile();

        String newContact = "01012345678";
        String newCity = "New Cairo";

        profile.updateContact(newContact);
        profile.updateCity(newCity);
        profile.saveChanges();

        Assert.assertTrue(profile.isUpdateSuccessful(),
                "Profile update success toast was not displayed");

        driver.navigate().refresh();

        Assert.assertEquals(profile.getContact(), newContact,
                "Contact number was not persisted in UI after page refresh (SUT bug: profile/+page.svelte reads user.contact_number instead of user.profile.contact_number)");
        Assert.assertEquals(profile.getCity(), newCity,
                "City was not persisted in UI after page refresh");

        profile.signOut();
        Assert.assertTrue(profile.isRedirectedToLogin(),
                "Member was not redirected to /login after Sign Out");
    }

    @Test(priority = 2, description = "Flow 10 (Sameh): Member Portal full tour (Branches, Attendance, Subscriptions, History, Sign Out)")
    public void memberPortalFullTour() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        MemberDashboardPage dashboard = new MemberLoginPage(driver)
                .open(MEMBER_URL)
                .login(TestConfig.SAMEH_MEMBER_EMAIL, TestConfig.SAMEH_MEMBER_PASSWORD);

        Assert.assertTrue(dashboard.isDashboardDisplayed(), "Member dashboard was not displayed");
        dashboard.waitForLoginToastToDisappear();

        MemberBranchesAttendancePage portal = new MemberBranchesAttendancePage(driver);

        portal.openBranches();
        Assert.assertTrue(portal.isBranchesPageDisplayed(), "Branches page was not displayed");
        List<String> branches = portal.getBranchNames();
        Assert.assertFalse(branches.isEmpty(), "No gym branches were displayed");
        Assert.assertTrue(portal.isYourBranchBadgeDisplayed(), "'Your Branch' badge was not displayed");

        driver.navigate().back();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href='/attendance']")));

        portal.openAttendance();
        Assert.assertTrue(portal.isAttendancePageDisplayed(), "Attendance page was not displayed");

        String expectedMonth = "2026-12";
        String actualMonth = portal.selectAttendanceMonth(expectedMonth);
        Assert.assertEquals(actualMonth, expectedMonth,
                "Attendance month filter did not accept selected month");

        Assert.assertTrue(portal.isAttendanceResultLoaded(),
                "Attendance result (records or empty state) was not displayed");
        if (portal.isNoAttendanceRecordsDisplayed()) {
            Assert.assertTrue(portal.isNoAttendanceDescriptionDisplayed(),
                    "Attendance empty-state description was not displayed");
        }

        driver.navigate().back();
        dashboard.goToSubscription();
        Assert.assertTrue(portal.isSubscriptionsPageDisplayed(), "Subscriptions page was not displayed");

        Assert.assertTrue(portal.isSubscriptionResultLoaded(),
                "Subscription section (Active Plan or No Active Subscription) did not load");

        if (!portal.isNoActiveSubscriptionDisplayed()) {
            String packageName = portal.getPackageName();
            Assert.assertNotNull(packageName, "Package name was null");
            Assert.assertFalse(packageName.trim().isEmpty(), "Package name was empty");

            String planStatus = portal.getPlanStatus();
            Assert.assertNotNull(planStatus, "Subscription status was null");
            Assert.assertTrue(
                    List.of("active", "inactive", "expired", "pending", "suspended", "cancelled")
                            .contains(planStatus.trim().toLowerCase()),
                    "Subscription status is invalid: " + planStatus);

            String expiryDate = portal.getExpiryDate();
            Assert.assertNotNull(expiryDate, "Subscription expiry date was null");
            Assert.assertFalse(expiryDate.trim().isEmpty(), "Subscription expiry date was empty");
        }

        Assert.assertTrue(portal.isHistorySectionLoaded(),
                "Subscription history section did not load");

        driver.navigate().back();
        MemberProfilePage profile = dashboard.goToProfile();
        profile.signOut();
        Assert.assertTrue(profile.isRedirectedToLogin(),
                "Member was not redirected to /login after Sign Out");
    }
}
