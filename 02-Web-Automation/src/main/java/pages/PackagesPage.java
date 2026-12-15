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

public class PackagesPage extends BasePage {

    private static final By ADD_PACKAGE_BTN = By.xpath("//header//button[normalize-space()='Add Item']");
    private static final By TABLE_ROWS = By.cssSelector("tbody tr");
    private static final By PAGE_SIZE = By.cssSelector("select.paginator-select");
    private static final By NEXT_PAGE_BTN = By.cssSelector("div.paginator-controls button:last-child");

    private static final By INPUT_NAME = By.cssSelector("main form input[name='name']");
    private static final By INPUT_AMOUNT = By.cssSelector("main form input[name='amount']");
    private static final By SUBMIT_BTN = By.cssSelector("main form button[type='submit']");

    public PackagesPage(WebDriver driver) {
        super(driver);
    }

    public PackagesPage open() {
        openWithRetry(TestConfig.ADMIN_URL + "/packages", "/packages", TABLE_ROWS);
        showAllRows();
        return this;
    }

    public PackagesPage showAllRows() {
        showAllTableRows();
        return this;
    }

    public void createPackage(String packageName, String amount, String cycleName, String serviceName) {
        visible(TABLE_ROWS);
        click(ADD_PACKAGE_BTN);
        waitForUrlContains("/packages/new");

        visible(SUBMIT_BTN);
        type(INPUT_NAME, packageName);
        type(INPUT_AMOUNT, amount);

        selectSvelteOption("Billing Cycle", cycleName);
        selectSvelteOption("Services", serviceName);

        click(SUBMIT_BTN);
        wait.until(ExpectedConditions.urlToBe(TestConfig.ADMIN_URL + "/packages"));
    }

    private void selectSvelteOption(String labelText, String optionText) {
        By svelteInput = By.xpath("//main//form//label[.//span[normalize-space()='" + labelText
                + "']]//div[contains(@class, 'svelte-select')]//input[not(@type='hidden')]");
        WebElement input = clickable(svelteInput);
        scrollToCenter(input);
        input.click();
        input.sendKeys(optionText);

        By dropdownItem = By.xpath(
                "//div[contains(@class,'svelte-select-list')]//div[contains(@class,'list-item')]//div[contains(@class,'item') and contains(normalize-space(),'"
                        + optionText + "')]");
        click(dropdownItem);
    }

    public boolean verifyPackageDetails(String packageName, String expectedCycle,
                                        String expectedServicesCount, String expectedPrice) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(d -> findRowAcrossPages(packageName));
        } catch (Exception e) {
            return false;
        }
        WebElement row = driver.findElement(By.xpath("//table//tbody//tr[contains(., '" + packageName + "')]"));
        String rowText = row.getText();
        return rowText.contains(expectedCycle)
                && rowText.contains(expectedServicesCount)
                && rowText.contains(expectedPrice);
    }

    public void deletePackage(String packageName) {
        findRowAcrossPages(packageName);
        By rowLocator = By.xpath("//table//tbody//tr[contains(., '" + packageName + "')]");
        By deleteBtn = By.xpath("//table//tbody//tr[contains(., '" + packageName
                + "')]//button[contains(@class, 'variant-filled-error')]");
        click(deleteBtn);
        acceptConfirmationIfPresent();
        wait.until(d -> d.findElements(rowLocator).isEmpty());
    }

    public boolean isPackagePresent(String name) {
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
