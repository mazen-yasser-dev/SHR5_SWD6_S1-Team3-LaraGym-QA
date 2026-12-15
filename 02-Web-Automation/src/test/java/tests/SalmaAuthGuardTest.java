package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminDashboardPage;
import pages.AdminLoginPage;
import pages.MemberLoginPage;
import pages.MemberProfilePage;
import utils.TestConfig;

public class SalmaAuthGuardTest extends BaseTest {

    @Test(priority = 1, description = "Flow 1 (Salma): Admin login, KPI verification, logout, and protected route guard")
    public void adminAuthAndGuard() {
        AdminDashboardPage dashboard = new AdminLoginPage(driver)
                .open(ADMIN_URL)
                .login(ADMIN_EMAIL, ADMIN_PASSWORD);

        Assert.assertTrue(dashboard.waitUntilLoaded().isDisplayed(),
                "Admin dashboard should be visible after login");
        Assert.assertTrue(dashboard.areKpisDisplayed(),
                "Admin dashboard should display all four KPI cards");

        dashboard.clickLogout();
        dashboard.openSubscriptionsDirectly(ADMIN_URL);
        Assert.assertTrue(dashboard.isRedirectedToLogin(),
                "Unauthenticated access to /subscriptions must redirect to /login");
    }

    @Test(priority = 2, description = "Flow 2 (Salma): Member login, profile sign out, and protected route guard")
    public void memberAuthAndGuard() {
        new MemberLoginPage(driver)
                .open(MEMBER_URL)
                .login(TestConfig.SALMA_MEMBER_EMAIL, TestConfig.SALMA_MEMBER_PASSWORD);

        MemberProfilePage profile = new MemberProfilePage(driver).open(MEMBER_URL);
        profile.signOut();
        profile.open(MEMBER_URL);
        Assert.assertTrue(profile.isRedirectedToLogin(),
                "Unauthenticated access to /profile must redirect to /login");
    }
}
