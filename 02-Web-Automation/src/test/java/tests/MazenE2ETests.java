package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminDashboardPage;
import pages.AdminLoginPage;
import pages.MemberDetailsPage;
import pages.MemberLoginPage;
import pages.MemberSubscriptionPage;
import pages.MembersPage;
import pages.SubscriptionFormPage;
import pages.SubscriptionsPage;
import utils.TestConfig;

public class MazenE2ETests extends BaseTest {

    private static final String TARGET_PACKAGE = "Package21";

    @Test(priority = 1, description = "Flow 3 (Mazen): Admin creates subscription and verifies active plan in Member PWA")
    public void adminCreateSubscriptionAndVerifyInMemberPwa() {
        AdminDashboardPage dashboard = new AdminLoginPage(driver)
                .open(ADMIN_URL)
                .login(ADMIN_EMAIL, ADMIN_PASSWORD)
                .waitUntilLoaded();

        MembersPage membersPage = new MembersPage(driver).open(ADMIN_URL);
        MemberDetailsPage memberDetails = membersPage.openMemberByEmail(TestConfig.MAZEN_MEMBER_EMAIL);
        int memberId = Integer.parseInt(driver.getCurrentUrl().substring(driver.getCurrentUrl().lastIndexOf('/') + 1));
        memberDetails.openSubscriptionsTab();
        int countBefore = memberDetails.subscriptionCardCount(TARGET_PACKAGE);

        SubscriptionsPage subscriptionsPage = dashboard.goToSubscriptions();
        Assert.assertTrue(subscriptionsPage.isPageLoaded(), "Manage Subscriptions page did not load");

        String adminTab = driver.getWindowHandle();
        boolean created = false;

        try {
            subscriptionsPage.clickAddItem();

            SubscriptionFormPage formPage = new SubscriptionFormPage(driver);
            Assert.assertTrue(formPage.isNewPageLoaded(), "New Subscription form did not load");
            formPage.createSubscription(TestConfig.MAZEN_MEMBER_NAME, TARGET_PACKAGE, "1");

            Assert.assertTrue(formPage.getToastMessage().contains("Successfully created"),
                    "Expected 'Successfully created' toast after subscription creation");
            created = true;

            memberDetails.open(ADMIN_URL, memberId).openSubscriptionsTab();
            Assert.assertTrue(memberDetails.hasActiveSubscriptionCard(TARGET_PACKAGE),
                    "Created active subscription card for " + TARGET_PACKAGE + " was not displayed under Member Subscriptions");
            Assert.assertEquals(memberDetails.subscriptionCardCount(TARGET_PACKAGE), countBefore + 1,
                    "Member subscription card count did not increment by 1");

            openNewTab(MEMBER_URL + "/login");
            new MemberLoginPage(driver)
                    .login(TestConfig.MAZEN_MEMBER_EMAIL, TestConfig.MAZEN_MEMBER_PASSWORD);
            driver.get(MEMBER_URL + "/subscription");

            MemberSubscriptionPage memberSubscriptionPage = new MemberSubscriptionPage(driver);
            Assert.assertTrue(memberSubscriptionPage.isPageLoaded(), "Member Subscriptions page did not load");
            Assert.assertEquals(memberSubscriptionPage.getActiveStatusBadge().toLowerCase(), "active",
                    "Member PWA active plan badge should be active");
            Assert.assertFalse(memberSubscriptionPage.getActivePackageName().isEmpty(),
                    "Member PWA active package name should not be empty");
            Assert.assertFalse(memberSubscriptionPage.getExpiryDate().isEmpty(),
                    "Member PWA active expiry date should not be empty");
        } finally {
            driver.switchTo().window(adminTab);
            if (created) {
                try {
                    memberDetails.open(ADMIN_URL, memberId).openSubscriptionsTab();
                    memberDetails.deleteLastSubscriptionCard(TARGET_PACKAGE);
                } catch (RuntimeException e) {
                    System.err.println("[CLEANUP WARN] Could not delete subscription card: " + e.getMessage());
                }
            }
        }

        logoutAdmin();
    }

    @Test(priority = 2, description = "Flow 4 (Mazen): Front-Desk Kiosk member check-in and check-out updates Latest Attendance")
    public void frontDeskKioskCheckInAndCheckOutFlow() {
        AdminDashboardPage dashboard = new AdminLoginPage(driver)
                .open(ADMIN_URL)
                .login(ADMIN_EMAIL, ADMIN_PASSWORD)
                .waitUntilLoaded();

        dashboard.searchKioskMember(TestConfig.MAZEN_MEMBER_NAME);

        String loginToast = dashboard.logKioskStatus("login");
        Assert.assertTrue(loginToast.contains(TestConfig.MAZEN_MEMBER_NAME + " has logged in"),
                "Check-in toast did not confirm member login. Actual: " + loginToast);
        Assert.assertTrue(dashboard.waitForLatestAttendanceToContain(TestConfig.MAZEN_MEMBER_NAME + " has logged in"),
                "Latest Attendance table did not show member check-in record");

        String logoutToast = dashboard.logKioskStatus("logout");
        Assert.assertTrue(logoutToast.contains(TestConfig.MAZEN_MEMBER_NAME + " has logged out"),
                "Check-out toast did not confirm member logout. Actual: " + logoutToast);
        Assert.assertTrue(dashboard.waitForLatestAttendanceToContain(TestConfig.MAZEN_MEMBER_NAME + " has logged out"),
                "Latest Attendance table did not show member check-out record");

        logoutAdmin();
    }
}
