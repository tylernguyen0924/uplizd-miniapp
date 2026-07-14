package pages.component;

import com.microsoft.playwright.Page;
import core.elements.Link;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;

public class FooterComponent extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(FooterComponent.class);

    private static final String XPATH_FOOTER_LINK_LICENSING = "//footer//a[@href='licensing.html']";
    private static final String XPATH_FOOTER_LINK_PRIVACY_POLICY = "//footer//a[@href='privacy-policy.html']";

    private final Link linkLicensing;
    private final Link linkPrivacyPolicy;

    public FooterComponent(Page page) {
        super(page);
        this.linkLicensing = linkByXpath(XPATH_FOOTER_LINK_LICENSING, "lnk_Footer_Licensing");
        this.linkPrivacyPolicy = linkByXpath(XPATH_FOOTER_LINK_PRIVACY_POLICY, "lnk_Footer_Privacy_Policy");
    }

    public void verifyFooterLinksDisplayed() {
        LOGGER.info("[ACTION] Verify footer links displayed");
        verifyElementDisplayed(linkLicensing);
        verifyElementDisplayed(linkPrivacyPolicy);
        LOGGER.info("[ACTION] Verify footer links displayed completed");
    }

    public void clickLicensing() {
        LOGGER.info("[ACTION] Open Licensing footer href in new tab");
        linkLicensing.scrollIntoView();
        linkLicensing.openHrefInNewTab();
        LOGGER.info("[ACTION] Open Licensing footer href in new tab completed");
    }

    public void clickPrivacyPolicy() {
        LOGGER.info("[ACTION] Open Privacy Policy footer href in new tab");
        linkPrivacyPolicy.scrollIntoView();
        linkPrivacyPolicy.openHrefInNewTab();
        LOGGER.info("[ACTION] Open Privacy Policy footer href in new tab completed");
    }

    private Link linkByXpath(String xpath, String elementName) {
        return new Link(page.locator("xpath=" + xpath).first(), elementName);
    }
}
