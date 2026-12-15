package tests;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.AdminDashboardPage;
import pages.AdminLoginPage;
import utils.TestConfig;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected WebDriver driver;

    protected static final String ADMIN_URL = TestConfig.ADMIN_URL;
    protected static final String MEMBER_URL = TestConfig.MEMBER_URL;
    protected static final String ADMIN_EMAIL = TestConfig.ADMIN_EMAIL;
    protected static final String ADMIN_PASSWORD = TestConfig.ADMIN_PASSWORD;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        if ("edge".equalsIgnoreCase(TestConfig.BROWSER)) {
            EdgeOptions options = new EdgeOptions();
            if (TestConfig.HEADLESS) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1440,1000");
            driver = new EdgeDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.password_manager_leak_detection", false);
            options.setExperimentalOption("prefs", prefs);
            if (TestConfig.HEADLESS) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1440,1000");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--no-sandbox");
            options.addArguments("--incognito");
            options.addArguments("--disable-features=PasswordLeakDetection,SafeBrowsingPasswordCheck");
            driver = new ChromeDriver(options);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        if (!TestConfig.HEADLESS) {
            driver.manage().window().maximize();
        } else {
            driver.manage().window().setSize(new Dimension(1440, 1000));
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            if (result.getStatus() == ITestResult.FAILURE && driver instanceof TakesScreenshot screenshotDriver) {
                try {
                    result.setAttribute("failureScreenshot", screenshotDriver.getScreenshotAs(OutputType.BASE64));
                } catch (Exception ignored) {
                }
            }
            driver.quit();
            driver = null;
        }
    }

    protected void openNewTab(String url) {
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(url);
    }

    protected void logoutAdmin() {
        new AdminDashboardPage(driver).clickLogout();
        Assert.assertTrue(new AdminLoginPage(driver).isDisplayed(),
                "Logout did not return to Admin Login page");
    }
}
