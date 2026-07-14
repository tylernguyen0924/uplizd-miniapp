package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import core.base.BasePage;
import core.config.EnvironmentConfig;
import core.constants.UrlConstants;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.Link;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class HauseyHomePage extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HauseyHomePage.class);

    private static final String CSS_VIDEO_IFRAME = "iframe[title=\"Hausey: MLS-Safe Virtual Staging\"]";
    private static final String CSS_VIDEO_PLAYER_CONTROLS = ".player-controls-background";

    private static final String XPATH_HOME_HERO_H1 =
            "//h1[contains(normalize-space(),'One photo') and contains(normalize-space(),'Ten styles')]";
    private static final String XPATH_HOME_HERO_SUBTEXT =
            "//p[contains(normalize-space(),'AI interior design and virtual staging')]";

    private final BaseElement labelHomeHeroHeading;
    private final BaseElement labelHomeHeroSubtext;

    private final BaseElement labelDesignDirections;
    private final BaseElement headingDesignDirections;
    private final BaseElement labelOutputShowcase;
    private final BaseElement headingOutputShowcase;
    private final BaseElement labelTransformations;
    private final BaseElement headingTransformations;
    private final BaseElement labelHowItWorks;
    private final BaseElement headingHowItWorks;
    private final BaseElement labelWhyHausey;
    private final BaseElement headingWhyHausey;
    private final BaseElement labelBuiltFor;
    private final BaseElement headingBuiltFor;
    private final BaseElement labelWhatPeopleSay;
    private final BaseElement headingWhatPeopleSay;
    private final BaseElement labelForRealEstateAgents;
    private final BaseElement headingForRealEstateAgents;
    private final BaseElement labelPricing;
    private final BaseElement headingPricing;
    private final BaseElement labelFaq;
    private final BaseElement headingFaq;
    private final BaseElement labelStartNow;
    private final BaseElement headingStartNow;
    private final BaseElement labelInviteDesignerFriends;
    private final BaseElement headingInviteDesignerFriends;

    private final BaseElement labelWhoUsesHausey;
    private final Locator videoPlayerControls;

    private final Button buttonTryItNowFree;
    private final Button buttonSeeHowMlsSaferWorks;
    private final Button buttonSeePricing;
    private final Locator buttonTryItFree;
    private final Link linkSignUpToStartInviting;
    private final Link linkContractorsDesignBuild;
    private final Link linkDesignersHomeowners;
    private final Link linkRealEstateAgents;

    public HauseyHomePage(Page page) {
        super(page);
        this.labelHomeHeroHeading = new BaseElement(page.locator(XPATH_HOME_HERO_H1), "lbl_Home_HeroHeading");
        this.labelHomeHeroSubtext = new BaseElement(page.locator(XPATH_HOME_HERO_SUBTEXT), "lbl_Home_HeroSubtext");

        this.labelDesignDirections = new BaseElement(
                page.getByText("Design directions", new Page.GetByTextOptions().setExact(true)),
                "lbl_Home_DesignDirections");
        this.headingDesignDirections = heading("Every room, ten taste levels", "lbl_Home_DesignDirectionsHeading");
        this.labelOutputShowcase = new BaseElement(page.getByText("Output showcase"), "lbl_Home_OutputShowcase");
        this.headingOutputShowcase = heading("One photo in. Ten premium", "lbl_Home_OutputShowcaseHeading");
        this.labelTransformations = new BaseElement(page.getByText("Transformations"), "lbl_Home_Transformations");
        this.headingTransformations = heading("From ordinary to editorial.", "lbl_Home_TransformationsHeading");
        this.labelHowItWorks = new BaseElement(page.getByText("How it works"), "lbl_Home_HowItWorks");
        this.headingHowItWorks = heading("Three steps. Sixty seconds.", "lbl_Home_HowItWorksHeading");
        this.labelWhyHausey = new BaseElement(page.getByText("Why Hausey"), "lbl_Home_WhyHausey");
        this.headingWhyHausey = heading("Weeks of design work,", "lbl_Home_WhyHauseyHeading");
        this.labelBuiltFor = new BaseElement(page.getByText("Built for"), "lbl_Home_BuiltFor");
        this.headingBuiltFor = heading("One tool. Three audiences.", "lbl_Home_BuiltForHeading");
        this.labelWhatPeopleSay = new BaseElement(page.getByText("What people say"), "lbl_Home_WhatPeopleSay");
        this.headingWhatPeopleSay = heading("Trusted by designers who care", "lbl_Home_WhatPeopleSayHeading");
        this.labelForRealEstateAgents = new BaseElement(page.getByText("For real estate agents"), "lbl_Home_ForRealEstateAgents");
        this.headingForRealEstateAgents = heading("Virtual staging, MLS-saferr.", "lbl_Home_ForRealEstateAgentsHeading");
        this.labelPricing = new BaseElement(page.getByText("Pricing"), "lbl_Home_Pricing");
        this.headingPricing = heading("Half the price. Twice the", "lbl_Home_PricingHeading");
        this.labelFaq = new BaseElement(page.getByText("FAQ"), "lbl_Home_Faq");
        this.headingFaq = heading("Frequently asked.", "lbl_Home_FaqHeading");
        this.labelStartNow = new BaseElement(page.getByText("Start now"), "lbl_Home_StartNow");
        this.headingStartNow = heading("Your next design is sixty", "lbl_Home_StartNowHeading");
        this.labelInviteDesignerFriends = new BaseElement(
                page.getByText("Invite your designer friends"),
                "lbl_Home_InviteDesignerFriends");
        this.headingInviteDesignerFriends = heading(
                "Get 2 free refinements every",
                "lbl_Home_InviteDesignerFriendsHeading");

        this.labelWhoUsesHausey = new BaseElement(page.getByText("Who uses Hausey"), "lbl_Home_WhoUsesHausey");
        this.videoPlayerControls = page.locator(CSS_VIDEO_IFRAME)
                .contentFrame()
                .locator(CSS_VIDEO_PLAYER_CONTROLS);

        this.buttonTryItNowFree = new Button(
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Try it now — free")),
                "btn_Home_TryItNowFree");
        this.buttonSeeHowMlsSaferWorks = new Button(
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("See how MLS-safer works")),
                "btn_Home_SeeHowMlsSaferWorks");
        this.buttonSeePricing = new Button(
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("See pricing")),
                "btn_Home_SeePricing");
        this.buttonTryItFree = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Try it free"));
        this.linkSignUpToStartInviting = new Link(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Sign up to start inviting")),
                "lnk_Home_SignUpToStartInviting");
        this.linkContractorsDesignBuild = new Link(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Contractors & Design-Build")),
                "lnk_Home_ContractorsDesignBuild");
        this.linkDesignersHomeowners = new Link(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Designers & Homeowners")),
                "lnk_Home_DesignersHomeowners");
        this.linkRealEstateAgents = new Link(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Real Estate Agents")),
                "lnk_Home_RealEstateAgents");
    }

    public void openHomePage() {
        LOGGER.info("[ACTION] Open Hausey home page");
        navigateTo(EnvironmentConfig.getBaseUrl());
        LOGGER.info("[ACTION] Open Hausey home page completed");
    }

    public void verifyHomePageLoaded() {
        LOGGER.info("[ACTION] Verify Hausey home page loaded");
        String currentUrl = getCurrentUrl();
        Assert.assertTrue(
                currentUrl.startsWith(EnvironmentConfig.getBaseOrigin()),
                "Expected home URL to start with " + EnvironmentConfig.getBaseOrigin() + " but was " + currentUrl);
        labelHomeHeroHeading.shouldBeVisible();
        labelHomeHeroSubtext.shouldBeVisible();
        LOGGER.info("[ACTION] Verify Hausey home page loaded completed");
    }

    public void verifyAllHomePageSectionsDisplayed() {
        LOGGER.info("[ACTION] Verify all Hausey home page sections displayed");
        verifyDesignDirectionsSectionDisplayed();
        verifyOutputShowcaseSectionDisplayed();
        verifyTransformationsSectionDisplayed();
        verifyHowItWorksSectionDisplayed();
        verifyWhyHauseySectionDisplayed();
        verifyBuiltForSectionDisplayed();
        verifyWhatPeopleSaySectionDisplayed();
        verifyForRealEstateAgentsSectionDisplayed();
        verifyPricingSectionDisplayed();
        verifyFaqSectionDisplayed();
        verifyStartNowSectionDisplayed();
        verifyInviteDesignerFriendsSectionDisplayed();
        LOGGER.info("[ACTION] Verify all Hausey home page sections displayed completed");
    }

    public void verifyDesignDirectionsSectionDisplayed() {
        verifySection(labelDesignDirections, headingDesignDirections);
    }

    public void verifyOutputShowcaseSectionDisplayed() {
        verifySection(labelOutputShowcase, headingOutputShowcase);
    }

    public void verifyTransformationsSectionDisplayed() {
        verifySection(labelTransformations, headingTransformations);
    }

    public void verifyHowItWorksSectionDisplayed() {
        verifySection(labelHowItWorks, headingHowItWorks);
    }

    public void verifyWhyHauseySectionDisplayed() {
        verifySection(labelWhyHausey, headingWhyHausey);
    }

    public void verifyBuiltForSectionDisplayed() {
        verifySection(labelBuiltFor, headingBuiltFor);
    }

    public void verifyWhatPeopleSaySectionDisplayed() {
        verifySection(labelWhatPeopleSay, headingWhatPeopleSay);
    }

    public void verifyForRealEstateAgentsSectionDisplayed() {
        verifySection(labelForRealEstateAgents, headingForRealEstateAgents);
    }

    public void verifyPricingSectionDisplayed() {
        verifySection(labelPricing, headingPricing);
    }

    public void verifyFaqSectionDisplayed() {
        verifySection(labelFaq, headingFaq);
    }

    public void verifyStartNowSectionDisplayed() {
        verifySection(labelStartNow, headingStartNow);
    }

    public void verifyInviteDesignerFriendsSectionDisplayed() {
        verifySection(labelInviteDesignerFriends, headingInviteDesignerFriends);
    }

    public void clickVideoPlayer() {
        LOGGER.info("[ACTION] Click MLS-Safe virtual staging video player");
        scrollToElement(videoPlayerControls);
        videoPlayerControls.click();
        LOGGER.info("[ACTION] Click MLS-Safe virtual staging video player completed");
    }

    public void scrollToWhoUsesHauseySection() {
        LOGGER.info("[ACTION] Scroll to Who uses Hausey section");
        labelWhoUsesHausey.scrollIntoView();
        labelWhoUsesHausey.shouldBeVisible();
        LOGGER.info("[ACTION] Scroll to Who uses Hausey section completed");
    }

    public void verifyWhoUsesHauseyLinksDisplayed() {
        LOGGER.info("[ACTION] Verify Who uses Hausey links displayed");
        scrollToWhoUsesHauseySection();
        linkContractorsDesignBuild.shouldBeVisible();
        linkDesignersHomeowners.shouldBeVisible();
        linkRealEstateAgents.shouldBeVisible();
        LOGGER.info("[ACTION] Verify Who uses Hausey links displayed completed");
    }

    public void clickContractorsDesignBuildLink() {
        LOGGER.info("[ACTION] Click Contractors & Design-Build link");
        scrollToWhoUsesHauseySection();
        linkContractorsDesignBuild.clickLink();
        LOGGER.info("[ACTION] Click Contractors & Design-Build link completed");
    }

    public void clickDesignersHomeownersLink() {
        LOGGER.info("[ACTION] Click Designers & Homeowners link");
        scrollToWhoUsesHauseySection();
        linkDesignersHomeowners.clickLink();
        LOGGER.info("[ACTION] Click Designers & Homeowners link completed");
    }

    public void clickRealEstateAgentsLink() {
        LOGGER.info("[ACTION] Click Real Estate Agents link");
        scrollToWhoUsesHauseySection();
        linkRealEstateAgents.clickLink();
        LOGGER.info("[ACTION] Click Real Estate Agents link completed");
    }

    public void clickTryItNowFreeButton() {
        LOGGER.info("[ACTION] Click Try it now — free button");
        buttonTryItNowFree.scrollIntoView();
        buttonTryItNowFree.clickButton();
        LOGGER.info("[ACTION] Click Try it now — free button completed");
    }

    public void clickTryItFreeButtonAtIndex(int index) {
        LOGGER.info("[ACTION] Click Try it free button at index: {}", index);
        Locator button = buttonTryItFree.nth(index);
        scrollToElement(button);
        button.click();
        LOGGER.info("[ACTION] Click Try it free button at index completed: {}", index);
    }

    public void clickSecondTryItFreeButton() {
        clickTryItFreeButtonAtIndex(1);
    }

    public void clickThirdTryItFreeButton() {
        clickTryItFreeButtonAtIndex(2);
    }

    public void clickSeeHowMlsSaferWorksButton() {
        LOGGER.info("[ACTION] Click See how MLS-safer works button");
        buttonSeeHowMlsSaferWorks.scrollIntoView();
        buttonSeeHowMlsSaferWorks.clickButton();
        LOGGER.info("[ACTION] Click See how MLS-safer works button completed");
    }

    public void clickSeePricingButton() {
        LOGGER.info("[ACTION] Click See pricing button");
        buttonSeePricing.scrollIntoView();
        buttonSeePricing.clickButton();
        LOGGER.info("[ACTION] Click See pricing button completed");
    }

    public void clickSignUpToStartInvitingLink() {
        LOGGER.info("[ACTION] Click Sign up to start inviting link");
        linkSignUpToStartInviting.scrollIntoView();
        linkSignUpToStartInviting.clickLink();
        LOGGER.info("[ACTION] Click Sign up to start inviting link completed");
    }

    public void verifySignUpPageLoaded() {
        LOGGER.info("[ACTION] Verify sign-up page loaded");
        verifyCurrentUrl(EnvironmentConfig.getApplicationUrl(UrlConstants.SIGN_UP_PAGE_PATH));
        LOGGER.info("[ACTION] Verify sign-up page loaded completed");
    }

    public void verifyRemodelersPageLoaded() {
        LOGGER.info("[ACTION] Verify remodelers page loaded");
        verifyCurrentUrl(EnvironmentConfig.getApplicationUrl(UrlConstants.REMODELERS_PAGE_PATH));
        LOGGER.info("[ACTION] Verify remodelers page loaded completed");
    }

    public void verifyAiInteriorDesignPageLoaded() {
        LOGGER.info("[ACTION] Verify AI interior design page loaded");
        verifyCurrentUrl(EnvironmentConfig.getApplicationUrl(UrlConstants.AI_INTERIOR_DESIGN_PAGE_PATH));
        LOGGER.info("[ACTION] Verify AI interior design page loaded completed");
    }

    public void verifyVirtualStagingPageLoaded() {
        LOGGER.info("[ACTION] Verify virtual staging page loaded");
        verifyCurrentUrl(EnvironmentConfig.getApplicationUrl(UrlConstants.VIRTUAL_STAGING_PAGE_PATH));
        LOGGER.info("[ACTION] Verify virtual staging page loaded completed");
    }

    public void verifyForRealtorsPageLoaded() {
        LOGGER.info("[ACTION] Verify for realtors page loaded");
        verifyCurrentUrl(EnvironmentConfig.getApplicationUrl(UrlConstants.FOR_REALTORS_PAGE_PATH));
        LOGGER.info("[ACTION] Verify for realtors page loaded completed");
    }

    public void verifyPricingMlsSafePageLoaded() {
        LOGGER.info("[ACTION] Verify pricing MLS-safe page loaded");
        verifyCurrentUrl(EnvironmentConfig.getApplicationUrl(UrlConstants.PRICING_MLS_SAFE_PAGE_PATH));
        LOGGER.info("[ACTION] Verify pricing MLS-safe page loaded completed");
    }

    private BaseElement heading(String name, String elementName) {
        return new BaseElement(
                page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(name)),
                elementName);
    }

    private void verifySection(BaseElement sectionLabel, BaseElement sectionHeading) {
        LOGGER.info("[ACTION] Verify home page section displayed");
        sectionLabel.scrollIntoView();
        sectionLabel.shouldBeVisible();
        sectionHeading.shouldBeVisible();
        LOGGER.info("[ACTION] Verify home page section displayed completed");
    }

    private void verifyCurrentUrl(String expectedUrl) {
        String currentUrl = getCurrentUrl();
        Assert.assertEquals(currentUrl, expectedUrl, "Unexpected page URL");
    }
}
