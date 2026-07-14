package handlers.oauth;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import core.constants.TimeoutConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class GitHubOAuthHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(GitHubOAuthHandler.class);

    private static final String GITHUB_LOGIN_URL_PATTERN = "**/github.com/login**";
    private static final String CSS_GITHUB_INPUT_EMAIL = "#login_field";
    private static final String CSS_GITHUB_INPUT_PASSWORD = "#password";
    private static final String CSS_GITHUB_BUTTON_SIGN_IN = "input[type='submit'][name='commit']";

    private GitHubOAuthHandler() {
    }

    public static void signIn(Page appPage, Runnable clickGitHubButton, String email, String password) {
        LOGGER.info("[ACTION] Sign in with GitHub OAuth email: {}", email);
        Page gitHubPopup = appPage.waitForPopup(clickGitHubButton);

        try {
            gitHubPopup.waitForLoadState(LoadState.DOMCONTENTLOADED);
            gitHubPopup.waitForURL(GITHUB_LOGIN_URL_PATTERN);
            fillCredentials(gitHubPopup, email, password);
            clickSignIn(gitHubPopup);
            waitForGitHubOAuthCompleted(appPage, gitHubPopup);
            LOGGER.info("[ACTION] Sign in with GitHub OAuth completed");
        } finally {
            closePopupIfStillOpen(gitHubPopup);
        }
    }

    private static void fillCredentials(Page gitHubPopup, String email, String password) {
        LOGGER.info("[ACTION] Fill GitHub OAuth credentials");
        Locator emailInput = gitHubPopup.locator(CSS_GITHUB_INPUT_EMAIL);
        Locator passwordInput = gitHubPopup.locator(CSS_GITHUB_INPUT_PASSWORD);

        emailInput.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(TimeoutConstants.LONG_TIMEOUT));
        passwordInput.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(TimeoutConstants.LONG_TIMEOUT));

        emailInput.fill(email);
        passwordInput.fill(password);
        LOGGER.info("[ACTION] Fill GitHub OAuth credentials completed");
    }

    private static void clickSignIn(Page gitHubPopup) {
        LOGGER.info("[ACTION] Click GitHub OAuth Sign in button");
        gitHubPopup.locator(CSS_GITHUB_BUTTON_SIGN_IN).click();
        LOGGER.info("[ACTION] Click GitHub OAuth Sign in button completed");
    }

    private static void waitForGitHubOAuthCompleted(Page appPage, Page gitHubPopup) {
        LOGGER.info("[ACTION] Wait GitHub OAuth popup completed");
        try {
            gitHubPopup.waitForURL(
                    url -> !url.contains("github.com"),
                    new Page.WaitForURLOptions().setTimeout(TimeoutConstants.LONG_TIMEOUT)
            );
        } catch (PlaywrightException exception) {
            if (!gitHubPopup.isClosed()) {
                throw exception;
            }
        }
        appPage.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Wait GitHub OAuth popup completed");
    }

    private static void closePopupIfStillOpen(Page gitHubPopup) {
        if (gitHubPopup != null && !gitHubPopup.isClosed()) {
            LOGGER.info("[ACTION] Close GitHub OAuth popup");
            gitHubPopup.close();
            LOGGER.info("[ACTION] Close GitHub OAuth popup completed");
        }
    }
}
