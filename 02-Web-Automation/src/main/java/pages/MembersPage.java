package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class MembersPage extends BasePage {

    private static final By HEADING = By.cssSelector("main h3.h3");
    private static final By ROWS = By.cssSelector("tbody tr");
    private static final By PAGE_SIZE = By.cssSelector("select.paginator-select");
    private static final By ADD_ITEM = By.xpath("//button[normalize-space()='Add Item']");
    private static final By RESULTS = By.cssSelector("tfoot th");

    public MembersPage(WebDriver driver) {
        super(driver);
    }

    public MembersPage open(String baseUrl) {
        driver.get(baseUrl + "/members");
        waitForUrlContains("/members");
        visible(ROWS);
        return this;
    }

    public boolean isLoaded() {
        return isDisplayed(ROWS) && getText(HEADING).contains("Manage Members");
    }

    public MembersPage showAllRows() {
        showAllTableRows();
        return this;
    }

    public int rowCount() {
        return findAll(ROWS).size();
    }

    public int resultsFound() {
        String digits = getText(RESULTS).replaceAll("[^0-9]", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }

    public MemberDetailsPage openMemberByEmail(String email) {
        showAllRows();
        By linkLocator = By.xpath("//tbody/tr[.//a[@href='mailto:" + email + "']]//a[starts-with(@href,'/members/')]");
        WebElement link = visible(linkLocator);
        String href = link.getAttribute("href");
        click(linkLocator);
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("/members/"));
        } catch (org.openqa.selenium.TimeoutException e) {
            if (href != null && !href.isBlank()) {
                driver.get(href);
            } else {
                jsClick(visible(linkLocator));
            }
            waitForUrlContains("/members/");
        }
        return new MemberDetailsPage(driver);
    }

    public void openAddForm() {
        click(ADD_ITEM);
        waitForUrlContains("/members/new");
    }
}
