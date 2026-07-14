package pages.component;

import com.microsoft.playwright.Page;
import core.elements.Link;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FooterComponent {

    private static final Logger LOGGER = LoggerFactory.getLogger(FooterComponent.class);

    private static final String XPATH_FOOTER_LINK_LICENSING =
            "//footer//a[@href='/en/licensing']";
    private static final String XPATH_FOOTER_LINK_PRIVACY_POLICY =
            "//footer//a[@href='/en/privacy-policy']";

    private final Link linkLicensing;
    private final Link linkPrivacyPolicy;

    public FooterComponent(Page page) {
        this.linkLicensing = new Link(page.locator(XPATH_FOOTER_LINK_LICENSING), "link_Footer_Licensing");
        this.linkPrivacyPolicy = new Link(page.locator(XPATH_FOOTER_LINK_PRIVACY_POLICY), "link_Footer_PrivacyPolicy");
    }

    public void verifyFooterLinksDisplayed() {
        LOGGER.info("[ACTION] Verify footer links displayed");
        linkLicensing.scrollIntoView();
        linkLicensing.shouldBeVisible();
        linkPrivacyPolicy.scrollIntoView();
        linkPrivacyPolicy.shouldBeVisible();
        LOGGER.info("[ACTION] Verify footer links displayed completed");
    }

    public void clickLicensing() {
        LOGGER.info("[ACTION] Click Footer Licensing link");
        linkLicensing.scrollIntoView();
        linkLicensing.openHrefInNewTab();
        LOGGER.info("[ACTION] Click Footer Licensing link completed");
    }

    public void clickPrivacyPolicy() {
        LOGGER.info("[ACTION] Click Footer Privacy Policy link");
        linkPrivacyPolicy.scrollIntoView();
        linkPrivacyPolicy.openHrefInNewTab();
        LOGGER.info("[ACTION] Click Footer Privacy Policy link completed");
    }
}
