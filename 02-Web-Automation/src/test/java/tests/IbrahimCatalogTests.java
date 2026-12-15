package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminLoginPage;
import pages.BillingCycleCreatePage;
import pages.BillingCycleEditPage;
import pages.BillingCyclesPage;
import pages.PackagesPage;
import pages.ServicesPage;

import java.time.Duration;

public class IbrahimCatalogTests extends BaseTest {

    @Test(priority = 1, description = "Flow 5 (Ibrahim): Billing Cycles full CRUD lifecycle (Create, Edit, Delete)")
    public void billingCyclesCreateEditDeleteFlow() {
        String suffix = String.valueOf(System.currentTimeMillis()).substring(7);
        String cycleName = "Auto Cycle " + suffix;
        String updatedCycleName = "Auto Cycle Updated " + suffix;
        String cycleDuration = "30";

        new AdminLoginPage(driver)
                .open(ADMIN_URL)
                .login(ADMIN_EMAIL, ADMIN_PASSWORD)
                .waitUntilLoaded();

        BillingCyclesPage listPage = new BillingCyclesPage(driver).open();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            BillingCycleCreatePage createPage = listPage.openCreate();
            createPage.fillForm(cycleName, cycleDuration);
            createPage.submit();

            wait.until(ExpectedConditions.urlToBe(ADMIN_URL + "/cycles"));
            Assert.assertTrue(listPage.isCyclePresent(cycleName),
                    "Billing cycle should be present after create: " + cycleName);

            BillingCycleEditPage editPage = listPage.clickEditFor(cycleName);
            editPage.fillForm(updatedCycleName, cycleDuration);
            editPage.submit();
            editPage.waitForUpdateToast();

            listPage.open();
            Assert.assertTrue(listPage.isCyclePresent(updatedCycleName),
                    "Billing cycle should be present after edit: " + updatedCycleName);

            listPage.deleteCycle(updatedCycleName);
            Assert.assertFalse(listPage.isCyclePresent(updatedCycleName),
                    "Billing cycle should be removed after delete: " + updatedCycleName);
        } finally {
            try {
                listPage.open();
                if (listPage.isCyclePresent(updatedCycleName)) {
                    listPage.deleteCycle(updatedCycleName);
                } else if (listPage.isCyclePresent(cycleName)) {
                    listPage.deleteCycle(cycleName);
                }
            } catch (RuntimeException ignored) {
            }
        }

        logoutAdmin();
    }

    @Test(priority = 2, description = "Flow 6 (Ibrahim): Services and Packages bundling lifecycle with cleanup")
    public void servicesAndPackagesBundlingFlow() {
        String suffix = String.valueOf(System.currentTimeMillis()).substring(7);
        String serviceName = "Auto Service " + suffix;
        String updatedServiceName = "Auto Service Updated " + suffix;
        String packageName = "Auto Bundle Pkg " + suffix;
        String packageAmount = "150";
        String expectedPrice = "150.00";
        String billingCycle = "Monthly";

        new AdminLoginPage(driver)
                .open(ADMIN_URL)
                .login(ADMIN_EMAIL, ADMIN_PASSWORD)
                .waitUntilLoaded();

        ServicesPage servicesPage = new ServicesPage(driver);
        PackagesPage packagesPage = new PackagesPage(driver);

        try {
            servicesPage.open();
            servicesPage.createService(serviceName, "Automated test gym service");
            Assert.assertTrue(servicesPage.isServicePresent(serviceName),
                    "Service should be present after create: " + serviceName);

            packagesPage.open();
            packagesPage.createPackage(packageName, packageAmount, billingCycle, serviceName);
            Assert.assertTrue(
                    packagesPage.verifyPackageDetails(packageName, billingCycle, "1", expectedPrice),
                    "Package should display Cycle '" + billingCycle + "', 1 Service, and Price " + expectedPrice);

            servicesPage.open();
            servicesPage.editService(serviceName, updatedServiceName, "Updated automated service description");
            Assert.assertTrue(servicesPage.isServicePresent(updatedServiceName),
                    "Service should be present after edit: " + updatedServiceName);

            packagesPage.open();
            packagesPage.deletePackage(packageName);
            Assert.assertFalse(packagesPage.isPackagePresent(packageName),
                    "Package should be removed after delete: " + packageName);

            servicesPage.open();
            servicesPage.deleteService(updatedServiceName);
            Assert.assertFalse(servicesPage.isServicePresent(updatedServiceName),
                    "Service should be removed after delete: " + updatedServiceName);
        } finally {
            try {
                packagesPage.open();
                if (packagesPage.isPackagePresent(packageName)) {
                    packagesPage.deletePackage(packageName);
                }
            } catch (RuntimeException ignored) {
            }
            try {
                servicesPage.open();
                if (servicesPage.isServicePresent(updatedServiceName)) {
                    servicesPage.deleteService(updatedServiceName);
                } else if (servicesPage.isServicePresent(serviceName)) {
                    servicesPage.deleteService(serviceName);
                }
            } catch (RuntimeException ignored) {
            }
        }

        logoutAdmin();
    }
}
