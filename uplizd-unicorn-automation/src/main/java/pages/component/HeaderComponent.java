package pages.component;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import core.elements.Link;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;

public class HeaderComponent extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HeaderComponent.class);

    private static final String CSS_NAV_LOGO = "nav a[href='index.html']";
    private static final String CSS_NAV_ABOUT = "nav a[href*='#about']";
    private static final String CSS_NAV_WHO_WE_BUILD_FOR = "nav a[href*='#who-we-build-for']";
    private static final String CSS_NAV_PRICING = "nav a[href*='#budget-guarantee']";
    private static final String CSS_NAV_AI_AGENTS = "nav a[href*='#ai-agents']";
    private static final String CSS_NAV_BLOGS = "nav a[href='blogs.html']";
    private static final String CSS_BTN_CONTACT_US = "nav a[href*='#story-end']";
    private static final String CSS_MOBILE_MENU_BUTTON = "#mobile-menu-btn";

    public HeaderComponent(Page page) {
        super(page);
    }

    public void clickLogo() {
        LOGGER.info("[ACTION] Click header logo");
        clickHeaderLink(CSS_NAV_LOGO, "Uplizd Unicorn", "lnk_Header_Logo");
        waitForPageLoaded();
        LOGGER.info("[ACTION] Click header logo completed");
    }

    public void clickNavAbout() {
        LOGGER.info("[ACTION] Click header nav About Uplizd");
        clickHeaderLink(CSS_NAV_ABOUT, "About Uplizd", "lnk_Header_About");
        LOGGER.info("[ACTION] Click header nav About Uplizd completed");
    }

    public void clickNavWhoWeBuildFor() {
        LOGGER.info("[ACTION] Click header nav Who We Build For");
        clickHeaderLink(CSS_NAV_WHO_WE_BUILD_FOR, "Who We Build For", "lnk_Header_Who_We_Build_For");
        LOGGER.info("[ACTION] Click header nav Who We Build For completed");
    }

    public void clickNavPricing() {
        LOGGER.info("[ACTION] Click header nav Pricing");
        clickHeaderLink(CSS_NAV_PRICING, "Pricing", "lnk_Header_Pricing");
        LOGGER.info("[ACTION] Click header nav Pricing completed");
    }

    public void clickNavAIAgents() {
        LOGGER.info("[ACTION] Click header nav AI Agents");
        clickHeaderLink(CSS_NAV_AI_AGENTS, "AI Agents", "lnk_Header_AI_Agents");
        LOGGER.info("[ACTION] Click header nav AI Agents completed");
    }

    public void clickNavBlogs() {
        LOGGER.info("[ACTION] Click header nav Blogs");
        clickHeaderLink(CSS_NAV_BLOGS, "Blogs", "lnk_Header_Blogs");
        waitForPageLoaded();
        LOGGER.info("[ACTION] Click header nav Blogs completed");
    }

    public void clickContactUs() {
        LOGGER.info("[ACTION] Click header Contact Us");
        clickHeaderLink(CSS_BTN_CONTACT_US, "Contact Us", "btn_Header_Contact_Us");
        LOGGER.info("[ACTION] Click header Contact Us completed");
    }

    private void clickHeaderLink(String cssSelector, String text, String elementName) {
        Link visibleLink = visibleLink(cssSelector, text, elementName);
        if (!visibleLink.isVisible()) {
            openMobileMenu();
            visibleLink = visibleLink(cssSelector, text, elementName);
        }
        visibleLink.clickLink();
    }

    private Link visibleLink(String cssSelector, String text, String elementName) {
        Locator locator = page.locator(cssSelector + ":visible")
                .filter(new Locator.FilterOptions().setHasText(text))
                .first();
        return new Link(locator, elementName);
    }

    private void openMobileMenu() {
        Locator mobileMenuButton = page.locator(CSS_MOBILE_MENU_BUTTON);
        if (mobileMenuButton.isVisible()) {
            LOGGER.info("[ACTION] Open mobile menu");
            mobileMenuButton.click();
            LOGGER.info("[ACTION] Open mobile menu completed");
        }
    }
}
