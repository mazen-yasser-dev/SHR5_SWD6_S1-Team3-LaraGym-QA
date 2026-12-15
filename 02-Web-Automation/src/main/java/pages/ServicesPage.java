package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.TestConfig;

import java.time.Duration;
import java.util.List;

public class ServicesPage extends BasePage {

    private static final By ADD_SERVICE_BTN = By.xpath("//header//button[normalize-space()='Add Item']");
    private static final By TABLE_ROWS = By.cssSelector("tbody tr");
    private static final By PAGE_SIZE = By.cssSelector("select.paginator-select");
    private static final By NEXT_PAGE_BTN = By.cssSelector("div.paginator-controls button:last-child");

    private static final By INPUT_NAME = By.cssSelector("main form input[name='name']");
    private static final By INPUT_DESCRIPTION = By.cssSelector("main form textarea[name='description']");
    private static final By SUBMIT_BTN = By.cssSelector("main form button[type='submit']");

    public ServicesPage(WebDriver driver) {
        super(driver);
    }

    public ServicesPage open() {
        openWithRetry(TestConfig.ADMIN_URL + "/services", "/services", TABLE_ROWS);
        showAllRows();
        return this;
    }

    public ServicesPage showAllRows() {
        showAllTableRows();
        return this;
    }

    public void createService(String name, String description) {
        visible(TABLE_ROWS);
        click(ADD_SERVICE_BTN);
        waitForUrlContains("/services/new");

        visible(SUBMIT_BTN);
        type(INPUT_NAME, name);
        type(INPUT_DESCRIPTION, description);
        click(SUBMIT_BTN);

        wait.until(ExpectedConditions.urlToBe(TestConfig.ADMIN_URL + "/services"));
    }

    public void editService(String oldName, String newName, String newDescription) {
        findRowAcrossPages(oldName);
        By editBtn = By.xpath("//table//tbody//tr[contains(., '" + oldName
                + "')]//button[contains(@class, 'variant-filled-primary')]");
        click(editBtn);

        visible(SUBMIT_BTN);
        type(INPUT_NAME, newName);
        type(INPUT_DESCRIPTION, newDescription);
        click(SUBMIT_BTN);

        visible(TOAST);
        open();
    }

    public void deleteService(String name) {
        findRowAcrossPages(name);
        By rowLocator = By.xpath("//table//tbody//tr[contains(., '" + name + "')]");
        By deleteBtn = By.xpath("//table//tbody//tr[contains(., '" + name
                + "')]//button[contains(@class, 'variant-filled-error')]");
        click(deleteBtn);
        acceptConfirmationIfPresent();
        wait.until(d -> d.findElements(rowLocator).isEmpty());
    }

    public boolean isServicePresent(String name) {
        try {
            return findRowAcrossPages(name);
        } catch (Exception e) {
            return false;
        }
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
}
