package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class MemberDetailsPage extends BasePage {

    private static final By HEADING = By.xpath("//h3[normalize-space()='Member Profile']");
    private static final By BRANCHES_HEADING = By.xpath("//h3[normalize-space()='Member Branches']");
    private static final By SUBSCRIPTIONS_HEADING = By.xpath("//h3[normalize-space()='Member Subscriptions']");

    private static final By EMAIL = By.cssSelector("input[name='email']");
    private static final By STATUS = By.cssSelector("select[name='status']");
    private static final By CONTACT = By.cssSelector("input[name='contact_number']");
    private static final By ADDRESS = By.cssSelector("input[name='address']");
    private static final By CITY = By.cssSelector("input[name='city']");
    private static final By STATE = By.cssSelector("input[name='state']");
    private static final By POSTCODE = By.cssSelector("input[name='postcode']");
    private static final By NEWSLETTER = By.cssSelector("[data-testid='slide-toggle']");
    private static final By SUBMIT = By.xpath("//form//button[@type='submit']");
    private static final By TAB_SUBSCRIPTIONS = By.xpath("//nav[contains(@class,'user-nav')]//a[normalize-space()='Subscriptions']");
    private static final By TAB_BRANCHES = By.xpath("//nav[contains(@class,'user-nav')]//a[normalize-space()='Branches']");
    private static final By BRANCH_SELECT = By.cssSelector(".svelte-select.multi");
    private static final By BRANCH_OPTIONS = By.cssSelector(".svelte-select-list .list-item");
    private static final By SUBSCRIPTION_CARDS = By.cssSelector("div.card header.subscription-title");
    private static final By MODAL_CONFIRM_BTN = By.xpath("//button[normalize-space()='Confirm']");

    public MemberDetailsPage(WebDriver driver) {
        super(driver);
    }

    public MemberDetailsPage open(String baseUrl, int memberId) {
        String targetUrl = baseUrl + "/members/" + memberId;
        for (int attempt = 0; attempt < 2; attempt++) {
            driver.get(targetUrl);
            waitForUrlContains("/members/" + memberId);
            try {
                new WebDriverWait(driver, Duration.ofSeconds(12))
                        .until(ExpectedConditions.visibilityOfElementLocated(HEADING));
                return this;
            } catch (TimeoutException e) {
                if (attempt == 1) {
                    throw e;
                }
            }
        }
        return this;
    }

    public boolean isLoaded() {
        return isDisplayed(HEADING);
    }

    public MemberDetailsPage awaitLoaded() {
        visible(HEADING);
        return this;
    }

    public String getEmail() {
        return value(EMAIL);
    }

    public String getContactNumber() {
        return value(CONTACT);
    }

    public String getAddress() {
        return value(ADDRESS);
    }

    public String getCity() {
        return value(CITY);
    }

    public String getState() {
        return value(STATE);
    }

    public String getPostcode() {
        return value(POSTCODE);
    }

    public String getStatus() {
        return new Select(visible(STATUS)).getFirstSelectedOption().getText().trim();
    }

    public MemberDetailsPage setContactNumber(String val) {
        type(CONTACT, val);
        return this;
    }

    public MemberDetailsPage setAddress(String val) {
        type(ADDRESS, val);
        return this;
    }

    public MemberDetailsPage setCity(String val) {
        type(CITY, val);
        return this;
    }

    public MemberDetailsPage setState(String val) {
        type(STATE, val);
        return this;
    }

    public MemberDetailsPage setPostcode(String val) {
        type(POSTCODE, val);
        return this;
    }

    public boolean isNewsletterSubscribed() {
        String state = visible(NEWSLETTER).getAttribute("aria-checked");
        return "1".equals(state) || "true".equals(state);
    }

    public MemberDetailsPage toggleNewsletter() {
        click(NEWSLETTER);
        return this;
    }

    public void save() {
        click(SUBMIT);
        waitForSuccessToast();
        visible(HEADING);
        clickable(SUBMIT);
    }

    public MemberDetailsPage refreshPage() {
        driver.navigate().refresh();
        visible(HEADING);
        clickable(SUBMIT);
        return this;
    }

    public MemberDetailsPage openBranchesTab() {
        click(TAB_BRANCHES);
        visible(BRANCHES_HEADING);
        return this;
    }

    public MemberDetailsPage selectBranch(String branchName) {
        WebElement select = clickable(BRANCH_SELECT);
        select.click();
        WebElement search = select.findElement(By.cssSelector("input:not([type='hidden'])"));
        search.sendKeys(branchName);
        wait.until(d -> findAll(BRANCH_OPTIONS).stream()
                .anyMatch(option -> option.getText().trim().equals(branchName)));
        By itemLocator = By.xpath(
                "//div[contains(@class,'svelte-select-list')]//div[contains(@class,'list-item')]//div[contains(@class,'item') and normalize-space()='"
                        + branchName + "']");
        click(itemLocator);
        visible(BRANCHES_HEADING).click();
        return this;
    }

    public MemberDetailsPage removeBranch(String branchName) {
        try {
            wait.until(d -> selectedBranches().stream().anyMatch(branchName::equals));
        } catch (TimeoutException e) {
            throw new IllegalStateException("Branch '" + branchName + "' is not assigned to this member");
        }
        WebElement select = visible(BRANCH_SELECT);
        for (WebElement chip : select.findElements(By.cssSelector(".multi-item"))) {
            WebElement label = chip.findElement(By.cssSelector(".multi-item-text"));
            if (label.getText().trim().equals(branchName)) {
                chip.findElement(By.cssSelector(".multi-item-clear")).click();
                wait.until(d -> selectedBranches().stream().noneMatch(branchName::equals));
                return this;
            }
        }
        throw new IllegalStateException("Branch '" + branchName + "' is not assigned to this member");
    }

    public List<String> selectedBranches() {
        WebElement select = visible(BRANCH_SELECT);
        List<String> names = new ArrayList<>();
        for (WebElement chip : select.findElements(By.cssSelector(".multi-item-text"))) {
            String label = chip.getText().trim();
            if (!label.isEmpty()) {
                names.add(label);
            }
        }
        return names;
    }

    public void saveBranches() {
        click(SUBMIT);
        waitForSuccessToast();
        visible(BRANCHES_HEADING);
        clickable(SUBMIT);
    }

    public boolean branchAssignmentPersists(String branchName) {
        driver.navigate().refresh();
        visible(HEADING);
        openBranchesTab();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(d -> {
                        WebElement hidden = d.findElement(By.cssSelector(".svelte-select input[type='hidden']"));
                        String stored = hidden.getAttribute("value");
                        return stored != null && stored.contains(branchName);
                    });
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public MemberDetailsPage openSubscriptionsTab() {
        click(TAB_SUBSCRIPTIONS);
        visible(SUBSCRIPTIONS_HEADING);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(d -> !d.findElements(SUBSCRIPTION_CARDS).isEmpty());
        } catch (TimeoutException ignored) {
        }
        return this;
    }

    public int subscriptionCardCount(String packageName) {
        By matching = By.xpath("//div[contains(@class,'card')][.//header[contains(@class,'subscription-title') and contains(normalize-space(),'"
                + packageName + "')]]");
        return findAll(matching).size();
    }

    public boolean hasActiveSubscriptionCard(String packageName) {
        By activeCard = By.xpath("//div[contains(@class,'card')][.//header[contains(@class,'subscription-title') and contains(normalize-space(),'"
                + packageName + "') and contains(translate(normalize-space(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'active')]]");
        return isDisplayed(activeCard);
    }

    public void deleteLastSubscriptionCard(String packageName) {
        int before = subscriptionCardCount(packageName);
        if (before == 0) {
            return;
        }
        By deleteBtn = By.xpath("(//div[contains(@class,'card')][.//header[contains(@class,'subscription-title') and contains(normalize-space(),'"
                + packageName + "')]])[last()]//footer//button[.//span[contains(@class,'text-red-500')]]");
        click(deleteBtn);
        click(MODAL_CONFIRM_BTN);
        waitForSuccessToast();
        wait.until(d -> subscriptionCardCount(packageName) < before);
    }

    public MemberDetailsPage restoreField(String fieldName, String originalValue) {
        WebElement field = visible(By.cssSelector("input[name='" + fieldName + "']"));
        if (originalValue == null || originalValue.isEmpty()) {
            setValueWithScript(field, "");
        } else {
            field.clear();
            field.sendKeys(originalValue);
        }
        return this;
    }
}
