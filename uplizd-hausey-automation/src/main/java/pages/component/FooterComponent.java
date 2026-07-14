package pages.component;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import core.config.EnvironmentConfig;
import core.constants.UrlConstants;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.Link;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FooterComponent {

    private static final Logger LOGGER = LoggerFactory.getLogger(FooterComponent.class);

    // ==========================================
    // 1. LOGO & BRANDING
    // ==========================================
    private static final String XPATH_FOOTER_LOGO =
            "//footer//a[contains(.,'hausey')]";

    // ==========================================
    // 2. PRODUCT LINKS
    // ==========================================
    private static final String XPATH_FOOTER_PRODUCT_INTERIOR_DESIGN =
            "//footer//a[@href='/ai-interior-design']";
    private static final String XPATH_FOOTER_PRODUCT_VIRTUAL_STAGING =
            "//footer//a[@href='/virtual-staging']";
    private static final String XPATH_FOOTER_PRODUCT_EXTERIOR_DESIGN =
            "//footer//a[@href='/ai-exterior-design']";
    private static final String XPATH_FOOTER_PRODUCT_GALLERY =
            "//footer//a[@href='/gallery']";
    private static final String XPATH_FOOTER_PRODUCT_STYLES =
            "//footer//a[@href='/styles']";
    private static final String XPATH_FOOTER_PRODUCT_PRICING =
            "//footer//a[@href='/pricing']";
    private static final String XPATH_FOOTER_PRODUCT_FOR_REALTORS =
            "//footer//a[@href='/for-realtors']";

    // ==========================================
    // 3. COMPANY LINKS
    // ==========================================
    private static final String XPATH_FOOTER_COMPANY_BLOG =
            "//footer//a[@href='/blog']";
    private static final String XPATH_FOOTER_COMPARE_ROOMGPT =
            "//footer//a[contains(@href, 'roomgpt-vs-hausey')]";
    private static final String XPATH_FOOTER_COMPARE_DECOR8 =
            "//footer//a[contains(@href, 'decor8-vs-hausey')]";
    private static final String XPATH_FOOTER_CONTACT_EMAIL =
            "//footer//a[@href='mailto:hello@hausey.ai']";
    private static final String XPATH_FOOTER_ENTERPRISE_EMAIL =
            "//footer//a[@href='mailto:sales@hausey.ai']";

    // ==========================================
    // 4. ACTION BUTTON (GET STARTED)
    // ==========================================
    private static final String XPATH_FOOTER_TRY_FREE_BTN =
            "//footer//a[@href='/auth/signup']//button[contains(.,'Try free')]";

    // ==========================================
    // 5. LEGAL & COPYRIGHT
    // ==========================================
    private static final String XPATH_FOOTER_PRIVACY_LINK =
            "//footer//a[@href='/privacy']";
    private static final String XPATH_FOOTER_TERMS_LINK =
            "//footer//a[@href='/terms']";
    private static final String XPATH_FOOTER_COPYRIGHT_TEXT =
            "//footer//p[contains(text(),'© 2026 Hausey')]";

    private final Link linkLogo;
    private final Link linkProductInteriorDesign;
    private final Link linkProductVirtualStaging;
    private final Link linkProductExteriorDesign;
    private final Link linkProductGallery;
    private final Link linkProductStyles;
    private final Link linkProductPricing;
    private final Link linkProductForRealtors;
    private final Link linkCompanyBlog;
    private final Link linkCompareRoomgpt;
    private final Link linkCompareDecor8;
    private final Link linkContactEmail;
    private final Link linkEnterpriseEmail;
    private final Button buttonTryFree;
    private final Link linkPrivacy;
    private final Link linkTerms;
    private final BaseElement labelCopyright;
    private final Page page;

    public FooterComponent(Page page) {
        this.page = page;
        this.linkLogo = footerLink(page, XPATH_FOOTER_LOGO, "lnk_Footer_Logo");
        this.linkProductInteriorDesign = footerLink(page, XPATH_FOOTER_PRODUCT_INTERIOR_DESIGN, "lnk_Footer_ProductInteriorDesign");
        this.linkProductVirtualStaging = footerLink(page, XPATH_FOOTER_PRODUCT_VIRTUAL_STAGING, "lnk_Footer_ProductVirtualStaging");
        this.linkProductExteriorDesign = footerLink(page, XPATH_FOOTER_PRODUCT_EXTERIOR_DESIGN, "lnk_Footer_ProductExteriorDesign");
        this.linkProductGallery = footerLink(page, XPATH_FOOTER_PRODUCT_GALLERY, "lnk_Footer_ProductGallery");
        this.linkProductStyles = footerLink(page, XPATH_FOOTER_PRODUCT_STYLES, "lnk_Footer_ProductStyles");
        this.linkProductPricing = footerLink(page, XPATH_FOOTER_PRODUCT_PRICING, "lnk_Footer_ProductPricing");
        this.linkProductForRealtors = footerLink(page, XPATH_FOOTER_PRODUCT_FOR_REALTORS, "lnk_Footer_ProductForRealtors");
        this.linkCompanyBlog = footerLink(page, XPATH_FOOTER_COMPANY_BLOG, "lnk_Footer_CompanyBlog");
        this.linkCompareRoomgpt = footerLink(page, XPATH_FOOTER_COMPARE_ROOMGPT, "lnk_Footer_CompareRoomgpt");
        this.linkCompareDecor8 = footerLink(page, XPATH_FOOTER_COMPARE_DECOR8, "lnk_Footer_CompareDecor8");
        this.linkContactEmail = footerLink(page, XPATH_FOOTER_CONTACT_EMAIL, "lnk_Footer_ContactEmail");
        this.linkEnterpriseEmail = footerLink(page, XPATH_FOOTER_ENTERPRISE_EMAIL, "lnk_Footer_EnterpriseEmail");
        this.buttonTryFree = footerButton(page, XPATH_FOOTER_TRY_FREE_BTN, "btn_Footer_TryFree");
        this.linkPrivacy = footerLink(page, XPATH_FOOTER_PRIVACY_LINK, "lnk_Footer_Privacy");
        this.linkTerms = footerLink(page, XPATH_FOOTER_TERMS_LINK, "lnk_Footer_Terms");
        this.labelCopyright = footerLabel(page, XPATH_FOOTER_COPYRIGHT_TEXT, "lbl_Footer_Copyright");
    }

    public void verifyFooterLinksDisplayed() {
        LOGGER.info("[ACTION] Verify footer links displayed");
        verifyElementsVisible(
                linkLogo,
                linkProductInteriorDesign,
                linkProductVirtualStaging,
                linkProductExteriorDesign,
                linkProductGallery,
                linkProductStyles,
                linkProductPricing,
                linkProductForRealtors,
                linkCompanyBlog,
                linkCompareRoomgpt,
                linkCompareDecor8,
                linkContactEmail,
                linkEnterpriseEmail,
                buttonTryFree,
                linkPrivacy,
                linkTerms,
                labelCopyright
        );
        LOGGER.info("[ACTION] Verify footer links displayed completed");
    }

    public void clickLogo() {
        clickFooterLink(linkLogo, UrlConstants.HOME_PAGE_PATH, "Logo");
    }

    public void clickProductInteriorDesign() {
        clickFooterLink(linkProductInteriorDesign, UrlConstants.AI_INTERIOR_DESIGN_PAGE_PATH, "AI interior design");
    }

    public void clickProductVirtualStaging() {
        clickFooterLink(linkProductVirtualStaging, UrlConstants.VIRTUAL_STAGING_FOOTER_PAGE_PATH, "Virtual staging");
    }

    public void clickProductExteriorDesign() {
        clickFooterLink(linkProductExteriorDesign, UrlConstants.AI_EXTERIOR_DESIGN_PAGE_PATH, "AI exterior design");
    }

    public void clickProductGallery() {
        clickFooterLink(linkProductGallery, UrlConstants.GALLERY_PAGE_PATH, "Gallery");
    }

    public void clickProductStyles() {
        clickFooterLink(linkProductStyles, UrlConstants.STYLES_PAGE_PATH, "Styles");
    }

    public void clickProductPricing() {
        clickFooterLink(linkProductPricing, UrlConstants.PRICING_PAGE_PATH, "Pricing");
    }

    public void clickProductForRealtors() {
        clickFooterLink(linkProductForRealtors, UrlConstants.FOR_REALTORS_PAGE_PATH, "For agents");
    }

    public void clickCompanyBlog() {
        clickFooterLink(linkCompanyBlog, UrlConstants.BLOG_PAGE_PATH, "Blog");
    }

    public void clickCompareRoomgpt() {
        clickFooterLinkContaining(linkCompareRoomgpt, UrlConstants.ROOMGPT_VS_HAUSEY_PATH, "RoomGPT vs Hausey");
    }

    public void clickCompareDecor8() {
        clickFooterLinkContaining(linkCompareDecor8, UrlConstants.DECOR8_VS_HAUSEY_PATH, "Decor8 vs Hausey");
    }

    public void clickContactEmail() {
        clickEmailLink(linkContactEmail, "contact email");
    }

    public void clickEnterpriseEmail() {
        clickEmailLink(linkEnterpriseEmail, "enterprise email");
    }

    public void clickTryFree() {
        clickFooterButton(buttonTryFree, UrlConstants.SIGN_UP_PAGE_PATH, "Try free");
    }

    public void clickPrivacy() {
        clickFooterLink(linkPrivacy, UrlConstants.PRIVACY_PAGE_PATH, "Privacy");
    }

    public void clickTerms() {
        clickFooterLink(linkTerms, UrlConstants.TERMS_PAGE_PATH, "Terms");
    }

    private static Link footerLink(Page page, String xpath, String elementName) {
        return new Link(page.locator(xpath), elementName);
    }

    private static Button footerButton(Page page, String xpath, String elementName) {
        return new Button(page.locator(xpath), elementName);
    }

    private static BaseElement footerLabel(Page page, String xpath, String elementName) {
        return new BaseElement(page.locator(xpath), elementName);
    }

    private void verifyElementsVisible(BaseElement firstElement, BaseElement... elements) {
        firstElement.scrollIntoView();
        firstElement.shouldBeVisible();
        for (BaseElement element : elements) {
            element.shouldBeVisible();
        }
    }

    private void clickFooterLink(Link link, String path, String linkName) {
        LOGGER.info("[ACTION] Click Footer link - {}", linkName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(path);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Footer link - {} completed - navigated to {}", linkName, targetUrl);
    }

    private void clickFooterLinkContaining(Link link, String urlPart, String linkName) {
        LOGGER.info("[ACTION] Click Footer link - {}", linkName);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> url.contains(urlPart));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Footer link - {} completed", linkName);
    }

    private void clickEmailLink(Link link, String linkName) {
        LOGGER.info("[ACTION] Click Footer {} link", linkName);
        link.scrollIntoView();
        link.clickLink();
        LOGGER.info("[ACTION] Click Footer {} link completed", linkName);
    }

    private void clickFooterButton(Button button, String path, String buttonName) {
        LOGGER.info("[ACTION] Click Footer button - {}", buttonName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(path);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        button.scrollIntoView();
        button.clickButton();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Footer button - {} completed - navigated to {}", buttonName, targetUrl);
    }

    private String normalizeUrl(String url) {
        return url.endsWith("/") ? url : url + "/";
    }
}
