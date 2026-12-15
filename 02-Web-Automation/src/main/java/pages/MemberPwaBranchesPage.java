package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MemberPwaBranchesPage extends BasePage {

    private static final By PAGE_TITLE = By.xpath("//h1[normalize-space()='Gym Branches']");
    private static final By LOADING_PLACEHOLDERS = By.cssSelector("div.animate-pulse");

    private final String baseUrl;

    public MemberPwaBranchesPage(WebDriver driver, String baseUrl) {
        super(driver);
        this.baseUrl = baseUrl;
    }

    public MemberPwaBranchesPage openBranches() {
        driver.get(baseUrl + "/branches");
        visible(PAGE_TITLE);
        awaitBranchesRendered();
        return this;
    }

    public MemberPwaBranchesPage refreshBranches() {
        driver.navigate().refresh();
        visible(PAGE_TITLE);
        awaitBranchesRendered();
        return this;
    }

    private void awaitBranchesRendered() {
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(d -> d.findElements(LOADING_PLACEHOLDERS).stream().noneMatch(WebElement::isDisplayed));
    }

    private By cardFor(String branchName) {
        return By.xpath("//div[contains(@class,'card')][.//h3[normalize-space()='" + branchName + "']]");
    }

    public boolean showsBranch(String branchName) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(ExpectedConditions.presenceOfElementLocated(cardFor(branchName)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean branchIsGone(String branchName) {
        for (int attempt = 0; attempt < 4; attempt++) {
            if (findAll(cardFor(branchName)).isEmpty()) {
                return true;
            }
            refreshBranches();
        }
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.numberOfElementsToBe(cardFor(branchName), 0));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isMarkedAsYourBranch(String branchName) {
        List<WebElement> cards = findAll(cardFor(branchName));
        if (cards.isEmpty()) {
            return false;
        }
        List<WebElement> badges = cards.get(0).findElements(
                By.xpath(".//span[contains(@class,'badge')][normalize-space()='Your Branch']"));
        return !badges.isEmpty() && badges.get(0).isDisplayed();
    }
}
