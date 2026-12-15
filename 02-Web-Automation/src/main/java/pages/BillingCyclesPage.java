package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.TestConfig;

import java.time.Duration;
import java.util.List;

public class BillingCyclesPage extends BasePage {

    private static final By ADD_CYCLE_BTN = By.xpath("//header//button[normalize-space()='Add Item']");
    private static final By TABLE_ROWS = By.cssSelector("tbody tr");
    private static final By PAGE_SIZE = By.cssSelector("select.paginator-select");
    private static final By NEXT_PAGE_BTN = By.cssSelector("div.paginator-controls button:last-child");

    public BillingCyclesPage(WebDriver driver) {
        super(driver);
    }

    public BillingCyclesPage open() {
        openWithRetry(TestConfig.ADMIN_URL + "/cycles", "/cycles", TABLE_ROWS);
        showAllRows();
        return this;
    }

    public BillingCyclesPage showAllRows() {
        showAllTableRows();
        return this;
    }

    public BillingCycleCreatePage openCreate() {
        visible(TABLE_ROWS);
        click(ADD_CYCLE_BTN);
        waitForUrlContains("/cycles/new");
        return new BillingCycleCreatePage(driver);
    }

    private boolean findRowAcrossPages(String name) {
        visible(TABLE_ROWS);
        showAllRows();
        By rowLocator = By.xpath("//table//tbody//tr[contains(., '" + name + "')]");
        if (!findAll(rowLocator).isEmpty()) {
            return true;
        }
        for (int i = 0; i < 10; i++) {
            List<WebElement> nextBtns = findAll(NEXT_PAGE_BTN);
            if (nextBtns.isEmpty()) {
                break;
            }
            WebElement next = nextBtns.get(0);
            if (!next.isEnabled() || next.getAttribute("disabled") != null) {
                break;
            }
            List<WebElement> beforeRows = findAll(TABLE_ROWS);
            String firstBefore = beforeRows.isEmpty() ? "" : beforeRows.get(0).getText();
            jsClick(next);
            try {
                new WebDriverWait(driver, Duration.ofSeconds(3)).until(d -> {
                    List<WebElement> afterRows = d.findElements(TABLE_ROWS);
                    return !afterRows.isEmpty() && !afterRows.get(0).getText().equals(firstBefore);
                });
            } catch (Exception e) {
                break;
            }
            if (!findAll(rowLocator).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean isCyclePresent(String name) {
        try {
            return findRowAcrossPages(name);
        } catch (Exception e) {
            return false;
        }
    }

    public BillingCycleEditPage clickEditFor(String name) {
        findRowAcrossPages(name);
        By editBtn = By.xpath("//table//tbody//tr[contains(., '" + name
                + "')]//button[contains(@class, 'variant-filled-primary')]");
        click(editBtn);
        return new BillingCycleEditPage(driver);
    }

    public void deleteCycle(String name) {
        findRowAcrossPages(name);
        By rowLocator = By.xpath("//table//tbody//tr[contains(., '" + name + "')]");
        By deleteBtn = By.xpath("//table//tbody//tr[contains(., '" + name
                + "')]//button[contains(@class, 'variant-filled-error')]");
        click(deleteBtn);
        acceptConfirmationIfPresent();
        wait.until(d -> d.findElements(rowLocator).isEmpty());
    }
}
