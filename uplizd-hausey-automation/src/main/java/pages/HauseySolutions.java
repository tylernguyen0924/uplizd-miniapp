package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import core.config.EnvironmentConfig;
import core.constants.UrlConstants;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.Link;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class HauseySolutions {

    private static final Logger LOGGER = LoggerFactory.getLogger(HauseySolutions.class);

    // ==========================================
    // DROPDOWN "SOLUTIONS" (TRIGGER BUTTON)
    // ==========================================
    private static final String XPATH_SOLUTIONS_DROPDOWN_BTN =
            "//button[contains(normalize-space(),'Solutions')]";

    // ==========================================
    // DROPDOWN ITEMS (SOLUTIONS MENU)
    // ==========================================
    private static final String XPATH_SOLUTIONS_REMODELERS =
            "//a[@href='/remodelers' and contains(.,'For Remodelers')]";
    private static final String XPATH_SOLUTIONS_KITCHEN_BATH =
            "//a[@href='/kitchen-bath-remodelers' and contains(.,'Kitchen & Bath')]";
    private static final String XPATH_SOLUTIONS_EXTERIOR =
            "//a[@href='/exterior-remodelers' and contains(.,'Exterior Remodelers')]";
    private static final String XPATH_SOLUTIONS_DESIGN_BUILD =
            "//a[@href='/design-build-firms' and contains(.,'Design-Build Firms')]";
    private static final String XPATH_SOLUTIONS_PRE_SALES =
            "//a[@href='/pre-sales-visualization-software' and contains(.,'Pre-Sales Visualization')]";
    private static final String XPATH_SOLUTIONS_DESIGNERS =
            "//a[@href='/ai-interior-design' and contains(.,'For Designers')]";
    private static final String XPATH_SOLUTIONS_ELEMENT_SWAP =
            "//a[@href='/ai-element-swap' and contains(.,'Element Swap')]";
    private static final String XPATH_SOLUTIONS_REALTORS =
            "//a[@href='/for-realtors' and contains(.,'For Real Estate Agents')]";
    private static final String XPATH_SOLUTIONS_VIRTUAL_STAGING =
            "//a[@href='/virtual-staging-for-real-estate' and contains(.,'Virtual Staging')]";

    private final Button buttonDropdown;
    private final Link linkRemodelers;
    private final Link linkKitchenBath;
    private final Link linkExterior;
    private final Link linkDesignBuild;
    private final Link linkPreSales;
    private final Link linkDesigners;
    private final Link linkElementSwap;
    private final Link linkRealtors;
    private final Link linkVirtualStaging;
    private final Page page;

    public HauseySolutions(Page page) {
        this.page = page;
        this.buttonDropdown = new Button(page.locator(XPATH_SOLUTIONS_DROPDOWN_BTN), "btn_Solutions_Dropdown");
        this.linkRemodelers = solutionLink(page, XPATH_SOLUTIONS_REMODELERS, "lnk_Solutions_Remodelers");
        this.linkKitchenBath = solutionLink(page, XPATH_SOLUTIONS_KITCHEN_BATH, "lnk_Solutions_KitchenBath");
        this.linkExterior = solutionLink(page, XPATH_SOLUTIONS_EXTERIOR, "lnk_Solutions_Exterior");
        this.linkDesignBuild = solutionLink(page, XPATH_SOLUTIONS_DESIGN_BUILD, "lnk_Solutions_DesignBuild");
        this.linkPreSales = solutionLink(page, XPATH_SOLUTIONS_PRE_SALES, "lnk_Solutions_PreSales");
        this.linkDesigners = solutionLink(page, XPATH_SOLUTIONS_DESIGNERS, "lnk_Solutions_Designers");
        this.linkElementSwap = solutionLink(page, XPATH_SOLUTIONS_ELEMENT_SWAP, "lnk_Solutions_ElementSwap");
        this.linkRealtors = solutionLink(page, XPATH_SOLUTIONS_REALTORS, "lnk_Solutions_Realtors");
        this.linkVirtualStaging = solutionLink(page, XPATH_SOLUTIONS_VIRTUAL_STAGING, "lnk_Solutions_VirtualStaging");
    }

    public void hoverDropdown() {
        LOGGER.info("[ACTION] Hover Solutions dropdown");
        buttonDropdown.scrollIntoView();
        buttonDropdown.hover();
        LOGGER.info("[ACTION] Hover Solutions dropdown completed");
    }

    public void clickRemodelers() {
        clickSolutionLink(linkRemodelers, UrlConstants.REMODELERS_PAGE_PATH, "For Remodelers");
    }

    public void clickKitchenBath() {
        clickSolutionLink(linkKitchenBath, UrlConstants.KITCHEN_BATH_PAGE_PATH, "Kitchen & Bath");
    }

    public void clickExterior() {
        clickSolutionLink(linkExterior, UrlConstants.EXTERIOR_PAGE_PATH, "Exterior Remodelers");
    }

    public void clickDesignBuild() {
        clickSolutionLink(linkDesignBuild, UrlConstants.DESIGN_BUILD_PAGE_PATH, "Design-Build Firms");
    }

    public void clickPreSales() {
        clickSolutionLink(linkPreSales, UrlConstants.PRE_SALES_PAGE_PATH, "Pre-Sales Visualization");
    }

    public void clickDesigners() {
        clickSolutionLink(linkDesigners, UrlConstants.DESIGNERS_PAGE_PATH, "For Designers");
    }

    public void clickElementSwap() {
        clickSolutionLink(linkElementSwap, UrlConstants.ELEMENT_SWAP_PAGE_PATH, "Element Swap");
    }

    public void clickRealtors() {
        clickSolutionLink(linkRealtors, UrlConstants.FOR_REALTORS_PAGE_PATH, "For Real Estate Agents");
    }

    public void clickVirtualStaging() {
        clickSolutionLink(linkVirtualStaging, UrlConstants.VIRTUAL_STAGING_PAGE_PATH, "Virtual Staging");
    }

    public void verifySolutionPageLoaded(String path, String expectedText) {
        LOGGER.info("[ACTION] Verify solution page loaded - {} with text: {}", path, expectedText);
        String currentUrl = page.url();
        Assert.assertTrue(
                currentUrl.contains(path),
                "Expected solution URL to contain " + path + " but was " + currentUrl);
        Locator contentLocator = page.getByRole(
                AriaRole.HEADING,
                new Page.GetByRoleOptions().setName(expectedText));
        if (contentLocator.count() == 0) {
            contentLocator = page.getByText(expectedText);
        }
        new BaseElement(contentLocator.first(), "lbl_Solution_PageContent").shouldBeVisible();
        LOGGER.info("[ACTION] Verify solution page loaded completed - {}", path);
    }

    private static Link solutionLink(Page page, String xpath, String elementName) {
        return new Link(page.locator(xpath), elementName);
    }

    private void clickSolutionLink(Link link, String path, String solutionName) {
        LOGGER.info("[ACTION] Click Solutions - {}", solutionName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(path);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        hoverDropdown();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Solutions - {} completed - navigated to {}", solutionName, targetUrl);
    }

    private String normalizeUrl(String url) {
        return url.endsWith("/") ? url : url + "/";
    }
}
