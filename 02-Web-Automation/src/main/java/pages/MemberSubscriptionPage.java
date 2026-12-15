package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MemberSubscriptionPage extends BasePage {

    private static final By HISTORY_CARDS = By.xpath(
            "//h2[normalize-space()='History']/following-sibling::div/div[contains(@class,'card')]");

    @FindBy(xpath = "//h1[normalize-space()='Subscriptions']")
    private WebElement pageTitle;

    @FindBy(xpath = "//p[normalize-space()='Package']/following-sibling::p[1]")
    private WebElement activePackageName;

    @FindBy(xpath = "//h2[normalize-space()='Active Plan']/following-sibling::div//span[contains(@class,'badge')]")
    private WebElement activeStatusBadge;

    @FindBy(xpath = "//p[normalize-space()='Expiry Date']/following-sibling::p[1]")
    private WebElement activeExpiryDate;

    @FindBy(xpath = "//p[normalize-space()='No Active Subscription']")
    private WebElement noActiveSubscriptionText;

    @FindBy(xpath = "//p[normalize-space()='No subscription history yet.']")
    private WebElement noHistoryText;

    public MemberSubscriptionPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        waitForUrlContains("/subscription");
        return isDisplayed(pageTitle);
    }

    public String getActivePackageName() {
        return getText(activePackageName);
    }

    public String getActiveStatusBadge() {
        return getText(activeStatusBadge);
    }

    public String getExpiryDate() {
        return getText(activeExpiryDate);
    }

    public boolean isNoActiveSubscriptionDisplayed() {
        return isDisplayed(noActiveSubscriptionText);
    }

    public boolean isNoHistoryDisplayed() {
        return isDisplayed(noHistoryText);
    }

    public int getHistoryCount() {
        return findAll(HISTORY_CARDS).size();
    }
}
