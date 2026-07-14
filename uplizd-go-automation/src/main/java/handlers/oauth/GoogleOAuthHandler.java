package handlers.oauth;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import core.constants.TimeoutConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class GoogleOAuthHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GoogleOAuthHandler.class);

    private static final String GOOGLE_ACCOUNT_URL_PATTERN = "**/accounts.google.com/**";
    private static final String CSS_GOOGLE_INPUT_EMAIL = "#identifierId";
    private static final String CSS_GOOGLE_INPUT_PASSWORD = "input[name='Passwd']";
    private static final String XPATH_GOOGLE_BUTTON_NEXT = "//span[normalize-space()='Next']/ancestor::button[1]";

    private GoogleOAuthHandler() {
    }

    public static void signIn(Page appPage, Runnable clickGoogleButton, String email, String password) {
        LOGGER.info("[ACTION] Sign in with Google OAuth email: {}", email);
        Page googlePopup = appPage.waitForPopup(clickGoogleButton);

        try {
            googlePopup.waitForLoadState(LoadState.DOMCONTENTLOADED);
            googlePopup.waitForURL(GOOGLE_ACCOUNT_URL_PATTERN);
            fillEmailStep(googlePopup, email);
            fillPasswordStep(googlePopup, password);
            waitForGoogleOAuthCompleted(appPage, googlePopup);
            LOGGER.info("[ACTION] Sign in with Google OAuth completed");
        } finally {
            closePopupIfStillOpen(googlePopup);
        }
    }

    private static void fillEmailStep(Page googlePopup, String email) {
        LOGGER.info("[ACTION] Fill Google OAuth email step");
        Locator emailInput = googlePopup.locator(CSS_GOOGLE_INPUT_EMAIL);
        emailInput.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(TimeoutConstants.LONG_TIMEOUT));
        emailInput.fill(email);
        clickNext(googlePopup);
        LOGGER.info("[ACTION] Fill Google OAuth email step completed");
    }

    private static void fillPasswordStep(Page googlePopup, String password) {
        LOGGER.info("[ACTION] Fill Google OAuth password step");
        Locator passwordInput = googlePopup.locator(CSS_GOOGLE_INPUT_PASSWORD);
        passwordInput.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(TimeoutConstants.LONG_TIMEOUT));
        passwordInput.fill(password);
        clickNext(googlePopup);
        LOGGER.info("[ACTION] Fill Google OAuth password step completed");
    }

    private static void clickNext(Page googlePopup) {
        LOGGER.info("[ACTION] Click Google OAuth Next button");
        googlePopup.locator(XPATH_GOOGLE_BUTTON_NEXT).click();
        LOGGER.info("[ACTION] Click Google OAuth Next button completed");
    }

    private static void waitForGoogleOAuthCompleted(Page appPage, Page googlePopup) {
        LOGGER.info("[ACTION] Wait Google OAuth popup completed");
        try {
            googlePopup.waitForURL(
                    url -> !url.contains("accounts.google.com"),
                    new Page.WaitForURLOptions().setTimeout(TimeoutConstants.LONG_TIMEOUT)
            );
        } catch (PlaywrightException exception) {
            if (!googlePopup.isClosed()) {
                throw exception;
            }
        }
        appPage.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Wait Google OAuth popup completed");
    }

    private static void closePopupIfStillOpen(Page googlePopup) {
        if (googlePopup != null && !googlePopup.isClosed()) {
            LOGGER.info("[ACTION] Close Google OAuth popup");
            googlePopup.close();
            LOGGER.info("[ACTION] Close Google OAuth popup completed");
        }
    }
}
