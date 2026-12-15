package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class BranchesPage extends BasePage {

    private static final By HEADING = By.xpath("//h3[normalize-space()='Manage Branches']");
    private static final By ROWS = By.cssSelector("tbody tr");
    private static final By PAGE_SIZE = By.cssSelector("select.paginator-select");
    private static final By ADD_ITEM = By.xpath("//button[normalize-space()='Add Item']");
    private static final By NAME = By.cssSelector("input[name='name']");
    private static final By STATUS = By.cssSelector("select[name='status']");
    private static final By DESCRIPTION = By.cssSelector("textarea[name='description']");
    private static final By SUBMIT = By.xpath("//form//button[@type='submit']");
    private static final By DELETE_BUTTON = By.cssSelector("button.variant-filled-error");

    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    public BranchesPage open(String baseUrl) {
        driver.get(baseUrl + "/branches");
        waitForUrlContains("/branches");
        visible(ROWS);
        showAllRows();
        return this;
    }

    public BranchesPage showAllRows() {
        showAllTableRows();
        return this;
    }

    public boolean isLoaded() {
        return isDisplayed(HEADING) && isDisplayed(ADD_ITEM);
    }

    public List<String> branchNames() {
        return findAll(By.cssSelector("tbody tr a[href^='/branches/']")).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .collect(Collectors.toList());
    }

    public boolean hasBranch(String branchName) {
        return branchNames().contains(branchName);
    }

    public BranchesPage createBranch(String name, String status, String description) {
        click(ADD_ITEM);
        waitForUrlContains("/branches/new");
        type(NAME, name);
        new Select(visible(STATUS)).selectByValue(status);
        type(DESCRIPTION, description);
        click(SUBMIT);
        waitForSuccessToast();
        visible(HEADING);
        visible(ROWS);
        showAllRows();
        wait.until(d -> !d.findElements(By.xpath("//tbody/tr[.//a[normalize-space()='" + name + "']]")).isEmpty());
        return this;
    }

    public BranchesPage deleteBranch(String branchName) {
        showAllRows();
        By row = By.xpath("//tbody/tr[.//a[normalize-space()='" + branchName + "']]");
        List<WebElement> rows = findAll(row);
        if (rows.isEmpty()) {
            return this;
        }
        rows.get(0).findElement(DELETE_BUTTON).click();
        acceptConfirmationIfPresent();
        wait.until(d -> d.findElements(row).isEmpty());
        return this;
    }
}
