package handlers.popup;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import core.constants.TimeoutConstants;
import core.elements.Button;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CookieConsentHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(CookieConsentHandler.class);

    private static final String CSS_COOKIE_ACCEPT_ALL_BUTTON = "button[data-slot='button']";
    private static final String XPATH_COOKIE_ACCEPT_ALL_BUTTON = "//button[contains(normalize-space(),'Accept All')]";

    private final Page page;
    private final Button buttonCookieAcceptAll;

    public CookieConsentHandler(Page page) {
        this.page = page;
        this.buttonCookieAcceptAll = new Button(
                page.locator(CSS_COOKIE_ACCEPT_ALL_BUTTON).filter(new Locator.FilterOptions().setHasText("Accept All")),
                "btn_Cookie_AcceptAll"
        );
    }

    public boolean acceptAll() {
        try {
            LOGGER.info("[ACTION] Check cookie consent banner");
            buttonCookieAcceptAll.shouldBeVisible(TimeoutConstants.SHORT_TIMEOUT);
            buttonCookieAcceptAll.clickButton();
            LOGGER.info("[ACTION] Cookie consent accepted");
            return true;
        } catch (PlaywrightException exception) {
            LOGGER.info("[ACTION] Cookie consent banner not displayed, skip accept all");
            return false;
        }
    }

    public boolean acceptAllByXpathFallback() {
        try {
            LOGGER.info("[ACTION] Check cookie consent banner by XPath fallback");
            Button buttonCookieAcceptAllFallback = new Button(
                    page.locator(XPATH_COOKIE_ACCEPT_ALL_BUTTON),
                    "btn_Cookie_AcceptAll_Fallback"
            );
            buttonCookieAcceptAllFallback.shouldBeVisible(TimeoutConstants.SHORT_TIMEOUT);
            buttonCookieAcceptAllFallback.clickButton();
            LOGGER.info("[ACTION] Cookie consent accepted by XPath fallback");
            return true;
        } catch (PlaywrightException exception) {
            LOGGER.info("[ACTION] Cookie consent XPath fallback not displayed, skip accept all");
            return false;
        }
    }

    public static void acceptAll(Page page) {
        if ("about:blank".equals(page.url())) {
            LOGGER.info("[ACTION] Page has not navigated yet, skip cookie consent check");
            return;
        }

        CookieConsentHandler handler = new CookieConsentHandler(page);
        boolean accepted = handler.acceptAll();
        if (!accepted) {
            handler.acceptAllByXpathFallback();
        }
    }
}
