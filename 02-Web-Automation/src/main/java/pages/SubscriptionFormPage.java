package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class SubscriptionFormPage extends BasePage {

    @FindBy(css = "header.card-header h3.h3")
    private WebElement pageTitle;

    @FindBy(xpath = "//label[span[normalize-space()='User']]//input[not(@type='hidden')]")
    private WebElement userSearchInput;

    @FindBy(xpath = "//label[span[normalize-space()='Package']]//input[not(@type='hidden')]")
    private WebElement packageSearchInput;

    @FindBy(name = "interval")
    private WebElement intervalInput;

    @FindBy(name = "status")
    private WebElement statusDropdown;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//button[@type='button' and normalize-space()='Cancel']")
    private WebElement cancelButton;

    @FindBy(css = "[data-testid='toast'], .toast")
    private WebElement toastMessage;

    public SubscriptionFormPage(WebDriver driver) {
        super(driver);
    }

    public boolean isNewPageLoaded() {
        waitForUrlContains("/subscriptions/new");
        return isDisplayed(pageTitle) && getText(pageTitle).equals("New Subscription");
    }

    public boolean isEditPageLoaded() {
        waitForUrlContains("/subscriptions/");
        return isDisplayed(pageTitle) && getText(pageTitle).equals("Edit Subscription");
    }

    public void selectUser(String memberName) {
        By option = By.xpath(
                "//div[contains(@class,'svelte-select-list')]//div[contains(@class,'list-item')]//div[contains(@class,'item') and normalize-space()='"
                        + memberName + "']");
        for (int attempt = 0; attempt < 2; attempt++) {
            type(userSearchInput, memberName);
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                        .ignoring(org.openqa.selenium.StaleElementReferenceException.class)
                        .until(d -> d.findElements(option).stream().anyMatch(WebElement::isDisplayed));
                click(option);
                return;
            } catch (org.openqa.selenium.TimeoutException e) {
                if (attempt == 1) {
                    throw e;
                }
            }
        }
    }

    public void selectPackage(String packageName) {
        By option = By.xpath(
                "//div[contains(@class,'svelte-select-list')]//div[contains(@class,'list-item')]//div[contains(@class,'item') and contains(normalize-space(),'"
                        + packageName + "')]");
        for (int attempt = 0; attempt < 2; attempt++) {
            type(packageSearchInput, packageName);
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                        .ignoring(org.openqa.selenium.StaleElementReferenceException.class)
                        .until(d -> d.findElements(option).stream().anyMatch(WebElement::isDisplayed));
                click(option);
                return;
            } catch (org.openqa.selenium.TimeoutException e) {
                if (attempt == 1) {
                    throw e;
                }
            }
        }
    }

    public void enterInterval(String interval) {
        wait.until(ExpectedConditions.elementToBeClickable(intervalInput));
        type(intervalInput, interval);
    }

    public void selectStatus(String statusValue) {
        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown));
        new Select(statusDropdown).selectByValue(statusValue.toLowerCase());
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public void clickCancel() {
        click(cancelButton);
    }

    public void createSubscription(String memberName, String packageName, String interval) {
        selectUser(memberName);
        selectPackage(packageName);
        enterInterval(interval);
        clickSubmit();
    }

    public String getToastMessage() {
        return getText(toastMessage);
    }
}
