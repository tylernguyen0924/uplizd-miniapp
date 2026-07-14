package handlers.popup;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import core.config.EnvironmentConfig;
import core.constants.TimeoutConstants;
import core.constants.UrlConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public final class NewTabVerificationHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(NewTabVerificationHandler.class);

    private static final String XPATH_LICENSING_H1 =
            "//h1[contains(normalize-space(),'Uplizd Platform Licensing')]";
    private static final String XPATH_LICENSING_SUBTITLE =
            "//p[contains(normalize-space(),'Proprietary Software Licensing Agreement')]";
    private static final String XPATH_PRIVACY_POLICY_H1 =
            "//h1[contains(normalize-space(),'Privacy Policy')]";
    private static final String XPATH_PRIVACY_POLICY_SUBTITLE =
            "//p[contains(normalize-space(),'Our privacy policy and how we use your data')]";

    private NewTabVerificationHandler() {
    }

    public static void verifyDiscordInviteTab(Page discordTab) {
        String discordUrl = discordTab.url();
        LOGGER.info("[ACTION] Verify Discord invite tab URL: {}", discordUrl);
        Assert.assertTrue(
                discordUrl.contains(UrlConstants.DISCORD_INVITE_PATH),
                "Discord URL should contain " + UrlConstants.DISCORD_INVITE_PATH + ". Actual URL: " + discordUrl);

        boolean inviteInvalidDisplayed = discordTab.locator("text=Invite Invalid").isVisible();
        if (inviteInvalidDisplayed) {
            LOGGER.error("[ACTION] Discord invite page shows Invite Invalid");
        }
        LOGGER.info("[ACTION] Verify Discord invite tab completed");
    }

    public static void verifyUplizdSolutionsTab(Page solutionsTab) {
        String actualUrl = normalizeUrl(solutionsTab.url());
        String expectedUrl = normalizeUrl(EnvironmentConfig.getUplizdSolutionsUrl());
        LOGGER.info("[ACTION] Verify Uplizd solutions tab URL. Expected: {}, Actual: {}", expectedUrl, actualUrl);
        Assert.assertEquals(actualUrl, expectedUrl, "Uplizd solutions URL should match");
        LOGGER.info("[ACTION] Verify Uplizd solutions tab completed");
    }

    public static void verifyLicensingTab(Page licensingTab) {
        prepareTabForContentVerification(licensingTab);
        String actualUrl = licensingTab.url();
        String expectedUrl = EnvironmentConfig.getApplicationUrl(UrlConstants.EN_LICENSING_PAGE_PATH);
        LOGGER.info("[ACTION] Verify Licensing tab URL. Expected: {}, Actual: {}",
                expectedUrl, actualUrl);
        Assert.assertTrue(
                actualUrl.contains(expectedUrl),
                "Licensing URL should contain " + expectedUrl + ". Actual URL: " + actualUrl);

        LOGGER.info("[ACTION] Verify Licensing tab content");
        waitForContentElement(licensingTab, XPATH_LICENSING_H1, "Licensing page heading");
        waitForContentElement(licensingTab, XPATH_LICENSING_SUBTITLE, "Licensing page subtitle");
        LOGGER.info("[ACTION] Verify Licensing tab completed");
    }

    public static void verifyPrivacyPolicyTab(Page privacyPolicyTab) {
        prepareTabForContentVerification(privacyPolicyTab);
        String actualUrl = privacyPolicyTab.url();
        String expectedUrl = EnvironmentConfig.getApplicationUrl(UrlConstants.EN_PRIVACY_POLICY_PAGE_PATH);
        LOGGER.info("[ACTION] Verify Privacy Policy tab URL. Expected: {}, Actual: {}",
                expectedUrl, actualUrl);
        Assert.assertTrue(
                actualUrl.contains(expectedUrl),
                "Privacy Policy URL should contain " + expectedUrl + ". Actual URL: " + actualUrl);

        LOGGER.info("[ACTION] Verify Privacy Policy tab content");
        waitForContentElement(privacyPolicyTab, XPATH_PRIVACY_POLICY_H1, "Privacy Policy page heading");
        waitForContentElement(privacyPolicyTab, XPATH_PRIVACY_POLICY_SUBTITLE, "Privacy Policy page subtitle");
        LOGGER.info("[ACTION] Verify Privacy Policy tab completed");
    }

    private static void prepareTabForContentVerification(Page tab) {
        tab.waitForLoadState(LoadState.DOMCONTENTLOADED);
        CookieConsentHandler.acceptAll(tab);
    }

    private static void waitForContentElement(Page tab, String xpath, String elementDescription) {
        Locator locator = tab.locator(xpath);
        LOGGER.info("[ACTION] Wait for {} to be visible", elementDescription);
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(TimeoutConstants.DEFAULT_TIMEOUT));
        Assert.assertTrue(locator.isVisible(), elementDescription + " should be visible");
    }

    private static String normalizeUrl(String url) {
        if (url == null || url.isBlank()) {
            return url;
        }
        return url.endsWith("/") ? url : url + "/";
    }
}
