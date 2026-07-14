package tests.base;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import core.browser.BrowserManager;
import handlers.popup.CookieConsentHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public abstract class BaseTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(BaseTest.class);

    protected Page page;
    private BrowserManager browserManager;

    @BeforeMethod
    public void setUp() {
        LOGGER.info("[ACTION] Test setup started");
        browserManager = new BrowserManager();
        page = browserManager.newPage();
        CookieConsentHandler.acceptAll(page);
        LOGGER.info("[ACTION] Test setup completed");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        try {
            if (!result.isSuccess() && page != null) {
                String testName = result.getMethod().getMethodName();
                String screenshotPath = "screenshots/" + testName + ".png";
                LOGGER.info("[ACTION] Capture screenshot for failed test: {}", screenshotPath);
                createDirectory("screenshots");
                try {
                    page.screenshot(new Page.ScreenshotOptions()
                            .setPath(Paths.get(screenshotPath))
                            .setFullPage(true));
                    browserManager.saveTrace(testName);
                } catch (PlaywrightException exception) {
                    LOGGER.warn("[ACTION] Skip failure artifacts because page/context is already closed", exception);
                }
            }
        } finally {
            LOGGER.info("[ACTION] Test teardown started");
            if (browserManager != null) {
                browserManager.close();
            }
            LOGGER.info("[ACTION] Test teardown completed");
        }
    }

    private void createDirectory(String directory) {
        try {
            Files.createDirectories(Paths.get(directory));
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to create directory: " + directory, exception);
        }
    }
}
