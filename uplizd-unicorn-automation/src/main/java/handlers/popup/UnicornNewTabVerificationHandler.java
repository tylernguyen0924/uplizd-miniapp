package handlers.popup;

import com.microsoft.playwright.Page;
import core.config.EnvironmentConfig;
import core.constants.UnicornUrlConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class UnicornNewTabVerificationHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(UnicornNewTabVerificationHandler.class);

    private static final String XPATH_LICENSING_H1 =
            "//h1[contains(normalize-space(),'Uplizd Platform License')]";
    private static final String XPATH_LICENSING_SUBTITLE =
            "//p[contains(normalize-space(),'Proprietary Software License Agreement')]";
    private static final String XPATH_PRIVACY_POLICY_H1 =
            "//h1[contains(normalize-space(),'Privacy Policy')]";
    private static final String XPATH_PRIVACY_POLICY_SUBTITLE =
            "//p[contains(normalize-space(),'Our privacy policy and how we use your data')]";

    private UnicornNewTabVerificationHandler() {
    }

    public static void verifyLicensingTab(Page licensingTab) {
        licensingTab.waitForLoadState();
        String actualUrl = licensingTab.url();
        LOGGER.info("[ACTION] Verify Licensing tab URL: {}", actualUrl);
        if (!actualUrl.contains(UnicornUrlConstants.LICENSING_PAGE)) {
            throw new AssertionError("Licensing URL should contain " + UnicornUrlConstants.LICENSING_PAGE + ". Actual URL: " + actualUrl);
        }

        LOGGER.info("[ACTION] Verify Licensing tab content");
        verifyVisible(licensingTab, XPATH_LICENSING_H1, "Licensing page heading should be visible");
        verifyVisible(licensingTab, XPATH_LICENSING_SUBTITLE, "Licensing page subtitle should be visible");
        LOGGER.info("[ACTION] Verify Licensing tab completed");
    }

    public static void verifyPrivacyPolicyTab(Page privacyPolicyTab) {
        privacyPolicyTab.waitForLoadState();
        String actualUrl = privacyPolicyTab.url();
        LOGGER.info("[ACTION] Verify Privacy Policy tab URL: {}", actualUrl);
        if (!actualUrl.contains(UnicornUrlConstants.PRIVACY_POLICY_PAGE)) {
            throw new AssertionError("Privacy Policy URL should contain " + UnicornUrlConstants.PRIVACY_POLICY_PAGE + ". Actual URL: " + actualUrl);
        }

        LOGGER.info("[ACTION] Verify Privacy Policy tab content");
        verifyVisible(privacyPolicyTab, XPATH_PRIVACY_POLICY_H1, "Privacy Policy page heading should be visible");
        verifyVisible(privacyPolicyTab, XPATH_PRIVACY_POLICY_SUBTITLE, "Privacy Policy page subtitle should be visible");
        LOGGER.info("[ACTION] Verify Privacy Policy tab completed");
    }

    public static void verifyUplizdMainTab(Page uplizdMainTab) {
        uplizdMainTab.waitForLoadState();
        String actualUrl = uplizdMainTab.url();
        String expectedUrl = EnvironmentConfig.getUplizdMainUrl();
        LOGGER.info("[ACTION] Verify Uplizd main tab URL: {}", actualUrl);
        if (!actualUrl.contains(expectedUrl)) {
            throw new AssertionError("Uplizd main tab URL should contain "
                    + expectedUrl + ". Actual URL: " + actualUrl);
        }
        LOGGER.info("[ACTION] Verify Uplizd main tab completed");
    }

    public static void verifyPortalSignUpTab(Page portalSignUpTab) {
        portalSignUpTab.waitForLoadState();
        String actualUrl = portalSignUpTab.url();
        String expectedUrl = EnvironmentConfig.getPortalSignUpUrl();
        LOGGER.info("[ACTION] Verify Portal sign-up tab URL: {}", actualUrl);
        if (!actualUrl.contains(expectedUrl)) {
            throw new AssertionError("Portal sign-up URL should contain "
                    + expectedUrl + ". Actual URL: " + actualUrl);
        }
        LOGGER.info("[ACTION] Verify Portal sign-up tab completed");
    }

    public static void verifyUplizdSolutionsTab(Page uplizdSolutionsTab) {
        uplizdSolutionsTab.waitForLoadState();
        String actualUrl = uplizdSolutionsTab.url();
        String expectedUrl = EnvironmentConfig.getUplizdSolutionsUrl();
        LOGGER.info("[ACTION] Verify Uplizd solutions tab URL: {}", actualUrl);
        if (!actualUrl.contains(expectedUrl)) {
            throw new AssertionError("Uplizd solutions URL should contain "
                    + expectedUrl + ". Actual URL: " + actualUrl);
        }
        LOGGER.info("[ACTION] Verify Uplizd solutions tab completed");
    }

    private static void verifyVisible(Page page, String xpath, String message) {
        if (!page.locator("xpath=" + xpath).first().isVisible()) {
            throw new AssertionError(message);
        }
    }
}
