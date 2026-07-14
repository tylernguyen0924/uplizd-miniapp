package pages.component;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import core.config.EnvironmentConfig;
import core.constants.UrlConstants;
import core.elements.Button;
import core.elements.Link;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.HauseyBlog;
import pages.HauseyPricing;
import pages.HauseySolutions;
import pages.HauseyStyles;

public class HeaderComponent {

    private static final Logger LOGGER = LoggerFactory.getLogger(HeaderComponent.class);

    // ==========================================
    // 1. LOGO & MAIN NAVIGATION LINKS
    // ==========================================
    private static final String XPATH_HEADER_LOGO =
            "//a[@href='/' and contains(.,'hausey')]";
    private static final String XPATH_HEADER_NAV_PRICING =
            "//a[@href='/pricing' and normalize-space()='Pricing']";
    private static final String XPATH_HEADER_NAV_BLOG =
            "//a[@href='/blog' and normalize-space()='Blog']";
    private static final String XPATH_HEADER_NAV_STYLES =
            "//a[@href='/styles' and normalize-space()='Styles']";

    // ==========================================
    // 2. RIGHT SIDE BUTTONS
    // ==========================================
    private static final String XPATH_HEADER_SIGN_IN_LINK =
            "//a[@href='/auth/login' and normalize-space()='Sign in']";
    private static final String XPATH_HEADER_TRY_FOR_FREE_BTN =
            "//nav//a[@href='/auth/signup']/button[contains(normalize-space(),'Try it free')]";
    private static final String XPATH_HEADER_DASHBOARD_LINK =
            "//a[@href='/dashboard' and normalize-space()='Dashboard']";
    private static final String XPATH_HEADER_NEW_DESIGN_BTN =
            "//a[@href='/workspace']//button[contains(normalize-space(),'New design')]";

    private final Link linkLogo;
    private final Link linkNavPricing;
    private final Link linkNavBlog;
    private final Link linkNavStyles;
    private final Link linkSignIn;
    private final Button buttonTryForFree;
    private final Link linkDashboard;
    private final Button buttonNewDesign;
    private final HauseySolutions solutions;
    private final HauseyStyles styles;
    private final HauseyPricing pricing;
    private final HauseyBlog blog;
    private final Page page;

    public HeaderComponent(Page page) {
        this.page = page;
        this.linkLogo = headerLink(page, XPATH_HEADER_LOGO, "lnk_Header_Logo");
        this.linkNavPricing = headerLink(page, XPATH_HEADER_NAV_PRICING, "lnk_Header_NavPricing");
        this.linkNavBlog = headerLink(page, XPATH_HEADER_NAV_BLOG, "lnk_Header_NavBlog");
        this.linkNavStyles = headerLink(page, XPATH_HEADER_NAV_STYLES, "lnk_Header_NavStyles");
        this.linkSignIn = headerLink(page, XPATH_HEADER_SIGN_IN_LINK, "lnk_Header_SignIn");
        this.buttonTryForFree = headerButton(page, XPATH_HEADER_TRY_FOR_FREE_BTN, "btn_Header_TryForFree");
        this.linkDashboard = headerLink(page, XPATH_HEADER_DASHBOARD_LINK, "lnk_Header_Dashboard");
        this.buttonNewDesign = headerButton(page, XPATH_HEADER_NEW_DESIGN_BTN, "btn_Header_NewDesign");
        this.solutions = new HauseySolutions(page);
        this.styles = new HauseyStyles(page);
        this.pricing = new HauseyPricing(page);
        this.blog = new HauseyBlog(page);
    }

    public HauseySolutions solutions() {
        return solutions;
    }

    public HauseyStyles styles() {
        return styles;
    }

    public HauseyPricing pricing() {
        return pricing;
    }

    public HauseyBlog blog() {
        return blog;
    }

    public void clickLogo() {
        clickHeaderLink(linkLogo, UrlConstants.HOME_PAGE_PATH, "logo");
    }

    public void clickNavPricing() {
        clickHeaderLink(linkNavPricing, UrlConstants.PRICING_PAGE_PATH, "Pricing");
    }

    public void clickNavBlog() {
        clickHeaderLink(linkNavBlog, UrlConstants.BLOG_PAGE_PATH, "Blog");
    }

    public void clickNavStyles() {
        clickHeaderLink(linkNavStyles, UrlConstants.STYLES_PAGE_PATH, "Styles");
    }

    public void clickSignIn() {
        clickHeaderLink(linkSignIn, UrlConstants.SIGN_IN_PAGE_PATH, "Sign in");
    }

    public void clickTryForFree() {
        clickHeaderButton(buttonTryForFree, UrlConstants.TRY_FOR_FREE_PAGE_PATH, "Try for free");
    }

    public void clickDashboard() {
        LOGGER.info("[ACTION] Click Header Dashboard link");
        linkDashboard.scrollIntoView();
        linkDashboard.clickLink();
        LOGGER.info("[ACTION] Click Header Dashboard link completed");
    }

    public void clickNewDesign() {
        LOGGER.info("[ACTION] Click Header New design button");
        buttonNewDesign.scrollIntoView();
        buttonNewDesign.clickButton();
        LOGGER.info("[ACTION] Click Header New design button completed");
    }

    private static Link headerLink(Page page, String xpath, String elementName) {
        return new Link(page.locator(xpath), elementName);
    }

    private static Button headerButton(Page page, String xpath, String elementName) {
        return new Button(page.locator(xpath), elementName);
    }

    private void clickHeaderLink(Link link, String path, String linkName) {
        LOGGER.info("[ACTION] Click Header nav - {}", linkName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(path);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Header nav - {} completed - navigated to {}", linkName, targetUrl);
    }

    private void clickHeaderButton(Button button, String path, String buttonName) {
        LOGGER.info("[ACTION] Click Header {} button", buttonName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(path);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        button.scrollIntoView();
        button.clickButton();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Header {} button completed - navigated to {}", buttonName, targetUrl);
    }

    private String normalizeUrl(String url) {
        return url.endsWith("/") ? url : url + "/";
    }
}
