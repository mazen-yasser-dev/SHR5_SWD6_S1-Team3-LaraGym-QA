package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected static final By TOAST = By.cssSelector("[data-testid='toast'], .toast");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this(driver, 20);
    }

    public BasePage(WebDriver driver, int timeoutInSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        PageFactory.initElements(driver, this);
    }

    protected WebElement visible(By locator) {
        return wait.until(d -> {
            List<WebElement> elements = d.findElements(locator);
            for (WebElement el : elements) {
                try {
                    if (el.isDisplayed()) {
                        return el;
                    }
                } catch (StaleElementReferenceException ignored) {
                }
            }
            return null;
        });
    }

    protected WebElement clickable(By locator) {
        return wait.until(d -> {
            List<WebElement> elements = d.findElements(locator);
            for (WebElement el : elements) {
                try {
                    if (el.isDisplayed() && el.isEnabled()) {
                        return el;
                    }
                } catch (StaleElementReferenceException ignored) {
                }
            }
            return null;
        });
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void click(By locator) {
        StaleElementReferenceException lastError = null;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement el = clickable(locator);
                scrollToCenter(el);
                try {
                    el.click();
                } catch (ElementClickInterceptedException e) {
                    jsClick(el);
                }
                return;
            } catch (StaleElementReferenceException e) {
                lastError = e;
            }
        }
        if (lastError != null) {
            throw lastError;
        }
    }

    protected void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    protected void type(By locator, String text) {
        WebElement el = clickable(locator);
        scrollToCenter(el);
        try {
            el.click();
            el.sendKeys(Keys.chord(Keys.CONTROL, "a"));
            el.sendKeys(Keys.BACK_SPACE);
            el.sendKeys(text);
        } catch (ElementNotInteractableException e) {
            setValueWithScript(el, text);
        }
    }

    protected String getText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText().trim();
    }

    protected String getText(By locator) {
        return visible(locator).getText().trim();
    }

    protected String value(By locator) {
        return visible(locator).getAttribute("value");
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOf(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isDisplayed(By locator) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    protected void waitForUrlContains(String partialUrl) {
        wait.until(ExpectedConditions.urlContains(partialUrl));
    }

    protected void scrollToCenter(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
    }

    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void setValueWithScript(WebElement element, String newValue) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('required');"
                        + "arguments[0].value = arguments[1];"
                        + "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));"
                        + "arguments[0].dispatchEvent(new Event('change', {bubbles: true}));",
                element, newValue);
    }

    protected void waitForSuccessToast() {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(d -> d.findElements(TOAST).stream()
                        .anyMatch(toast -> {
                            try {
                                return toast.isDisplayed()
                                        && toast.getText().toLowerCase().contains("successfully");
                            } catch (StaleElementReferenceException e) {
                                return false;
                            }
                        }));
    }

    protected void acceptConfirmationIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (TimeoutException ignored) {
        }
    }

    protected void openWithRetry(String url, String expectedPathFragment, By readyMarker) {
        for (int attempt = 0; attempt < 2; attempt++) {
            driver.get(url);
            waitForUrlContains(expectedPathFragment);
            try {
                new WebDriverWait(driver, Duration.ofSeconds(12))
                        .until(ExpectedConditions.visibilityOfElementLocated(readyMarker));
                return;
            } catch (TimeoutException e) {
                if (attempt == 1) {
                    throw e;
                }
            }
        }
    }

    protected void showAllTableRows() {
        By pageSizeLocator = By.cssSelector("select.paginator-select");
        By rowsLocator = By.cssSelector("tbody tr");
        By resultsLocator = By.cssSelector("tfoot th");
        List<WebElement> selects = findAll(pageSizeLocator);
        if (selects.isEmpty() || !selects.get(0).isDisplayed()) {
            return;
        }
        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(selects.get(0));
        String current = select.getFirstSelectedOption().getText().trim();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> {
                List<WebElement> f = d.findElements(resultsLocator);
                if (f.isEmpty()) {
                    return false;
                }
                String digits = f.get(0).getText().replaceAll("[^0-9]", "");
                return !digits.isEmpty() && Integer.parseInt(digits) > 0;
            });
        } catch (TimeoutException ignored) {
        }
        int totalResults = 0;
        List<WebElement> footers = findAll(resultsLocator);
        if (!footers.isEmpty()) {
            String digits = footers.get(0).getText().replaceAll("[^0-9]", "");
            if (!digits.isEmpty()) {
                totalResults = Integer.parseInt(digits);
            }
        }
        if (totalResults > 15 && !"100 Items".equals(current)) {
            select.selectByVisibleText("100 Items");
            int target = Math.min(totalResults, 100);
            try {
                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(d -> d.findElements(rowsLocator).size() >= target);
            } catch (TimeoutException ignored) {
            }
        }
    }
}
