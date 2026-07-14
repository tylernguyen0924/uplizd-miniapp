package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import core.base.BasePage;
import core.config.EnvironmentConfig;
import core.constants.UrlConstants;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.Link;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class HauseyBlog extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HauseyBlog.class);

    private static final String POST_CA_AB_723 = "California AB 723, in plain";
    private static final String POST_STATE_RULES = "Virtual staging rules, state-";
    private static final String POST_STRUCTURAL_DRIFT = "What is 'structural drift' in";

    // =========================================================================
    // 1. BLOG HEADER NAVIGATION
    // =========================================================================
    private static final String XPATH_BLOG_NAV_INTERIOR =
            "//header//a[@href='/ai-interior-design' and contains(text(),'AI interior design')]";
    private static final String XPATH_BLOG_NAV_VIRTUAL_STAGING =
            "//header//a[@href='/virtual-staging' and contains(text(),'Virtual staging')]";
    private static final String XPATH_BLOG_NAV_FOR_AGENTS =
            "//header//a[@href='/for-realtors' and contains(text(),'For agents')]";
    private static final String XPATH_BLOG_NAV_PRICING =
            "//header//a[@href='/pricing' and contains(text(),'Pricing')]";
    private static final String XPATH_BLOG_NAV_START_FREE_BTN =
            "//header//a[@href='/auth/signup' and contains(.,'Start free')]";

    // =========================================================================
    // 2. BLOG HERO SECTION
    // =========================================================================
    private static final String XPATH_BLOG_HERO_TITLE =
            "//section//h1[contains(.,'Virtual staging')]";
    private static final String XPATH_BLOG_HERO_DESCRIPTION =
            "//section//p[contains(text(),'Plain-English writing')]";

    // =========================================================================
    // 3. BLOG POST CARDS
    // =========================================================================
    private static final String XPATH_BLOG_ANY_POST_CARD =
            "//section//a[contains(@href, '/blog/')]";
    private static final String XPATH_BLOG_POST_CA_AB_723 =
            "//a[@href='/blog/ca-ab-723-for-agents']";
    private static final String XPATH_BLOG_POST_CA_AB_723_TITLE =
            "//a[@href='/blog/ca-ab-723-for-agents']//h2";
    private static final String XPATH_BLOG_POST_STATE_RULES =
            "//a[@href='/blog/state-by-state-virtual-staging-rules']";
    private static final String XPATH_BLOG_POST_STATE_RULES_TITLE =
            "//a[@href='/blog/state-by-state-virtual-staging-rules']//h2";
    private static final String XPATH_BLOG_POST_STRUCTURAL_DRIFT =
            "//a[@href='/blog/structural-drift-in-virtual-staging']";
    private static final String XPATH_BLOG_POST_STRUCTURAL_DRIFT_TITLE =
            "//a[@href='/blog/structural-drift-in-virtual-staging']//h2";

    // =========================================================================
    // 4. FOOTER & WIDGET
    // =========================================================================
    private static final String XPATH_BLOG_FOOTER_COPYRIGHT =
            "//footer[contains(.,'© Hausey')]";
    private static final String XPATH_BLOG_FEEDBACK_FAB_BTN =
            "//button[@aria-label='Give feedback']";

    private final Link linkNavInterior;
    private final Link linkNavVirtualStaging;
    private final Link linkNavForAgents;
    private final Link linkNavPricing;
    private final Link linkNavStartFree;
    private final BaseElement labelHeroTitle;
    private final BaseElement labelHeroDescription;
    private final Locator locatorAnyPostCard;
    private final Link linkPostCaAb723;
    private final BaseElement labelPostCaAb723Title;
    private final Link linkPostStateRules;
    private final BaseElement labelPostStateRulesTitle;
    private final Link linkPostStructuralDrift;
    private final BaseElement labelPostStructuralDriftTitle;
    private final BaseElement labelFooterCopyright;
    private final Button buttonFeedbackFab;

    public HauseyBlog(Page page) {
        super(page);
        this.linkNavInterior = blogLink(XPATH_BLOG_NAV_INTERIOR, "lnk_Blog_NavInterior");
        this.linkNavVirtualStaging = blogLink(XPATH_BLOG_NAV_VIRTUAL_STAGING, "lnk_Blog_NavVirtualStaging");
        this.linkNavForAgents = blogLink(XPATH_BLOG_NAV_FOR_AGENTS, "lnk_Blog_NavForAgents");
        this.linkNavPricing = blogLink(XPATH_BLOG_NAV_PRICING, "lnk_Blog_NavPricing");
        this.linkNavStartFree = blogLink(XPATH_BLOG_NAV_START_FREE_BTN, "lnk_Blog_NavStartFree");
        this.labelHeroTitle = blogLabel(XPATH_BLOG_HERO_TITLE, "lbl_Blog_HeroTitle");
        this.labelHeroDescription = blogLabel(XPATH_BLOG_HERO_DESCRIPTION, "lbl_Blog_HeroDescription");
        this.locatorAnyPostCard = page.locator(XPATH_BLOG_ANY_POST_CARD);
        this.linkPostCaAb723 = blogLink(XPATH_BLOG_POST_CA_AB_723, "lnk_Blog_PostCaAb723");
        this.labelPostCaAb723Title = blogLabel(XPATH_BLOG_POST_CA_AB_723_TITLE, "lbl_Blog_PostCaAb723Title");
        this.linkPostStateRules = blogLink(XPATH_BLOG_POST_STATE_RULES, "lnk_Blog_PostStateRules");
        this.labelPostStateRulesTitle = blogLabel(XPATH_BLOG_POST_STATE_RULES_TITLE, "lbl_Blog_PostStateRulesTitle");
        this.linkPostStructuralDrift = blogLink(XPATH_BLOG_POST_STRUCTURAL_DRIFT, "lnk_Blog_PostStructuralDrift");
        this.labelPostStructuralDriftTitle = blogLabel(XPATH_BLOG_POST_STRUCTURAL_DRIFT_TITLE, "lbl_Blog_PostStructuralDriftTitle");
        this.labelFooterCopyright = blogLabel(XPATH_BLOG_FOOTER_COPYRIGHT, "lbl_Blog_FooterCopyright");
        this.buttonFeedbackFab = new Button(page.locator(XPATH_BLOG_FEEDBACK_FAB_BTN), "btn_Blog_FeedbackFab");
    }

    public void openBlogPage() {
        LOGGER.info("[ACTION] Open Hausey blog page");
        navigateTo(EnvironmentConfig.getApplicationUrl(UrlConstants.BLOG_PAGE_PATH));
        LOGGER.info("[ACTION] Open Hausey blog page completed");
    }

    public void verifyBlogPageLoaded() {
        LOGGER.info("[ACTION] Verify Hausey blog page loaded");
        String currentUrl = getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains(UrlConstants.BLOG_PAGE_PATH),
                "Expected blog URL to contain " + UrlConstants.BLOG_PAGE_PATH + " but was " + currentUrl);
        LOGGER.info("[ACTION] Verify Hausey blog page loaded completed");
    }

    public void verifyBlogHeadingVisible() {
        LOGGER.info("[ACTION] Verify Hausey Blog heading visible");
        new BaseElement(
                page.getByText("Hausey Blog", new Page.GetByTextOptions().setExact(true)),
                "lbl_Blog_Heading")
                .shouldBeVisible();
        LOGGER.info("[ACTION] Verify Hausey Blog heading visible completed");
    }

    public void verifyAllBlogPostsVisible() {
        LOGGER.info("[ACTION] Verify all blog posts visible");
        new BaseElement(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(POST_CA_AB_723)),
                "lnk_Blog_PostCaAb723").shouldBeVisible();
        new BaseElement(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(POST_STATE_RULES)),
                "lnk_Blog_PostStateRules").shouldBeVisible();
        new BaseElement(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(POST_STRUCTURAL_DRIFT)),
                "lnk_Blog_PostStructuralDrift").shouldBeVisible();
        LOGGER.info("[ACTION] Verify all blog posts visible completed");
    }

    public void clickPostCaAb723() {
        clickPostByName(POST_CA_AB_723);
    }

    public void clickPostStateRules() {
        clickPostByName(POST_STATE_RULES);
    }

    public void clickPostStructuralDrift() {
        clickPostByName(POST_STRUCTURAL_DRIFT);
    }

    public void verifyPostHeading(String headingName) {
        LOGGER.info("[ACTION] Verify blog post heading - {}", headingName);
        new BaseElement(
                page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(headingName)),
                "lbl_Blog_PostHeading")
                .shouldBeVisible();
        LOGGER.info("[ACTION] Verify blog post heading - {} completed", headingName);
    }

    public void clickNavInterior() {
        clickNavigationLink(linkNavInterior, UrlConstants.AI_INTERIOR_DESIGN_PAGE_PATH, "AI interior design");
    }

    public void clickNavVirtualStaging() {
        clickNavigationLink(linkNavVirtualStaging, UrlConstants.VIRTUAL_STAGING_FOOTER_PAGE_PATH, "Virtual staging");
    }

    public void clickNavForAgents() {
        clickNavigationLink(linkNavForAgents, UrlConstants.FOR_REALTORS_PAGE_PATH, "For agents");
    }

    public void clickNavPricing() {
        clickNavigationLink(linkNavPricing, UrlConstants.PRICING_PAGE_PATH, "Pricing");
    }

    public void clickNavStartFree() {
        clickSignupLink(linkNavStartFree, "Start free");
    }

    public String getHeroTitle() {
        labelHeroTitle.scrollIntoView();
        return labelHeroTitle.getText();
    }

    public String getHeroDescription() {
        labelHeroDescription.scrollIntoView();
        return labelHeroDescription.getText();
    }

    public int getPostCardCount() {
        int count = locatorAnyPostCard.count();
        LOGGER.info("[ACTION] Get blog post card count with result: {}", count);
        return count;
    }

    public String getPostCaAb723Title() {
        labelPostCaAb723Title.scrollIntoView();
        return labelPostCaAb723Title.getText();
    }

    public String getPostStateRulesTitle() {
        labelPostStateRulesTitle.scrollIntoView();
        return labelPostStateRulesTitle.getText();
    }

    public String getPostStructuralDriftTitle() {
        labelPostStructuralDriftTitle.scrollIntoView();
        return labelPostStructuralDriftTitle.getText();
    }

    public void verifyFooterCopyrightVisible() {
        LOGGER.info("[ACTION] Verify Blog footer copyright visible");
        labelFooterCopyright.scrollIntoView();
        labelFooterCopyright.shouldBeVisible();
        LOGGER.info("[ACTION] Verify Blog footer copyright visible completed");
    }

    public void clickFeedbackFab() {
        LOGGER.info("[ACTION] Click Blog feedback FAB button");
        buttonFeedbackFab.scrollIntoView();
        buttonFeedbackFab.clickButton();
        LOGGER.info("[ACTION] Click Blog feedback FAB button completed");
    }

    private Link blogLink(String xpath, String elementName) {
        return new Link(page.locator(xpath), elementName);
    }

    private BaseElement blogLabel(String xpath, String elementName) {
        return new BaseElement(page.locator(xpath), elementName);
    }

    private void clickNavigationLink(Link link, String path, String linkName) {
        LOGGER.info("[ACTION] Click Blog nav - {}", linkName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(path);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Blog nav - {} completed - navigated to {}", linkName, targetUrl);
    }

    private void clickSignupLink(Link link, String linkName) {
        LOGGER.info("[ACTION] Click Blog {} link", linkName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(UrlConstants.SIGN_UP_PAGE_PATH);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Blog {} link completed - navigated to {}", linkName, targetUrl);
    }

    private void clickPostByName(String postName) {
        LOGGER.info("[ACTION] Click Blog post - {}", postName);
        Locator postLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(postName));
        postLink.scrollIntoViewIfNeeded();
        postLink.click();
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Blog post - {} completed", postName);
    }

    private void clickPostCard(Link link, String postPath, String postName) {
        LOGGER.info("[ACTION] Click Blog post - {}", postName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(postPath);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Blog post - {} completed - navigated to {}", postName, targetUrl);
    }

    private String normalizeUrl(String url) {
        return url.endsWith("/") ? url : url + "/";
    }
}
