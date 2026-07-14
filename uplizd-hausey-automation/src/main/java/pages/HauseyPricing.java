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

public class HauseyPricing extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HauseyPricing.class);

    // =========================================================================
    // 1. NAVIGATION SWITCHER
    // =========================================================================
    private static final String XPATH_PRICING_MONTHLY_TOGGLE =
            "//button[normalize-space()='Monthly']";
    private static final String XPATH_PRICING_ANNUAL_TOGGLE =
            "//button[contains(normalize-space(),'Annual')]";

    // =========================================================================
    // 2. SUBSCRIPTION PLANS
    // =========================================================================
    private static final String XPATH_PLAN_FREE_START_BTN =
            "//div[p[text()='Free']]//button[contains(.,'Start Free')]";
    private static final String XPATH_PLAN_STARTER_START_BTN =
            "//div[p[text()='Starter']]//button[contains(.,'Start Starter')]";
    private static final String XPATH_PLAN_PRO_START_BTN =
            "//div[p[text()='Pro']]//button[contains(.,'Start Pro')]";
    private static final String XPATH_PLAN_AGENT_PRO_START_BTN =
            "//div[p[text()='Agent Pro']]//button[contains(.,'Start Agent Pro')]";
    private static final String XPATH_PLAN_PREMIER_START_BTN =
            "//div[p[text()='Premier']]//button[contains(.,'Start Premier')]";
    private static final String XPATH_PLAN_ENTERPRISE_CONTACT_BTN =
            "//div[p[text()='Enterprise']]//button[contains(.,'Contact Sales')]";

    // =========================================================================
    // 3. ONE-TIME PACKS (PAY ONCE)
    // =========================================================================
    private static final String XPATH_PACK_JUST_ONE =
            "//a[@href='/packs' and .//p[text()='Just One']]";
    private static final String XPATH_PACK_THREE_ROOMS =
            "//a[@href='/packs' and .//p[text()='Three Rooms']]";
    private static final String XPATH_PACK_FIVE_ROOMS =
            "//a[@href='/packs' and .//p[text()='Five Rooms']]";
    private static final String XPATH_PACK_FULL_HOUSE =
            "//a[@href='/packs' and .//p[text()='Full House']]";

    // =========================================================================
    // 4. SPECIAL FEATURES SECTIONS
    // =========================================================================
    private static final String XPATH_LINK_MLS_WORKS =
            "//div[@id='mls-safe']//a[@href='/for-realtors']";
    private static final String XPATH_LINK_ELEMENT_SWAP_TRY =
            "//div[@id='composite']//a[@href='/workspace']";

    // =========================================================================
    // 5. FAQ ACCORDIONS
    // =========================================================================
    private static final String XPATH_FAQ_ALL_ITEMS =
            "//details[contains(@class, 'group')]";
    private static final String XPATH_FAQ_FREE_PLAN =
            "//summary[contains(.,'How does the free plan work?')]";
    private static final String XPATH_FAQ_CANCEL =
            "//summary[contains(.,'Can I cancel anytime?')]";
    private static final String XPATH_FAQ_ROOM_DEFINITION =
            "//summary[contains(.,'What counts as a')]";
    private static final String XPATH_FAQ_REFUNDS =
            "//summary[contains(.,'Do you offer refunds?')]";
    private static final String XPATH_FAQ_ENTERPRISE =
            "//summary[contains(.,'Is there an enterprise plan?')]";

    // =========================================================================
    // 6. FLOATING WIDGET (FEEDBACK)
    // =========================================================================
    private static final String XPATH_PRICING_FEEDBACK_FAB_BTN =
            "//button[@aria-label='Give feedback']";

    private final Button buttonMonthlyToggle;
    private final Button buttonAnnualToggle;
    private final Button buttonPlanFreeStart;
    private final Button buttonPlanStarterStart;
    private final Button buttonPlanProStart;
    private final Button buttonPlanAgentProStart;
    private final Button buttonPlanPremierStart;
    private final Button buttonPlanEnterpriseContact;
    private final Link linkPackJustOne;
    private final Link linkPackThreeRooms;
    private final Link linkPackFiveRooms;
    private final Link linkPackFullHouse;
    private final Link linkMlsWorks;
    private final Link linkElementSwapTry;
    private final Locator locatorFaqAllItems;
    private final BaseElement summaryFaqFreePlan;
    private final BaseElement summaryFaqCancel;
    private final BaseElement summaryFaqRoomDefinition;
    private final BaseElement summaryFaqRefunds;
    private final BaseElement summaryFaqEnterprise;
    private final Button buttonFeedbackFab;

    public HauseyPricing(Page page) {
        super(page);
        this.buttonMonthlyToggle = pricingButton(XPATH_PRICING_MONTHLY_TOGGLE, "btn_Pricing_MonthlyToggle");
        this.buttonAnnualToggle = pricingButton(XPATH_PRICING_ANNUAL_TOGGLE, "btn_Pricing_AnnualToggle");
        this.buttonPlanFreeStart = pricingButton(XPATH_PLAN_FREE_START_BTN, "btn_Pricing_PlanFreeStart");
        this.buttonPlanStarterStart = pricingButton(XPATH_PLAN_STARTER_START_BTN, "btn_Pricing_PlanStarterStart");
        this.buttonPlanProStart = pricingButton(XPATH_PLAN_PRO_START_BTN, "btn_Pricing_PlanProStart");
        this.buttonPlanAgentProStart = pricingButton(XPATH_PLAN_AGENT_PRO_START_BTN, "btn_Pricing_PlanAgentProStart");
        this.buttonPlanPremierStart = pricingButton(XPATH_PLAN_PREMIER_START_BTN, "btn_Pricing_PlanPremierStart");
        this.buttonPlanEnterpriseContact = pricingButton(XPATH_PLAN_ENTERPRISE_CONTACT_BTN, "btn_Pricing_PlanEnterpriseContact");
        this.linkPackJustOne = pricingLink(XPATH_PACK_JUST_ONE, "lnk_Pricing_PackJustOne");
        this.linkPackThreeRooms = pricingLink(XPATH_PACK_THREE_ROOMS, "lnk_Pricing_PackThreeRooms");
        this.linkPackFiveRooms = pricingLink(XPATH_PACK_FIVE_ROOMS, "lnk_Pricing_PackFiveRooms");
        this.linkPackFullHouse = pricingLink(XPATH_PACK_FULL_HOUSE, "lnk_Pricing_PackFullHouse");
        this.linkMlsWorks = pricingLink(XPATH_LINK_MLS_WORKS, "lnk_Pricing_MlsWorks");
        this.linkElementSwapTry = pricingLink(XPATH_LINK_ELEMENT_SWAP_TRY, "lnk_Pricing_ElementSwapTry");
        this.locatorFaqAllItems = page.locator(XPATH_FAQ_ALL_ITEMS);
        this.summaryFaqFreePlan = pricingSummary(XPATH_FAQ_FREE_PLAN, "sum_Pricing_FaqFreePlan");
        this.summaryFaqCancel = pricingSummary(XPATH_FAQ_CANCEL, "sum_Pricing_FaqCancel");
        this.summaryFaqRoomDefinition = pricingSummary(XPATH_FAQ_ROOM_DEFINITION, "sum_Pricing_FaqRoomDefinition");
        this.summaryFaqRefunds = pricingSummary(XPATH_FAQ_REFUNDS, "sum_Pricing_FaqRefunds");
        this.summaryFaqEnterprise = pricingSummary(XPATH_FAQ_ENTERPRISE, "sum_Pricing_FaqEnterprise");
        this.buttonFeedbackFab = pricingButton(XPATH_PRICING_FEEDBACK_FAB_BTN, "btn_Pricing_FeedbackFab");
    }

    public void openPricingPage() {
        LOGGER.info("[ACTION] Open Hausey pricing page");
        navigateTo(EnvironmentConfig.getApplicationUrl(UrlConstants.PRICING_PAGE_PATH));
        LOGGER.info("[ACTION] Open Hausey pricing page completed");
    }

    public void verifyPricingPageLoaded() {
        LOGGER.info("[ACTION] Verify Hausey pricing page loaded");
        String currentUrl = getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains(UrlConstants.PRICING_PAGE_PATH),
                "Expected pricing URL to contain " + UrlConstants.PRICING_PAGE_PATH + " but was " + currentUrl);
        buttonMonthlyToggle.shouldBeVisible();
        buttonPlanFreeStart.shouldBeVisible();
        LOGGER.info("[ACTION] Verify Hausey pricing page loaded completed");
    }

    public void verifyPricingHeadingVisible() {
        LOGGER.info("[ACTION] Verify Pricing heading visible");
        new BaseElement(page.getByText("Pricing", new Page.GetByTextOptions().setExact(true)), "lbl_Pricing_Heading")
                .shouldBeVisible();
        LOGGER.info("[ACTION] Verify Pricing heading visible completed");
    }

    public void verifyAllSubscriptionPlansVisible() {
        LOGGER.info("[ACTION] Verify all subscription plans visible");
        String[] plans = {"Free", "Starter", "Pro", "Agent Pro", "Premier", "Enterprise"};
        for (String plan : plans) {
            new BaseElement(
                    page.getByText(plan, new Page.GetByTextOptions().setExact(true)),
                    "lbl_Pricing_Plan_" + plan.replace(" ", ""))
                    .shouldBeVisible();
        }
        LOGGER.info("[ACTION] Verify all subscription plans visible completed");
    }

    public void verifyPayPerUsePacksVisible() {
        LOGGER.info("[ACTION] Verify pay-per-use packs visible");
        new BaseElement(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Just One $2.99 1 room · 4")),
                "lnk_Pricing_PackJustOne").shouldBeVisible();
        new BaseElement(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Most Popular Three Rooms $6.")),
                "lnk_Pricing_PackThreeRooms").shouldBeVisible();
        new BaseElement(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Five Rooms $9.99 5 rooms · 4")),
                "lnk_Pricing_PackFiveRooms").shouldBeVisible();
        new BaseElement(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Full House $14.99 10 rooms ·")),
                "lnk_Pricing_PackFullHouse").shouldBeVisible();
        LOGGER.info("[ACTION] Verify pay-per-use packs visible completed");
    }

    public void clickMonthlyToggle() {
        LOGGER.info("[ACTION] Click Pricing Monthly toggle");
        buttonMonthlyToggle.scrollIntoView();
        buttonMonthlyToggle.clickButton();
        LOGGER.info("[ACTION] Click Pricing Monthly toggle completed");
    }

    public void clickAnnualToggle() {
        LOGGER.info("[ACTION] Click Pricing Annual toggle");
        buttonAnnualToggle.scrollIntoView();
        buttonAnnualToggle.clickButton();
        LOGGER.info("[ACTION] Click Pricing Annual toggle completed");
    }

    public void clickPlanFreeStart() {
        clickSignupButton(buttonPlanFreeStart, "Free");
    }

    public void clickPlanStarterStart() {
        clickSignupButton(buttonPlanStarterStart, "Starter");
    }

    public void clickPlanProStart() {
        clickSignupButton(buttonPlanProStart, "Pro");
    }

    public void clickPlanAgentProStart() {
        clickSignupButton(buttonPlanAgentProStart, "Agent Pro");
    }

    public void clickPlanPremierStart() {
        clickSignupButton(buttonPlanPremierStart, "Premier");
    }

    public void clickPlanEnterpriseContact() {
        LOGGER.info("[ACTION] Click Pricing Enterprise Contact Sales button");
        buttonPlanEnterpriseContact.scrollIntoView();
        buttonPlanEnterpriseContact.clickButton();
        LOGGER.info("[ACTION] Click Pricing Enterprise Contact Sales button completed");
    }

    public void clickPackJustOne() {
        clickPackLink(linkPackJustOne, "Just One");
    }

    public void clickPackThreeRooms() {
        clickPackLink(linkPackThreeRooms, "Three Rooms");
    }

    public void clickPackFiveRooms() {
        clickPackLink(linkPackFiveRooms, "Five Rooms");
    }

    public void clickPackFullHouse() {
        clickPackLink(linkPackFullHouse, "Full House");
    }

    public void clickMlsWorksLink() {
        clickNavigationLink(linkMlsWorks, UrlConstants.FOR_REALTORS_PAGE_PATH, "MLS-safer See how it works");
    }

    public void clickElementSwapTryLink() {
        clickNavigationLink(linkElementSwapTry, UrlConstants.WORKSPACE_PAGE_PATH, "Element Swap Try a generation");
    }

    public int getFaqItemCount() {
        int count = locatorFaqAllItems.count();
        LOGGER.info("[ACTION] Get FAQ item count with result: {}", count);
        return count;
    }

    public void clickFaqFreePlan() {
        clickFaqItem(summaryFaqFreePlan, "How does the free plan work?");
    }

    public void clickFaqCancel() {
        clickFaqItem(summaryFaqCancel, "Can I cancel anytime?");
    }

    public void clickFaqRoomDefinition() {
        clickFaqItem(summaryFaqRoomDefinition, "What counts as a room");
    }

    public void clickFaqRefunds() {
        clickFaqItem(summaryFaqRefunds, "Do you offer refunds?");
    }

    public void clickFaqEnterprise() {
        clickFaqItem(summaryFaqEnterprise, "Is there an enterprise plan?");
    }

    public void clickFeedbackFab() {
        LOGGER.info("[ACTION] Click Pricing feedback FAB button");
        buttonFeedbackFab.scrollIntoView();
        buttonFeedbackFab.clickButton();
        LOGGER.info("[ACTION] Click Pricing feedback FAB button completed");
    }

    private Button pricingButton(String xpath, String elementName) {
        return new Button(page.locator(xpath), elementName);
    }

    private Link pricingLink(String xpath, String elementName) {
        return new Link(page.locator(xpath), elementName);
    }

    private BaseElement pricingSummary(String xpath, String elementName) {
        return new BaseElement(page.locator(xpath), elementName);
    }

    private void clickSignupButton(Button button, String planName) {
        LOGGER.info("[ACTION] Click Pricing plan - Start {}", planName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(UrlConstants.SIGN_UP_PAGE_PATH);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        button.scrollIntoView();
        button.clickButton();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Pricing plan - Start {} completed - navigated to {}", planName, targetUrl);
    }

    private void clickPackLink(Link link, String packName) {
        LOGGER.info("[ACTION] Click Pricing pack - {}", packName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(UrlConstants.PACKS_PAGE_PATH);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Pricing pack - {} completed - navigated to {}", packName, targetUrl);
    }

    private void clickNavigationLink(Link link, String path, String linkName) {
        LOGGER.info("[ACTION] Click Pricing link - {}", linkName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(path);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Pricing link - {} completed - navigated to {}", linkName, targetUrl);
    }

    private void clickFaqItem(BaseElement summary, String question) {
        LOGGER.info("[ACTION] Click Pricing FAQ - {}", question);
        summary.scrollIntoView();
        summary.click();
        LOGGER.info("[ACTION] Click Pricing FAQ - {} completed", question);
    }

    private String normalizeUrl(String url) {
        return url.endsWith("/") ? url : url + "/";
    }
}
