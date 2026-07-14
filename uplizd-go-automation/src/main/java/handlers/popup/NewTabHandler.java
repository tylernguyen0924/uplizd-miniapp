package handlers.popup;

import com.microsoft.playwright.Page;
import core.constants.TimeoutConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.util.function.Consumer;

public final class NewTabHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(NewTabHandler.class);

    private NewTabHandler() {
    }

    public static Page openAndVerifyUrl(Page page, Runnable clickAction, String expectedUrlContains) {
        LOGGER.info("[ACTION] Wait for new tab and execute click action");
        Page newTab = page.waitForPopup(clickAction);
        LOGGER.info("[ACTION] New tab opened");
        newTab.waitForLoadState();

        String newTabUrl = newTab.url();
        LOGGER.info("[ACTION] Verify new tab URL contains: {} with actual URL: {}", expectedUrlContains, newTabUrl);
        Assert.assertTrue(
                newTabUrl.contains(expectedUrlContains),
                "New tab URL should contain: " + expectedUrlContains + ". Actual URL: " + newTabUrl
        );
        LOGGER.info("[ACTION] New tab URL verification completed");
        return newTab;
    }

    public static void openVerifyAndClose(Page page, Runnable clickAction, String expectedUrlContains) {
        Page newTab = openAndVerifyUrl(page, clickAction, expectedUrlContains);
        closeTab(newTab);
    }

    public static void openVerifyAndClose(Page page, Runnable clickAction, String expectedUrlContains, Consumer<Page> tabVerification) {
        Page newTab = openAndVerifyUrl(page, clickAction, expectedUrlContains);
        try {
            LOGGER.info("[ACTION] Execute custom verification on new tab");
            tabVerification.accept(newTab);
            LOGGER.info("[ACTION] Custom verification on new tab completed");
        } finally {
            closeTab(newTab);
        }
    }

    public static void closeTab(Page tabPage) {
        if (tabPage == null || tabPage.isClosed()) {
            LOGGER.info("[ACTION] New tab already closed, skip close tab");
            return;
        }

        tabPage.setDefaultTimeout(TimeoutConstants.SHORT_TIMEOUT);
        LOGGER.info("[ACTION] Close new tab with URL: {}", tabPage.url());
        tabPage.close();
        LOGGER.info("[ACTION] Close new tab completed");
    }
}
