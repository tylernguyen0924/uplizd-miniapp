package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import core.elements.BaseElement;
import core.elements.Button;
import handlers.popup.CookieConsentHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(BasePage.class);

    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    protected void navigateTo(String url) {
        LOGGER.info("[ACTION] Navigate to URL: {}", url);
        page.navigate(url);
        waitForPageLoaded();
        CookieConsentHandler.acceptAll(page);
        LOGGER.info("[ACTION] Navigate completed: {}", url);
    }

    protected void waitForPageLoaded() {
        LOGGER.info("[ACTION] Wait page loaded with state: DOMCONTENTLOADED");
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Page loaded with state: DOMCONTENTLOADED");
    }

    protected void waitForNetworkIdle() {
        LOGGER.info("[ACTION] Wait page loaded with state: NETWORKIDLE");
        page.waitForLoadState(LoadState.NETWORKIDLE);
        LOGGER.info("[ACTION] Page loaded with state: NETWORKIDLE");
    }

    protected String getCurrentUrl() {
        String currentUrl = page.url();
        LOGGER.info("[ACTION] Get current URL: {}", currentUrl);
        return currentUrl;
    }

    protected void reloadPage() {
        LOGGER.info("[ACTION] Reload page");
        page.reload();
        waitForPageLoaded();
        CookieConsentHandler.acceptAll(page);
        LOGGER.info("[ACTION] Reload page completed");
    }

    protected void waitUntilVisible(Locator locator) {
        LOGGER.info("[ACTION] Wait locator visible");
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        LOGGER.info("[ACTION] Locator visible");
    }

    protected boolean isElementVisible(Locator locator) {
        boolean visible = locator.isVisible();
        LOGGER.info("[ACTION] Check locator visible with result: {}", visible);
        return visible;
    }

    protected void scrollToElement(Locator locator) {
        LOGGER.info("[ACTION] Scroll to locator");
        locator.scrollIntoViewIfNeeded();
        LOGGER.info("[ACTION] Scroll to locator completed");
    }

    protected void verifyElementDisplayed(BaseElement element) {
        LOGGER.info("[ACTION] Verify element displayed");
        element.scrollIntoView();
        element.shouldBeVisible();
        LOGGER.info("[ACTION] Verify element displayed completed");
    }

    protected void clickButton(Button button) {
        LOGGER.info("[ACTION] Click button");
        button.clickButton();
        waitForPageLoaded();
        LOGGER.info("[ACTION] Click button completed");
    }

    protected void clickElement(BaseElement element) {
        LOGGER.info("[ACTION] Click element");
        element.click();
        LOGGER.info("[ACTION] Click element completed");
    }
}
