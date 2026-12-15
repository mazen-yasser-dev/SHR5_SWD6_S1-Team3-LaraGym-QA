package tests;

import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminLoginPage;
import pages.BranchesPage;
import pages.MemberDetailsPage;
import pages.MemberLoginPage;
import pages.MemberPwaBranchesPage;
import pages.MembersPage;
import utils.TestConfig;

public class HanyMembersBranchesTests extends BaseTest {

    @Test(priority = 1, description = "Flow 7 (Hany): Admin updates member profile and newsletter toggle and verifies persistence")
    public void memberProfileAndNewsletterUpdatePersists() {
        String stamp = String.valueOf(System.currentTimeMillis());
        String newContact = "010" + stamp.substring(stamp.length() - 7);
        String newAddress = "Automation Street " + stamp.substring(stamp.length() - 6);

        new AdminLoginPage(driver)
                .open(ADMIN_URL)
                .login(ADMIN_EMAIL, ADMIN_PASSWORD);

        MembersPage members = new MembersPage(driver).open(ADMIN_URL);
        Assert.assertTrue(members.isLoaded(), "Members list did not load after admin login");

        MemberDetailsPage member = members.openMemberByEmail(TestConfig.HANY_MEMBER_EMAIL);
        int memberId = memberIdFromUrl();
        Assert.assertTrue(member.isLoaded(), "Member details page did not open for " + TestConfig.HANY_MEMBER_EMAIL);
        Assert.assertEquals(member.getEmail(), TestConfig.HANY_MEMBER_EMAIL, "Opened the wrong member record");

        String originalContact = member.getContactNumber();
        String originalAddress = member.getAddress();
        String originalCity = member.getCity();
        String originalState = member.getState();
        String originalPostcode = member.getPostcode();
        boolean originalNewsletter = member.isNewsletterSubscribed();

        try {
            member.setContactNumber(newContact)
                    .setAddress(newAddress);

            if (originalCity.isEmpty()) {
                member.setCity("Cairo");
            }
            if (originalState.isEmpty()) {
                member.setState("Cairo");
            }
            if (originalPostcode.isEmpty()) {
                member.setPostcode("11511");
            }

            member.toggleNewsletter();
            Assert.assertNotEquals(member.isNewsletterSubscribed(), originalNewsletter,
                    "Newsletter switch did not change before saving");

            member.save();
            member.refreshPage();

            Assert.assertEquals(member.getContactNumber(), newContact,
                    "Contact number did not persist after refresh");
            Assert.assertEquals(member.getAddress(), newAddress,
                    "Address did not persist after refresh");
            Assert.assertEquals(member.isNewsletterSubscribed(), !originalNewsletter,
                    "Newsletter switch did not persist after refresh");
        } finally {
            restoreMember(memberId, originalContact, originalAddress, originalCity,
                    originalState, originalPostcode, originalNewsletter);
        }

        logoutAdmin();
    }

    @Test(priority = 2, description = "Flow 8 (Hany): Branch creation, member assignment, cross-app PWA verification, and deletion")
    public void branchLifecycleAcrossAdminAndMemberApp() {
        String branchName = "Test-Branch-" + System.currentTimeMillis();
        String branchDescription = "Automated lifecycle test branch";

        new AdminLoginPage(driver)
                .open(ADMIN_URL)
                .login(ADMIN_EMAIL, ADMIN_PASSWORD);

        String adminWindow = driver.getWindowHandle();
        BranchesPage branches = new BranchesPage(driver).open(ADMIN_URL);
        Assert.assertTrue(branches.isLoaded(), "Branches page did not load");

        try {
            branches.createBranch(branchName, "active", branchDescription);
            Assert.assertTrue(branches.hasBranch(branchName),
                    "New branch '" + branchName + "' is not listed on the branches page");

            MembersPage members = new MembersPage(driver).open(ADMIN_URL);
            MemberDetailsPage member = members.openMemberByEmail(TestConfig.HANY_MEMBER_EMAIL);
            member.openBranchesTab();
            member.selectBranch(branchName);
            member.saveBranches();
            Assert.assertTrue(member.branchAssignmentPersists(branchName),
                    "Branch assignment did not persist on the member record after reload");

            driver.switchTo().newWindow(WindowType.TAB);
            String memberWindow = driver.getWindowHandle();
            new MemberLoginPage(driver)
                    .open(MEMBER_URL)
                    .login(TestConfig.HANY_MEMBER_EMAIL, TestConfig.HANY_MEMBER_PASSWORD);

            MemberPwaBranchesPage pwa = new MemberPwaBranchesPage(driver, MEMBER_URL).openBranches();
            Assert.assertTrue(pwa.showsBranch(branchName),
                    "The new branch is not visible in the Member PWA branches list");
            Assert.assertTrue(pwa.isMarkedAsYourBranch(branchName),
                    "The new branch is not marked as 'Your Branch' in the Member PWA");

            driver.switchTo().window(adminWindow);
            MemberDetailsPage assignedMember = new MembersPage(driver)
                    .open(ADMIN_URL)
                    .openMemberByEmail(TestConfig.HANY_MEMBER_EMAIL);
            assignedMember.openBranchesTab();
            assignedMember.removeBranch(branchName);
            assignedMember.saveBranches();
            Assert.assertFalse(assignedMember.branchAssignmentPersists(branchName),
                    "Branch is still assigned to the member after removal");

            branches.open(ADMIN_URL);
            branches.deleteBranch(branchName);
            Assert.assertFalse(branches.hasBranch(branchName),
                    "Branch '" + branchName + "' is still listed after deletion");

            driver.switchTo().window(memberWindow);
            pwa.refreshBranches();
            Assert.assertTrue(pwa.branchIsGone(branchName),
                    "The deleted branch is still visible in the Member PWA");
        } finally {
            driver.switchTo().window(adminWindow);
            cleanupBranch(branchName);
        }

        logoutAdmin();
    }

    private void restoreMember(int memberId, String contact, String address, String city,
                               String state, String postcode, boolean newsletter) {
        try {
            MemberDetailsPage page = new MemberDetailsPage(driver).open(ADMIN_URL, memberId);
            page.awaitLoaded();
            page.restoreField("contact_number", contact)
                    .restoreField("address", address)
                    .restoreField("city", city)
                    .restoreField("state", state)
                    .restoreField("postcode", postcode);
            if (page.isNewsletterSubscribed() != newsletter) {
                page.toggleNewsletter();
            }
            page.save();
            page.refreshPage();
        } catch (RuntimeException ignored) {
        }
    }

    private void cleanupBranch(String branchName) {
        try {
            MemberDetailsPage member = new MembersPage(driver)
                    .open(ADMIN_URL)
                    .openMemberByEmail(TestConfig.HANY_MEMBER_EMAIL);
            member.openBranchesTab();
            member.removeBranch(branchName);
            member.saveBranches();
        } catch (RuntimeException ignored) {
        }
        try {
            BranchesPage branches = new BranchesPage(driver).open(ADMIN_URL);
            if (branches.hasBranch(branchName)) {
                branches.deleteBranch(branchName);
            }
        } catch (RuntimeException ignored) {
        }
    }

    private int memberIdFromUrl() {
        String url = driver.getCurrentUrl();
        String tail = url.substring(url.lastIndexOf('/') + 1);
        return Integer.parseInt(tail);
    }
}
