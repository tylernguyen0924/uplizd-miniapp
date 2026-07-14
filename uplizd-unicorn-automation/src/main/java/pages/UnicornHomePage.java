package pages;

import com.microsoft.playwright.Page;
import core.config.EnvironmentConfig;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.Link;
import core.elements.TextBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnicornHomePage extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(UnicornHomePage.class);

    private static final String XPATH_HERO_BADGE = "//div[contains(normalize-space(),'Build Faster, Save Bigger')]";
    private static final String XPATH_HERO_H1_SPAN1 = "//h1//span[contains(normalize-space(),'Free & Special Offers to Small Businesses')]";
    private static final String XPATH_HERO_H1_SPAN2 = "//h1//span[contains(normalize-space(),'Multi-Agent AI Platform for Startups')]";
    private static final String XPATH_HERO_GRADIENT_SPAN = "//span[contains(normalize-space(),'We Build & Launch Multi-Agent AI Applications')]";
    private static final String XPATH_HERO_CARD_1 = "//p[contains(normalize-space(),'have AI ideas and need to focus')]";
    private static final String XPATH_HERO_CARD_2 = "//p[contains(normalize-space(),'Stop wasting months on technical hurdles')]";
    private static final String XPATH_HERO_CARD_3 = "//p[contains(normalize-space(),'handle the complex multi-agent logic')]";
    private static final String XPATH_HERO_CARD_4 = "//p[contains(normalize-space(),'offer unified infrastructure for hosting')]";
    private static final String XPATH_HERO_CARD_5 = "//p[contains(normalize-space(),'need a custom UI')]";
    private static final String XPATH_BTN_EXPLORE_UPLIZD = "//a[contains(normalize-space(),'Explore Uplizd')]";
    private static final String XPATH_BTN_OUR_OFFERS = "//a[@href='#budget-guarantee'][contains(normalize-space(),'Our Offers')]";

    private static final String XPATH_SECTION2_BADGE = "//*[contains(normalize-space(),'Uplizd Information')]";
    private static final String XPATH_SECTION2_H2 = "//h2[contains(normalize-space(),'Exclusive') and contains(normalize-space(),'Platform Offers')]";
    private static final String XPATH_SECTION2_PARAGRAPH = "//p[contains(normalize-space(),'Uplizd provides advanced AI tools')]";
    private static final String XPATH_SECTION2_IMAGE = "//img[@alt='Workflow Automation Visual']";
    private static final String XPATH_SECTION2_STAT_CARD = "//*[contains(normalize-space(),'Save Clients 80% Time Enter Market')]";

    private static final String XPATH_OFFER1_LABEL = "//p[contains(normalize-space(),'Offer 1')]";
    private static final String XPATH_OFFER1_TITLE = "//h3[contains(normalize-space(),'We Build the Brain')]";
    private static final String XPATH_OFFER2_LABEL = "//p[contains(normalize-space(),'Offer 2')]";
    private static final String XPATH_OFFER2_TITLE = "//h3[contains(normalize-space(),'We Provide the Engine')]";
    private static final String XPATH_OFFER3_LABEL = "//p[contains(normalize-space(),'Offer 3')]";
    private static final String XPATH_OFFER3_TITLE = "//h3[contains(normalize-space(),'We Build the Face')]";

    private static final String XPATH_BUILT_FOR_H2 = "//h2[contains(normalize-space(),'Uplizd Unicorn is Built for')]";
    private static final String XPATH_CARD_SOLO_FOUNDER = "//h3[contains(normalize-space(),'The Visionary Solo Founder')]";
    private static final String XPATH_CARD_LEAN_STARTUP = "//h3[contains(normalize-space(),'The Lean Startup Team')]";
    private static final String XPATH_CARD_SCALING_BUSINESS = "//h3[contains(normalize-space(),'The Scaling Small Business')]";

    private static final String XPATH_PRICING_H2 = "//h2[contains(normalize-space(),'Transparent Pricing')]";
    private static final String XPATH_TABLE_TIER_LOGIC_ONLY = "//h3[contains(normalize-space(),'Logic Only')]";
    private static final String XPATH_TABLE_TIER_LOGIC_HOSTING = "//h3[contains(normalize-space(),'Logic + Hosting')]";
    private static final String XPATH_TABLE_TIER_FULLSTACK = "//h3[contains(normalize-space(),'Full-Stack Build')]";
    private static final String XPATH_TABLE_PRICE_FREE = "//*[contains(normalize-space(),'Free or Flat Project Fee')]";
    private static final String XPATH_TABLE_PRICE_HOSTING = "//*[contains(normalize-space(),'Hosting Fee Starts at $17/month')]";
    private static final String XPATH_TABLE_PRICE_MARKET = "//*[contains(normalize-space(),'Uplizd Offers the Best Price on the Market')]";
    private static final String XPATH_PROMISE_TITLE = "//*[contains(normalize-space(),'Our 120% Value Promise')]";
    private static final String XPATH_PROMISE_HEADING = "//*[contains(normalize-space(),'We Will Beat It By An Additional')]";
    private static final String XPATH_BTN_EXPLORE_PRICE = "//a[contains(normalize-space(),'Explore Regular Price')]";
    private static final String XPATH_LINK_EXPLORE_ON_UPLIZD = "//a[contains(normalize-space(),'Explore on Uplizd')]";

    private static final String XPATH_CORE_VALUES_BADGE = "//*[contains(normalize-space(),'Core Values')]";
    private static final String XPATH_CORE_VALUES_H2 = "//h2[contains(normalize-space(),'Small Startups, Businesses')]";
    private static final String XPATH_BENTO_CARD_SPEED = "//h3[contains(normalize-space(),'Lightning-fast Time-to-Market')]";
    private static final String XPATH_BENTO_CARD_COST = "//h3[contains(normalize-space(),'-80%')]";
    private static final String XPATH_BENTO_CARD_SCALE = "//h3[contains(normalize-space(),'Infinite Scalability')]";
    private static final String XPATH_BENTO_CARD_INTEGRATION = "//h3[contains(normalize-space(),'Instant Integration')]";

    private static final String XPATH_AGENTS_BADGE = "//*[contains(normalize-space(),'AI Agents')]";
    private static final String XPATH_AGENTS_SUBTITLE = "//span[contains(normalize-space(),'Multi-Agent AI Platform for Startups')]";
    private static final String XPATH_AGENT_CARD_1 = "//h3[contains(normalize-space(),'Regulatory Compliance Monitor')]";
    private static final String XPATH_AGENT_CARD_2 = "//h3[contains(normalize-space(),'Client Intake Document Agent')]";
    private static final String XPATH_AGENT_CARD_3 = "//h3[contains(normalize-space(),'Mood & Behavior Pattern Analyst')]";
    private static final String XPATH_AGENT_CARD_4 = "//h3[contains(normalize-space(),'Lead Intelligence Researcher')]";
    private static final String XPATH_AGENT_CARD_5 = "//h3[contains(normalize-space(),'Calendar Health Monitor')]";
    private static final String XPATH_AGENT_CARD_6 = "//h3[contains(normalize-space(),'Business Proposal Generator')]";
    private static final String XPATH_AGENT_CARD_7 = "//h3[contains(normalize-space(),'Travel Planning Agents')]";
    private static final String XPATH_AGENT_CARD_8 = "//h3[contains(normalize-space(),'Site Compliance Monitor')]";
    private static final String XPATH_AGENT_CARD_9 = "//h3[contains(normalize-space(),'DPD2 Subscriber Lifecycle Manager')]";

    private static final String XPATH_CTA_H2 = "//h2[contains(normalize-space(),'Ready To Bring Your Business')]";
    private static final String XPATH_CTA_LEFT_HEADING = "//h3[contains(normalize-space(),'Core Franchise or Develop Custom Solutions')]";
    private static final String XPATH_CTA_EMAIL = "//*[contains(normalize-space(),'info@uplizd.ai')]";
    private static final String XPATH_CTA_LOGO_IMG = "//img[@alt='Uplizd Logo']";
    private static final String CSS_FORM_INPUT_NAME = "input[name='name']";
    private static final String CSS_FORM_INPUT_COMPANY = "input[name='companyName']";
    private static final String CSS_FORM_INPUT_PHONE = "input[name='phone']";
    private static final String CSS_FORM_INPUT_EMAIL = "input[name='_replyto']";
    private static final String CSS_FORM_INPUT_SUBJECT = "input[name='subject']";
    private static final String CSS_FORM_TEXTAREA_MESSAGE = "textarea[name='message']";
    private static final String XPATH_BTN_SUBMIT = "//button[@type='submit'][contains(normalize-space(),'Submit Now')]";

    private final BaseElement heroBadge;
    private final BaseElement heroH1Span1;
    private final BaseElement heroH1Span2;
    private final BaseElement heroGradientSpan;
    private final Link buttonExploreUplizd;
    private final Link buttonOurOffers;
    private final Link buttonExplorePrice;
    private final Link linkExploreOnUplizd;
    private final Button buttonSubmit;
    private final TextBox inputName;
    private final TextBox inputCompany;
    private final TextBox inputPhone;
    private final TextBox inputEmail;
    private final TextBox inputSubject;
    private final TextBox textareaMessage;

    public UnicornHomePage(Page page) {
        super(page);
        this.heroBadge = elementByXpath(XPATH_HERO_BADGE, "txt_Hero_Badge");
        this.heroH1Span1 = elementByXpath(XPATH_HERO_H1_SPAN1, "txt_Hero_H1_Span1");
        this.heroH1Span2 = elementByXpath(XPATH_HERO_H1_SPAN2, "txt_Hero_H1_Span2");
        this.heroGradientSpan = elementByXpath(XPATH_HERO_GRADIENT_SPAN, "txt_Hero_Gradient_Span");
        this.buttonExploreUplizd = new Link(page.locator("xpath=" + XPATH_BTN_EXPLORE_UPLIZD), "lnk_Explore_Uplizd");
        this.buttonOurOffers = new Link(page.locator("xpath=" + XPATH_BTN_OUR_OFFERS), "lnk_Our_Offers");
        this.buttonExplorePrice = new Link(page.locator("xpath=" + XPATH_BTN_EXPLORE_PRICE), "lnk_Explore_Regular_Price");
        this.linkExploreOnUplizd = new Link(page.locator("xpath=" + XPATH_LINK_EXPLORE_ON_UPLIZD), "lnk_Explore_On_Uplizd");
        this.buttonSubmit = new Button(page.locator("xpath=" + XPATH_BTN_SUBMIT), "btn_Submit_Now");
        this.inputName = textBoxByCss(CSS_FORM_INPUT_NAME, "txt_Name");
        this.inputCompany = textBoxByCss(CSS_FORM_INPUT_COMPANY, "txt_Company");
        this.inputPhone = textBoxByCss(CSS_FORM_INPUT_PHONE, "txt_Phone");
        this.inputEmail = textBoxByCss(CSS_FORM_INPUT_EMAIL, "txt_Email");
        this.inputSubject = textBoxByCss(CSS_FORM_INPUT_SUBJECT, "txt_Subject");
        this.textareaMessage = textBoxByCss(CSS_FORM_TEXTAREA_MESSAGE, "txa_Message");
    }

    public void openHomePage() {
        LOGGER.info("[ACTION] Open Unicorn home page");
        navigateTo(EnvironmentConfig.getBaseUrl());
        LOGGER.info("[ACTION] Open Unicorn home page completed");
    }

    public void verifyHomePageLoaded() {
        LOGGER.info("[ACTION] Verify Unicorn home page loaded");
        verifyElementDisplayed(heroH1Span1);
        if (!getCurrentUrl().startsWith(EnvironmentConfig.getBaseOrigin())) {
            throw new AssertionError("Current URL should start with configured base origin.");
        }
        LOGGER.info("[ACTION] Verify Unicorn home page loaded completed");
    }

    public void verifyHeroSectionDisplayed() {
        LOGGER.info("[ACTION] Verify hero section displayed");
        verifyElementsDisplayed(heroBadge, heroH1Span1, heroH1Span2, heroGradientSpan);
        LOGGER.info("[ACTION] Verify hero section displayed completed");
    }

    public void verifyHeroCardsDisplayed() {
        LOGGER.info("[ACTION] Verify hero cards displayed");
        verifyXpathsDisplayed(
                XPATH_HERO_CARD_1,
                XPATH_HERO_CARD_2,
                XPATH_HERO_CARD_3,
                XPATH_HERO_CARD_4,
                XPATH_HERO_CARD_5
        );
        LOGGER.info("[ACTION] Verify hero cards displayed completed");
    }

    public void verifyHeroButtonsDisplayed() {
        LOGGER.info("[ACTION] Verify hero buttons displayed");
        verifyElementsDisplayed(buttonExploreUplizd, buttonOurOffers);
        LOGGER.info("[ACTION] Verify hero buttons displayed completed");
    }

    public void verifyInfoSectionDisplayed() {
        LOGGER.info("[ACTION] Verify information section displayed");
        verifyXpathsDisplayed(XPATH_SECTION2_BADGE, XPATH_SECTION2_H2, XPATH_SECTION2_PARAGRAPH);
        LOGGER.info("[ACTION] Verify information section displayed completed");
    }

    public void verifyInfoImageDisplayed() {
        LOGGER.info("[ACTION] Verify information image displayed");
        verifyXpathsDisplayed(XPATH_SECTION2_IMAGE, XPATH_SECTION2_STAT_CARD);
        LOGGER.info("[ACTION] Verify information image displayed completed");
    }

    public void verifyOfferCardsDisplayed() {
        LOGGER.info("[ACTION] Verify offer cards displayed");
        verifyXpathsDisplayed(
                XPATH_OFFER1_LABEL,
                XPATH_OFFER1_TITLE,
                XPATH_OFFER2_LABEL,
                XPATH_OFFER2_TITLE,
                XPATH_OFFER3_LABEL,
                XPATH_OFFER3_TITLE
        );
        LOGGER.info("[ACTION] Verify offer cards displayed completed");
    }

    public void verifyBuiltForSectionDisplayed() {
        LOGGER.info("[ACTION] Verify built for section displayed");
        verifyXpathsDisplayed(XPATH_BUILT_FOR_H2, XPATH_CARD_SOLO_FOUNDER, XPATH_CARD_LEAN_STARTUP, XPATH_CARD_SCALING_BUSINESS);
        LOGGER.info("[ACTION] Verify built for section displayed completed");
    }

    public void verifyPricingTableDisplayed() {
        LOGGER.info("[ACTION] Verify pricing table displayed");
        verifyXpathsDisplayed(
                XPATH_PRICING_H2,
                XPATH_TABLE_TIER_LOGIC_ONLY,
                XPATH_TABLE_TIER_LOGIC_HOSTING,
                XPATH_TABLE_TIER_FULLSTACK,
                XPATH_TABLE_PRICE_FREE,
                XPATH_TABLE_PRICE_HOSTING,
                XPATH_TABLE_PRICE_MARKET
        );
        LOGGER.info("[ACTION] Verify pricing table displayed completed");
    }

    public void verifyPricePromiseSectionDisplayed() {
        LOGGER.info("[ACTION] Verify price promise section displayed");
        verifyElementsDisplayed(
                elementByXpath(XPATH_PROMISE_TITLE, "txt_Value_Promise_Title"),
                elementByXpath(XPATH_PROMISE_HEADING, "txt_Value_Promise_Heading"),
                buttonExplorePrice
        );
        LOGGER.info("[ACTION] Verify price promise section displayed completed");
    }

    public void verifyCoreValuesSectionDisplayed() {
        LOGGER.info("[ACTION] Verify core values section displayed");
        verifyXpathsDisplayed(
                XPATH_CORE_VALUES_BADGE,
                XPATH_CORE_VALUES_H2,
                XPATH_BENTO_CARD_SPEED,
                XPATH_BENTO_CARD_COST,
                XPATH_BENTO_CARD_SCALE,
                XPATH_BENTO_CARD_INTEGRATION
        );
        LOGGER.info("[ACTION] Verify core values section displayed completed");
    }

    public void verifyAgentsSectionDisplayed() {
        LOGGER.info("[ACTION] Verify AI agents section displayed");
        verifyXpathsDisplayed(
                XPATH_AGENTS_BADGE,
                XPATH_AGENTS_SUBTITLE,
                XPATH_AGENT_CARD_1,
                XPATH_AGENT_CARD_2,
                XPATH_AGENT_CARD_3,
                XPATH_AGENT_CARD_4,
                XPATH_AGENT_CARD_5,
                XPATH_AGENT_CARD_6,
                XPATH_AGENT_CARD_7,
                XPATH_AGENT_CARD_8,
                XPATH_AGENT_CARD_9
        );
        LOGGER.info("[ACTION] Verify AI agents section displayed completed");
    }

    public void verifyCtaSectionDisplayed() {
        LOGGER.info("[ACTION] Verify CTA section displayed");
        verifyXpathsDisplayed(XPATH_CTA_H2, XPATH_CTA_LEFT_HEADING, XPATH_CTA_EMAIL, XPATH_CTA_LOGO_IMG);
        LOGGER.info("[ACTION] Verify CTA section displayed completed");
    }

    public void verifyContactFormDisplayed() {
        LOGGER.info("[ACTION] Verify contact form displayed");
        verifyElementsDisplayed(inputName, inputCompany, inputPhone, inputEmail, inputSubject, textareaMessage, buttonSubmit);
        LOGGER.info("[ACTION] Verify contact form displayed completed");
    }

    public void clickExploreUplizd() {
        LOGGER.info("[ACTION] Click Explore Uplizd link");
        buttonExploreUplizd.scrollIntoView();
        buttonExploreUplizd.openHrefInNewTab();
        LOGGER.info("[ACTION] Click Explore Uplizd link completed");
    }

    public void clickOurOffers() {
        LOGGER.info("[ACTION] Click Our Offers link");
        buttonOurOffers.scrollIntoView();
        buttonOurOffers.clickLink();
        LOGGER.info("[ACTION] Click Our Offers link completed");
    }

    public void clickExploreRegularPrice() {
        LOGGER.info("[ACTION] Click Explore Regular Price link");
        buttonExplorePrice.scrollIntoView();
        buttonExplorePrice.openHrefInNewTab();
        LOGGER.info("[ACTION] Click Explore Regular Price link completed");
    }

    public void clickExploreOnUplizd() {
        LOGGER.info("[ACTION] Click Explore on Uplizd link");
        linkExploreOnUplizd.scrollIntoView();
        linkExploreOnUplizd.openHrefInNewTab();
        LOGGER.info("[ACTION] Click Explore on Uplizd link completed");
    }

    public void verifyInfoSectionInView() {
        LOGGER.info("[ACTION] Verify information section in view");
        verifyElementDisplayed(elementByXpath(XPATH_SECTION2_BADGE, "txt_Info_Section_Anchor"));
        LOGGER.info("[ACTION] Verify information section in view completed");
    }

    public void verifyBuiltForSectionInView() {
        LOGGER.info("[ACTION] Verify built for section in view");
        verifyElementDisplayed(elementByXpath(XPATH_BUILT_FOR_H2, "txt_Built_For_Section_Anchor"));
        LOGGER.info("[ACTION] Verify built for section in view completed");
    }

    public void verifyPricingSectionInView() {
        LOGGER.info("[ACTION] Verify pricing section in view");
        verifyElementDisplayed(elementByXpath(XPATH_PRICING_H2, "txt_Pricing_Section_Anchor"));
        LOGGER.info("[ACTION] Verify pricing section in view completed");
    }

    public void verifyAgentsBadgeInView() {
        LOGGER.info("[ACTION] Verify AI agents section in view");
        verifyElementDisplayed(elementByXpath(XPATH_AGENTS_BADGE, "txt_AI_Agents_Section_Anchor"));
        LOGGER.info("[ACTION] Verify AI agents section in view completed");
    }

    public void verifyCtaSectionInView() {
        LOGGER.info("[ACTION] Verify CTA section in view");
        verifyElementDisplayed(elementByXpath(XPATH_CTA_H2, "txt_CTA_Section_Anchor"));
        LOGGER.info("[ACTION] Verify CTA section in view completed");
    }

    private void verifyXpathsDisplayed(String... xpaths) {
        for (String xpath : xpaths) {
            verifyElementDisplayed(elementByXpath(xpath, xpath));
        }
    }

    private void verifyElementsDisplayed(BaseElement... elements) {
        for (BaseElement element : elements) {
            verifyElementDisplayed(element);
        }
    }

    private BaseElement elementByXpath(String xpath, String elementName) {
        return new BaseElement(page.locator("xpath=" + xpath).first(), elementName);
    }

    private TextBox textBoxByCss(String cssSelector, String elementName) {
        return new TextBox(page.locator(cssSelector), elementName);
    }
}
