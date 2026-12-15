package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MemberProfilePage extends BasePage {

    private static final By CONTACT_FIELD = By.cssSelector("input[type='tel']");
    private static final By CITY_FIELD = By.cssSelector("input[placeholder='City']");
    private static final By SAVE_BUTTON = By.xpath("//button[@type='submit' and contains(.,'Save Changes')]");
    private static final By SIGN_OUT_BUTTON = By.xpath("//button[normalize-space()='Sign Out']");

    public MemberProfilePage(WebDriver driver) {
        super(driver);
    }

    public MemberProfilePage open(String memberBaseUrl) {
        driver.get(memberBaseUrl + "/profile");
        return this;
    }

    public void updateContact(String contact) {
        type(CONTACT_FIELD, contact);
    }

    public void updateCity(String city) {
        type(CITY_FIELD, city);
    }

    public void saveChanges() {
        click(SAVE_BUTTON);
    }

    public boolean isUpdateSuccessful() {
        String message = getText(TOAST);
        return message.contains("Profile updated successfully.");
    }

    public String getContact() {
        return value(CONTACT_FIELD);
    }

    public String getCity() {
        return value(CITY_FIELD);
    }

    public void signOut() {
        visible(CONTACT_FIELD);
        WebElement button = clickable(SIGN_OUT_BUTTON);
        scrollToCenter(button);
        try {
            button.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            jsClick(button);
        }
        waitForUrlContains("/login");
    }

    public boolean isRedirectedToLogin() {
        waitForUrlContains("/login");
        return driver.getCurrentUrl().contains("/login");
    }
}
