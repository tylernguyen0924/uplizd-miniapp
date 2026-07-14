package core.browser;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.options.ViewportSize;
import core.config.EnvironmentConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class BrowserManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(BrowserManager.class);

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private boolean tracingStarted;

    public Page newPage() {
        playwright = BrowserFactory.createPlaywright();
        browser = BrowserFactory.createBrowser(playwright);
        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions();
        if (EnvironmentConfig.isFullscreenViewport()) {
            if (EnvironmentConfig.isHeadless()) {
                // In headless mode, --start-maximized has no effect, so set an explicit desktop viewport
                contextOptions.setViewportSize(EnvironmentConfig.getViewportWidth(), EnvironmentConfig.getViewportHeight());
            } else {
                contextOptions.setViewportSize((ViewportSize) null);
            }
        } else {
            int viewportWidth = EnvironmentConfig.getViewportWidth();
            int viewportHeight = EnvironmentConfig.getViewportHeight();
            contextOptions
                    .setViewportSize(viewportWidth, viewportHeight)
                    .setScreenSize(viewportWidth, viewportHeight);
        }

        context = browser.newContext(contextOptions);
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
        tracingStarted = true;
        page = context.newPage();

        LOGGER.info("[ACTION] New browser page created with viewport mode: {}", EnvironmentConfig.getViewportMode());
        return page;
    }

    public void saveTrace(String testName) {
        if (context == null) {
            return;
        }

        String tracePath = "playwright-traces/" + testName + ".zip";
        LOGGER.info("[ACTION] Save trace: {}", tracePath);
        createDirectory("playwright-traces");
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get(tracePath)));
        tracingStarted = false;
    }

    private void createDirectory(String directory) {
        try {
            Files.createDirectories(Paths.get(directory));
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to create directory: " + directory, exception);
        }
    }

    public void close() {
        stopTraceWithoutSaving();
        closePages();
        closeContext();
        closeBrowser();
        closePlaywright();
    }

    private void stopTraceWithoutSaving() {
        if (context == null || !tracingStarted) {
            return;
        }

        LOGGER.info("[ACTION] Stop trace without saving");
        context.tracing().stop();
        tracingStarted = false;
        LOGGER.info("[ACTION] Stop trace without saving completed");
    }

    private void closePages() {
        if (context == null) {
            return;
        }

        for (Page openedPage : context.pages()) {
            if (!openedPage.isClosed()) {
                LOGGER.info("[ACTION] Close page");
                openedPage.close(new Page.CloseOptions()
                        .setRunBeforeUnload(false)
                        .setReason("test teardown"));
                LOGGER.info("[ACTION] Close page completed");
            }
        }
    }

    private void closeContext() {
        if (context == null || context.isClosed()) {
            return;
        }

        LOGGER.info("[ACTION] Close browser context");
        context.close(new BrowserContext.CloseOptions()
                .setReason("test teardown"));
        LOGGER.info("[ACTION] Close browser context completed");
    }

    private void closeBrowser() {
        if (browser == null || !browser.isConnected()) {
            return;
        }

        LOGGER.info("[ACTION] Close browser");
        browser.close(new Browser.CloseOptions()
                .setReason("test teardown"));
        LOGGER.info("[ACTION] Close browser completed");
    }

    private void closePlaywright() {
        if (playwright == null) {
            return;
        }

        LOGGER.info("[ACTION] Close Playwright instance");
        playwright.close();
        LOGGER.info("[ACTION] Close Playwright instance completed");
    }
}
