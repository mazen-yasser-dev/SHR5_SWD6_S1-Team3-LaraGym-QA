package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class SubscriptionsPage extends BasePage {

    private static final By TABLE_ROWS = By.cssSelector("tbody tr");

    @FindBy(xpath = "//h3[normalize-space()='Manage Subscriptions']")
    private WebElement pageTitle;

    @FindBy(xpath = "//button[normalize-space()='Add Item']")
    private WebElement addItemButton;

    @FindBy(xpath = "//tfoot//th[contains(normalize-space(),'Results Found')]")
    private WebElement resultsFoundText;

    @FindBy(xpath = "//div[contains(@class,'table-container')]//select")
    private WebElement pageSizeSelect;

    public SubscriptionsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        waitForUrlContains("/subscriptions");
        return isDisplayed(pageTitle);
    }

    public void waitForTableRows() {
        visible(TABLE_ROWS);
    }

    public void clickAddItem() {
        waitForTableRows();
        click(addItemButton);
        waitForUrlContains("/subscriptions/new");
    }

    public int getTotalResults() {
        String text = getText(resultsFoundText);
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    public void selectPageSize(String pageSize) {
        wait.until(ExpectedConditions.visibilityOf(pageSizeSelect));
        new Select(pageSizeSelect).selectByValue(pageSize);
    }

    private By getSubscriptionRowLocator(String memberName, String billingCycle) {
        return By.xpath("(//tbody/tr[td[2]//a[normalize-space()='" + memberName
                + "'] and td[4][normalize-space()='" + billingCycle + "']])[last()]");
    }

    public boolean isSubscriptionDisplayed(String memberName, String billingCycle) {
        return isDisplayed(getSubscriptionRowLocator(memberName, billingCycle));
    }

    public String getSubscriptionStatus(String memberName, String billingCycle) {
        By statusCell = By.xpath("(//tbody/tr[td[2]//a[normalize-space()='" + memberName
                + "'] and td[4][normalize-space()='" + billingCycle + "']])[last()]/td[7]");
        return getText(statusCell);
    }

    public void clickEditSubscription(String memberName, String billingCycle) {
        By editButton = By.xpath("(//tbody/tr[td[2]//a[normalize-space()='" + memberName
                + "'] and td[4][normalize-space()='" + billingCycle
                + "']])[last()]/td[8]//button[contains(@class,'variant-filled-primary')]");
        click(editButton);
    }

    public void deleteSubscription(String memberName, String billingCycle, boolean acceptAlert) {
        By deleteButton = By.xpath("(//tbody/tr[td[2]//a[normalize-space()='" + memberName
                + "'] and td[4][normalize-space()='" + billingCycle
                + "']])[last()]/td[8]//button[contains(@class,'variant-filled-error')]");
        click(deleteButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        if (acceptAlert) {
            alert.accept();
        } else {
            alert.dismiss();
        }
    }

    public void goToLastPage() {
        By clickablePages = By.xpath(
                "//div[contains(@class,'table-container')]//button[not(contains(@class,'pointer-events-none')) and number(normalize-space())=number(normalize-space())]");
        if (!findAll(clickablePages).isEmpty()) {
            By lastPageButton = By.xpath(
                    "(//div[contains(@class,'table-container')]//button[not(contains(@class,'pointer-events-none')) and number(normalize-space())=number(normalize-space())])[last()]");
            click(lastPageButton);
            waitForTableRows();
        }
    }
}
