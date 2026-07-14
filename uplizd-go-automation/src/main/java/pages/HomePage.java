package pages;

import com.microsoft.playwright.Page;
import core.base.BasePage;
import core.config.EnvironmentConfig;
import core.constants.UrlConstants;
import core.elements.BaseElement;
import core.elements.Button;
import handlers.solutions.SolutionTemplateData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import pages.component.AuthPopupComponent;
import pages.component.HeaderComponent;

import java.util.ArrayList;
import java.util.List;

public class HomePage extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HomePage.class);

    private static final String CSS_HOME_MAIN_CONTENT = "main";

    private static final String XPATH_HOME_HERO_BADGE = "//*[normalize-space()='Unified AI Infrastructure Dedicated to Students']";
    private static final String XPATH_HOME_HERO_H1 = "//h1[contains(normalize-space(),'Claim 100% Free Pro-Pack')]";
    private static final String XPATH_HOME_HERO_GRADIENT_SPAN = "//span[contains(normalize-space(),'Learn & Innovate')]";
    private static final String XPATH_HOME_HERO_PARAGRAPH = "//p[contains(normalize-space(),'Build Production-Ready')]";
    private static final String XPATH_HOME_BUTTON_CONTINUE_GOOGLE = "//button[contains(normalize-space(),'Continue with Google')]";
    private static final String XPATH_HOME_BUTTON_CONTINUE_GITHUB = "//button[contains(normalize-space(),'Continue with GitHub')]";
    private static final String XPATH_HOME_BUTTON_ACTIVATE_ACCOUNT = "//button[contains(normalize-space(),'Activate Free Account')]";

    private static final String XPATH_HOME_ABOUT_BADGE = "//*[normalize-space()='The Power Behind Uplizd']";
    private static final String XPATH_HOME_ABOUT_H2 = "(//*[contains(normalize-space(),'Build Al Products') and contains(normalize-space(),'Establish Career')])[last()]";
    private static final String XPATH_HOME_ABOUT_QUOTE = "//p[contains(normalize-space(),'Legacy tools')]";
    private static final String XPATH_HOME_ABOUT_CARD_DRAGDROP = "//h3[contains(normalize-space(),'Visual Drag-and-Drop')]";
    private static final String XPATH_HOME_ABOUT_CARD_TEMPLATES = "//h3[contains(normalize-space(),'3,000+ Templates')]";
    private static final String XPATH_HOME_ABOUT_CARD_DEPLOY = "//h3[contains(normalize-space(),'Instant Deploy')]";

    private static final String XPATH_HOME_CREDITS_HEADING = "//span[contains(normalize-space(),'Comprehensive & Powerful')]";
    private static final String XPATH_HOME_CREDITS_PERK_EXECUTIONS = "//strong[contains(normalize-space(),'5,000 Executions')]";
    private static final String XPATH_HOME_CREDITS_PERK_LLM_MESSAGES = "//strong[contains(normalize-space(),'2,000 LLM Messages')]";
    private static final String XPATH_HOME_CREDITS_PERK_VERSION_CONTROL = "//strong[contains(normalize-space(),'Version Control')]";
    private static final String XPATH_HOME_CREDITS_PROPACK_TITLE = "//h4[contains(normalize-space(),'Pro-Pack Info')]";
    private static final String XPATH_HOME_BUTTON_VERIFY = "//button[contains(normalize-space(),'Verify to get now')]";

    private static final String XPATH_HOME_STUDENTS_BADGE = "//*[normalize-space()='Built For Students']";
    private static final String XPATH_HOME_STUDENTS_H2 = "//h2[contains(normalize-space(),'Why Students Take Uplizd GO')]";
    private static final String XPATH_HOME_STUDENTS_AGENT_STUDY_PLANNER = "//h3[contains(normalize-space(),'Study Planner Agent')]";
    private static final String XPATH_HOME_STUDENTS_AGENT_RESEARCH_ASSISTANT = "//h3[contains(normalize-space(),'Research Assistant')]";
    private static final String XPATH_HOME_STUDENTS_AGENT_RESUME_OPTIMIZER = "//h3[contains(normalize-space(),'Resume Optimizer')]";
    private static final String XPATH_HOME_STUDENTS_PILLAR_CAREER = "(//*[normalize-space()='Career-Focused'])[1]";
    private static final String XPATH_HOME_STUDENTS_PILLAR_PRODUCTIVITY = "(//*[normalize-space()='Productivity-Focused'])[1]";
    private static final String XPATH_HOME_STUDENTS_PILLAR_EDUCATIONAL = "(//*[normalize-space()='Educational'])[1]";

    private static final String XPATH_HOME_WHO_BADGE = "//*[normalize-space()='Who is it for?']";
    private static final String XPATH_HOME_WHO_H2 = "//h2[contains(normalize-space(),'Not Just A Tool')]";
    private static final String XPATH_HOME_WHO_CARD_IT = "//h3[contains(normalize-space(),'IT & Engineering Students')]";
    private static final String XPATH_HOME_WHO_CARD_STARTUPS = "//h3[contains(normalize-space(),'Startups')]";
    private static final String XPATH_HOME_WHO_CARD_CAREER = "//h3[contains(normalize-space(),'Career Readiness')]";
    private static final String XPATH_HOME_WHO_DISCORD_BOX = "//*[normalize-space()='Join the Dev Community']";
    private static final String XPATH_HOME_LINK_JOIN_DISCORD = "//a[contains(normalize-space(),'Join Discord')]";

    private static final String XPATH_HOME_WHY_BADGE = "//*[normalize-space()='Why Choose Uplizd GO?']";
    private static final String XPATH_HOME_WHY_H2 = "//h2[contains(normalize-space(),'Simplify Every Digital Project')]";
    private static final String XPATH_HOME_WHY_CARD_LAUNCH = "//h3[contains(normalize-space(),'Lightning-fast Launch')]";
    private static final String XPATH_HOME_WHY_CARD_FREE = "//h3[contains(normalize-space(),'FREE')]";
    private static final String XPATH_HOME_WHY_CARD_KNOWLEDGE = "//h3[contains(normalize-space(),'Outstanding Knowledge')]";
    private static final String XPATH_HOME_WHY_CARD_ARCHITECTURE = "//h3[contains(normalize-space(),'Build Multi-tier AI Architecture')]";

    private static final String XPATH_HOME_AGENTS_BADGE = "//*[@id='marketplace']//*[normalize-space()='AI Agents']";
    private static final String XPATH_HOME_AGENTS_H2 = "//h2[contains(normalize-space(),'Explore the')]";
    private static final String XPATH_HOME_AGENTS_CARD_REGULATORY = "//h3[contains(normalize-space(),'Regulatory Compliance Monitor')]";
    private static final String XPATH_HOME_AGENTS_CARD_CLIENT_INTAKE = "//h3[contains(normalize-space(),'Client Intake Document Agent')]";
    private static final String XPATH_HOME_LINK_EXPLORE_AGENTS = "(//a[contains(normalize-space(),'Explore on Uplizd')])[1]";

    private static final String XPATH_HOME_TEMPLATES_BADGE = "(//*[normalize-space()='Templates'])[last()]";
    private static final String XPATH_HOME_TEMPLATES_H2 = "//h2[contains(normalize-space(),'Only available on Uplizd')]";
    private static final String XPATH_HOME_TEMPLATES_CARD_PRESENTATION = "//h3[contains(normalize-space(),'Presentation Package Optimizer')]";
    private static final String XPATH_HOME_TEMPLATES_CARD_COURSE = "//h3[contains(normalize-space(),'Course Completion Manager')]";
    private static final String XPATH_HOME_TEMPLATES_SECTION =
            "//h2[contains(normalize-space(),'Only available on Uplizd')]/ancestor::section[1]";
    private static final String XPATH_HOME_TEMPLATES_LINK_EXPLORE =
            XPATH_HOME_TEMPLATES_SECTION + "//a[contains(normalize-space(),'Explore on Uplizd') and not(.//h3)]";
    private static final String XPATH_HOME_SOLUTION_TEMPLATE_CARDS =
            XPATH_HOME_TEMPLATES_SECTION + "//a[contains(@href,'/solutions/') and .//h3 and .//p]";

    private final BaseElement labelHomeMainContent;
    private final HeaderComponent headerComponent;
    private final AuthPopupComponent authPopupComponent;
    private final BaseElement labelHomeHeroBadge;
    private final BaseElement labelHomeHeroHeading;
    private final BaseElement labelHomeHeroGradientSpan;
    private final BaseElement labelHomeHeroParagraph;
    private final Button buttonHomeContinueGoogle;
    private final Button buttonHomeContinueGithub;
    private final Button buttonHomeActivateAccount;
    private final BaseElement labelHomeAboutBadge;
    private final BaseElement labelHomeAboutHeading;
    private final BaseElement labelHomeAboutQuote;
    private final BaseElement labelHomeAboutCardDragDrop;
    private final BaseElement labelHomeAboutCardTemplates;
    private final BaseElement labelHomeAboutCardDeploy;
    private final BaseElement labelHomeCreditsHeading;
    private final BaseElement labelHomeCreditsPerkExecutions;
    private final BaseElement labelHomeCreditsPerkLlmMessages;
    private final BaseElement labelHomeCreditsPerkVersionControl;
    private final BaseElement labelHomeCreditsProPackTitle;
    private final Button buttonHomeVerify;
    private final BaseElement labelHomeStudentsBadge;
    private final BaseElement labelHomeStudentsHeading;
    private final BaseElement labelHomeStudentsAgentStudyPlanner;
    private final BaseElement labelHomeStudentsAgentResearchAssistant;
    private final BaseElement labelHomeStudentsAgentResumeOptimizer;
    private final BaseElement labelHomeStudentsPillarCareer;
    private final BaseElement labelHomeStudentsPillarProductivity;
    private final BaseElement labelHomeStudentsPillarEducational;
    private final BaseElement labelHomeWhoBadge;
    private final BaseElement labelHomeWhoHeading;
    private final BaseElement labelHomeWhoCardIt;
    private final BaseElement labelHomeWhoCardStartups;
    private final BaseElement labelHomeWhoCardCareer;
    private final BaseElement labelHomeWhoDiscordBox;
    private final BaseElement linkHomeJoinDiscord;
    private final BaseElement labelHomeWhyBadge;
    private final BaseElement labelHomeWhyHeading;
    private final BaseElement labelHomeWhyCardLaunch;
    private final BaseElement labelHomeWhyCardFree;
    private final BaseElement labelHomeWhyCardKnowledge;
    private final BaseElement labelHomeWhyCardArchitecture;
    private final BaseElement labelHomeAgentsBadge;
    private final BaseElement labelHomeAgentsHeading;
    private final BaseElement labelHomeAgentsCardRegulatory;
    private final BaseElement labelHomeAgentsCardClientIntake;
    private final BaseElement linkHomeExploreAgents;
    private final BaseElement labelHomeTemplatesBadge;
    private final BaseElement labelHomeTemplatesHeading;
    private final BaseElement labelHomeTemplatesCardPresentation;
    private final BaseElement labelHomeTemplatesCardCourse;
    private final BaseElement linkHomeTemplatesExplore;

    public HomePage(Page page) {
        super(page);
        this.labelHomeMainContent = new BaseElement(page.locator(CSS_HOME_MAIN_CONTENT), "lbl_Home_MainContent");
        this.headerComponent = new HeaderComponent(page);
        this.authPopupComponent = new AuthPopupComponent(page);
        this.labelHomeHeroBadge = new BaseElement(page.locator(XPATH_HOME_HERO_BADGE), "lbl_Home_HeroBadge");
        this.labelHomeHeroHeading = new BaseElement(page.locator(XPATH_HOME_HERO_H1), "lbl_Home_HeroHeading");
        this.labelHomeHeroGradientSpan = new BaseElement(page.locator(XPATH_HOME_HERO_GRADIENT_SPAN), "lbl_Home_HeroGradientSpan");
        this.labelHomeHeroParagraph = new BaseElement(page.locator(XPATH_HOME_HERO_PARAGRAPH), "lbl_Home_HeroParagraph");
        this.buttonHomeContinueGoogle = new Button(page.locator(XPATH_HOME_BUTTON_CONTINUE_GOOGLE), "btn_Home_ContinueGoogle");
        this.buttonHomeContinueGithub = new Button(page.locator(XPATH_HOME_BUTTON_CONTINUE_GITHUB), "btn_Home_ContinueGithub");
        this.buttonHomeActivateAccount = new Button(page.locator(XPATH_HOME_BUTTON_ACTIVATE_ACCOUNT), "btn_Home_ActivateAccount");
        this.labelHomeAboutBadge = new BaseElement(page.locator(XPATH_HOME_ABOUT_BADGE), "lbl_Home_AboutBadge");
        this.labelHomeAboutHeading = new BaseElement(page.locator(XPATH_HOME_ABOUT_H2), "lbl_Home_AboutHeading");
        this.labelHomeAboutQuote = new BaseElement(page.locator(XPATH_HOME_ABOUT_QUOTE), "lbl_Home_AboutQuote");
        this.labelHomeAboutCardDragDrop = new BaseElement(page.locator(XPATH_HOME_ABOUT_CARD_DRAGDROP), "lbl_Home_AboutCardDragDrop");
        this.labelHomeAboutCardTemplates = new BaseElement(page.locator(XPATH_HOME_ABOUT_CARD_TEMPLATES), "lbl_Home_AboutCardTemplates");
        this.labelHomeAboutCardDeploy = new BaseElement(page.locator(XPATH_HOME_ABOUT_CARD_DEPLOY), "lbl_Home_AboutCardDeploy");
        this.labelHomeCreditsHeading = new BaseElement(page.locator(XPATH_HOME_CREDITS_HEADING), "lbl_Home_CreditsHeading");
        this.labelHomeCreditsPerkExecutions = new BaseElement(page.locator(XPATH_HOME_CREDITS_PERK_EXECUTIONS), "lbl_Home_CreditsPerkExecutions");
        this.labelHomeCreditsPerkLlmMessages = new BaseElement(page.locator(XPATH_HOME_CREDITS_PERK_LLM_MESSAGES), "lbl_Home_CreditsPerkLlmMessages");
        this.labelHomeCreditsPerkVersionControl = new BaseElement(page.locator(XPATH_HOME_CREDITS_PERK_VERSION_CONTROL), "lbl_Home_CreditsPerkVersionControl");
        this.labelHomeCreditsProPackTitle = new BaseElement(page.locator(XPATH_HOME_CREDITS_PROPACK_TITLE), "lbl_Home_CreditsProPackTitle");
        this.buttonHomeVerify = new Button(page.locator(XPATH_HOME_BUTTON_VERIFY), "btn_Home_VerifyToGetNow");
        this.labelHomeStudentsBadge = new BaseElement(page.locator(XPATH_HOME_STUDENTS_BADGE), "lbl_Home_StudentsBadge");
        this.labelHomeStudentsHeading = new BaseElement(page.locator(XPATH_HOME_STUDENTS_H2), "lbl_Home_StudentsHeading");
        this.labelHomeStudentsAgentStudyPlanner = new BaseElement(page.locator(XPATH_HOME_STUDENTS_AGENT_STUDY_PLANNER), "lbl_Home_StudentsAgentStudyPlanner");
        this.labelHomeStudentsAgentResearchAssistant = new BaseElement(page.locator(XPATH_HOME_STUDENTS_AGENT_RESEARCH_ASSISTANT), "lbl_Home_StudentsAgentResearchAssistant");
        this.labelHomeStudentsAgentResumeOptimizer = new BaseElement(page.locator(XPATH_HOME_STUDENTS_AGENT_RESUME_OPTIMIZER), "lbl_Home_StudentsAgentResumeOptimizer");
        this.labelHomeStudentsPillarCareer = new BaseElement(page.locator(XPATH_HOME_STUDENTS_PILLAR_CAREER), "lbl_Home_StudentsPillarCareer");
        this.labelHomeStudentsPillarProductivity = new BaseElement(page.locator(XPATH_HOME_STUDENTS_PILLAR_PRODUCTIVITY), "lbl_Home_StudentsPillarProductivity");
        this.labelHomeStudentsPillarEducational = new BaseElement(page.locator(XPATH_HOME_STUDENTS_PILLAR_EDUCATIONAL), "lbl_Home_StudentsPillarEducational");
        this.labelHomeWhoBadge = new BaseElement(page.locator(XPATH_HOME_WHO_BADGE), "lbl_Home_WhoBadge");
        this.labelHomeWhoHeading = new BaseElement(page.locator(XPATH_HOME_WHO_H2), "lbl_Home_WhoHeading");
        this.labelHomeWhoCardIt = new BaseElement(page.locator(XPATH_HOME_WHO_CARD_IT), "lbl_Home_WhoCardIt");
        this.labelHomeWhoCardStartups = new BaseElement(page.locator(XPATH_HOME_WHO_CARD_STARTUPS), "lbl_Home_WhoCardStartups");
        this.labelHomeWhoCardCareer = new BaseElement(page.locator(XPATH_HOME_WHO_CARD_CAREER), "lbl_Home_WhoCardCareer");
        this.labelHomeWhoDiscordBox = new BaseElement(page.locator(XPATH_HOME_WHO_DISCORD_BOX), "lbl_Home_WhoDiscordBox");
        this.linkHomeJoinDiscord = new BaseElement(page.locator(XPATH_HOME_LINK_JOIN_DISCORD), "link_Home_JoinDiscord");
        this.labelHomeWhyBadge = new BaseElement(page.locator(XPATH_HOME_WHY_BADGE), "lbl_Home_WhyBadge");
        this.labelHomeWhyHeading = new BaseElement(page.locator(XPATH_HOME_WHY_H2), "lbl_Home_WhyHeading");
        this.labelHomeWhyCardLaunch = new BaseElement(page.locator(XPATH_HOME_WHY_CARD_LAUNCH), "lbl_Home_WhyCardLaunch");
        this.labelHomeWhyCardFree = new BaseElement(page.locator(XPATH_HOME_WHY_CARD_FREE), "lbl_Home_WhyCardFree");
        this.labelHomeWhyCardKnowledge = new BaseElement(page.locator(XPATH_HOME_WHY_CARD_KNOWLEDGE), "lbl_Home_WhyCardKnowledge");
        this.labelHomeWhyCardArchitecture = new BaseElement(page.locator(XPATH_HOME_WHY_CARD_ARCHITECTURE), "lbl_Home_WhyCardArchitecture");
        this.labelHomeAgentsBadge = new BaseElement(page.locator(XPATH_HOME_AGENTS_BADGE), "lbl_Home_AgentsBadge");
        this.labelHomeAgentsHeading = new BaseElement(page.locator(XPATH_HOME_AGENTS_H2), "lbl_Home_AgentsHeading");
        this.labelHomeAgentsCardRegulatory = new BaseElement(page.locator(XPATH_HOME_AGENTS_CARD_REGULATORY), "lbl_Home_AgentsCardRegulatory");
        this.labelHomeAgentsCardClientIntake = new BaseElement(page.locator(XPATH_HOME_AGENTS_CARD_CLIENT_INTAKE), "lbl_Home_AgentsCardClientIntake");
        this.linkHomeExploreAgents = new BaseElement(page.locator(XPATH_HOME_LINK_EXPLORE_AGENTS), "link_Home_ExploreAgents");
        this.labelHomeTemplatesBadge = new BaseElement(page.locator(XPATH_HOME_TEMPLATES_BADGE), "lbl_Home_TemplatesBadge");
        this.labelHomeTemplatesHeading = new BaseElement(page.locator(XPATH_HOME_TEMPLATES_H2), "lbl_Home_TemplatesHeading");
        this.labelHomeTemplatesCardPresentation = new BaseElement(page.locator(XPATH_HOME_TEMPLATES_CARD_PRESENTATION), "lbl_Home_TemplatesCardPresentation");
        this.labelHomeTemplatesCardCourse = new BaseElement(page.locator(XPATH_HOME_TEMPLATES_CARD_COURSE), "lbl_Home_TemplatesCardCourse");
        this.linkHomeTemplatesExplore = new BaseElement(page.locator(XPATH_HOME_TEMPLATES_LINK_EXPLORE), "link_Home_TemplatesExplore");
    }

    public void openHomePage() {
        String baseUrl = EnvironmentConfig.getBaseUrl();
        LOGGER.info("[ACTION] Open home page with URL: {}", baseUrl);
        navigateTo(baseUrl);
        LOGGER.info("[ACTION] Open home page completed");
    }

    public void verifyHomePageLoaded() {
        LOGGER.info("[ACTION] Verify home page loaded");
        verifyElementDisplayed(labelHomeMainContent);
        String expectedOrigin = EnvironmentConfig.getBaseOrigin();
        Assert.assertTrue(
                getCurrentUrl().contains(expectedOrigin),
                "Home page URL should contain " + expectedOrigin + ". Actual URL: " + getCurrentUrl());
        waitForPageLoaded();
        LOGGER.info("[ACTION] Verify home page loaded completed");
    }

    public void clickLanguageSwitcher() {
        LOGGER.info("[ACTION] Click language switcher button");
        headerComponent.clickLanguageSwitcher();
        waitForPageLoaded();
        page.waitForTimeout(500);
        if (getCurrentUrl().contains("/en")) {
            LOGGER.info("[ACTION] Language content switched but URL is still English route, navigate to Vietnamese route");
            navigateTo(EnvironmentConfig.getApplicationUrl(UrlConstants.VI_HOME_PAGE_PATH));
        }
        LOGGER.info("[ACTION] Click language switcher button completed");
    }

    public void verifyCurrentUrlContains(String urlPart) {
        LOGGER.info("[ACTION] Verify current URL contains: {}", urlPart);
        String currentUrl = getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains(urlPart),
                "Current URL should contain: " + urlPart + ". Actual URL: " + currentUrl
        );
        LOGGER.info("[ACTION] Verify current URL contains completed");
    }

    public void verifyHeroSectionDisplayed() {
        LOGGER.info("[ACTION] Verify hero section displayed");
        verifyElementDisplayed(labelHomeHeroBadge);
        verifyElementDisplayed(labelHomeHeroHeading);
        verifyElementDisplayed(labelHomeHeroGradientSpan);
        verifyElementDisplayed(labelHomeHeroParagraph);
        LOGGER.info("[ACTION] Verify hero section displayed completed");
    }

    public void verifyHeroButtonsDisplayed() {
        LOGGER.info("[ACTION] Verify hero buttons displayed");
        verifyElementDisplayed(buttonHomeContinueGoogle);
        verifyElementDisplayed(buttonHomeContinueGithub);
        verifyElementDisplayed(buttonHomeActivateAccount);
        LOGGER.info("[ACTION] Verify hero buttons displayed completed");
    }

    public void clickActivateFreeAccount() {
        LOGGER.info("[ACTION] Click Activate Free Account button");
        clickButton(buttonHomeActivateAccount);
        LOGGER.info("[ACTION] Click Activate Free Account button completed");
    }

    public void clickContinueWithGoogle() {
        LOGGER.info("[ACTION] Click Continue with Google button");
        clickButton(buttonHomeContinueGoogle);
        LOGGER.info("[ACTION] Click Continue with Google button completed");
    }

    public void clickContinueWithGithub() {
        LOGGER.info("[ACTION] Click Continue with GitHub button");
        clickButton(buttonHomeContinueGithub);
        LOGGER.info("[ACTION] Click Continue with GitHub button completed");
    }

    public void verifyActivatePopupDisplayed() {
        LOGGER.info("[ACTION] Verify Activate Free Account popup displayed");
        authPopupComponent.verifyAuthPopupDisplayed();
        LOGGER.info("[ACTION] Verify Activate Free Account popup displayed completed");
    }

    public void verifyActivatePopupFormDisplayed() {
        LOGGER.info("[ACTION] Verify Activate Free Account popup form displayed");
        authPopupComponent.verifyAuthPopupFormDisplayed();
        LOGGER.info("[ACTION] Verify Activate Free Account popup form displayed completed");
    }

    public void closeActivatePopup() {
        LOGGER.info("[ACTION] Close Activate Free Account popup");
        authPopupComponent.clickClose();
        LOGGER.info("[ACTION] Close Activate Free Account popup completed");
    }

    public void verifyVerifyPopupDisplayed() {
        LOGGER.info("[ACTION] Verify Verify to get now popup displayed");
        authPopupComponent.verifyAuthPopupDisplayed();
        LOGGER.info("[ACTION] Verify Verify to get now popup displayed completed");
    }

    public void verifyVerifyPopupFormDisplayed() {
        LOGGER.info("[ACTION] Verify Verify to get now popup form displayed");
        authPopupComponent.verifyAuthPopupFormDisplayed();
        LOGGER.info("[ACTION] Verify Verify to get now popup form displayed completed");
    }

    public void closeVerifyPopup() {
        LOGGER.info("[ACTION] Close Verify to get now popup");
        authPopupComponent.clickClose();
        LOGGER.info("[ACTION] Close Verify to get now popup completed");
    }

    public void verifyAboutSectionDisplayed() {
        LOGGER.info("[ACTION] Verify about section displayed");
        verifyElementDisplayed(labelHomeAboutBadge);
        verifyElementDisplayed(labelHomeAboutHeading);
        verifyElementDisplayed(labelHomeAboutQuote);
        verifyElementDisplayed(labelHomeAboutCardDragDrop);
        verifyElementDisplayed(labelHomeAboutCardTemplates);
        verifyElementDisplayed(labelHomeAboutCardDeploy);
        LOGGER.info("[ACTION] Verify about section displayed completed");
    }

    public void verifyCreditsSectionDisplayed() {
        LOGGER.info("[ACTION] Verify monthly credits section displayed");
        verifyElementDisplayed(labelHomeCreditsHeading);
        verifyElementDisplayed(labelHomeCreditsPerkExecutions);
        verifyElementDisplayed(labelHomeCreditsPerkLlmMessages);
        verifyElementDisplayed(labelHomeCreditsPerkVersionControl);
        verifyElementDisplayed(labelHomeCreditsProPackTitle);
        verifyElementDisplayed(buttonHomeVerify);
        LOGGER.info("[ACTION] Verify monthly credits section displayed completed");
    }

    public void clickVerifyToGetNow() {
        LOGGER.info("[ACTION] Click Verify to get now button");
        clickButton(buttonHomeVerify);
        LOGGER.info("[ACTION] Click Verify to get now button completed");
    }

    public void verifyWhyStudentsSectionDisplayed() {
        LOGGER.info("[ACTION] Verify why students section displayed");
        verifyElementDisplayed(labelHomeStudentsBadge);
        verifyElementDisplayed(labelHomeStudentsHeading);
        verifyElementDisplayed(labelHomeStudentsAgentStudyPlanner);
        verifyElementDisplayed(labelHomeStudentsAgentResearchAssistant);
        verifyElementDisplayed(labelHomeStudentsAgentResumeOptimizer);
        verifyElementDisplayed(labelHomeStudentsPillarCareer);
        verifyElementDisplayed(labelHomeStudentsPillarProductivity);
        verifyElementDisplayed(labelHomeStudentsPillarEducational);
        LOGGER.info("[ACTION] Verify why students section displayed completed");
    }

    public void verifyWhoIsItForSectionDisplayed() {
        LOGGER.info("[ACTION] Verify who is it for section displayed");
        verifyElementDisplayed(labelHomeWhoBadge);
        verifyElementDisplayed(labelHomeWhoHeading);
        verifyElementDisplayed(labelHomeWhoCardIt);
        verifyElementDisplayed(labelHomeWhoCardStartups);
        verifyElementDisplayed(labelHomeWhoCardCareer);
        verifyElementDisplayed(labelHomeWhoDiscordBox);
        verifyElementDisplayed(linkHomeJoinDiscord);
        LOGGER.info("[ACTION] Verify who is it for section displayed completed");
    }

    public void clickJoinDiscord() {
        LOGGER.info("[ACTION] Click Join Discord link");
        clickElement(linkHomeJoinDiscord);
        LOGGER.info("[ACTION] Click Join Discord link completed");
    }

    public void verifyWhyChooseSectionDisplayed() {
        LOGGER.info("[ACTION] Verify why choose Uplizd GO section displayed");
        verifyElementDisplayed(labelHomeWhyBadge);
        verifyElementDisplayed(labelHomeWhyHeading);
        verifyElementDisplayed(labelHomeWhyCardLaunch);
        verifyElementDisplayed(labelHomeWhyCardFree);
        verifyElementDisplayed(labelHomeWhyCardKnowledge);
        verifyElementDisplayed(labelHomeWhyCardArchitecture);
        LOGGER.info("[ACTION] Verify why choose Uplizd GO section displayed completed");
    }

    public void verifyAgentsSectionDisplayed() {
        LOGGER.info("[ACTION] Verify AI agents section displayed");
        verifyElementDisplayed(labelHomeAgentsBadge);
        verifyElementDisplayed(labelHomeAgentsHeading);
        verifyElementDisplayed(labelHomeAgentsCardRegulatory);
        verifyElementDisplayed(labelHomeAgentsCardClientIntake);
        verifyElementDisplayed(linkHomeExploreAgents);
        LOGGER.info("[ACTION] Verify AI agents section displayed completed");
    }

    public void clickExploreOnUplizd() {
        LOGGER.info("[ACTION] Click Explore on Uplizd link from AI Agents section");
        clickElement(linkHomeExploreAgents);
        LOGGER.info("[ACTION] Click Explore on Uplizd link from AI Agents section completed");
    }

    public void verifyTemplatesSectionDisplayed() {
        LOGGER.info("[ACTION] Verify templates section displayed");
        verifyElementDisplayed(labelHomeTemplatesBadge);
        verifyElementDisplayed(labelHomeTemplatesHeading);
        verifyElementDisplayed(labelHomeTemplatesCardPresentation);
        verifyElementDisplayed(labelHomeTemplatesCardCourse);
        verifyElementDisplayed(linkHomeTemplatesExplore);
        LOGGER.info("[ACTION] Verify templates section displayed completed");
    }

    public void clickExploreOnUplizdHrefFromTemplates() {
        LOGGER.info("[ACTION] Click Explore on Uplizd link from Templates section");
        clickElement(linkHomeTemplatesExplore);
        LOGGER.info("[ACTION] Click Explore on Uplizd link from Templates section completed");
    }

    public List<SolutionTemplateData> getDisplayedSolutionTemplates() {
        LOGGER.info("[ACTION] Get displayed solution templates from GO templates section");
        verifyTemplatesSectionDisplayed();

        int templateCount = page.locator(XPATH_HOME_SOLUTION_TEMPLATE_CARDS).count();
        Assert.assertTrue(
                templateCount > 0,
                "GO templates section should display at least one solution template.");

        List<SolutionTemplateData> templates = new ArrayList<>();
        for (int index = 0; index < templateCount; index++) {
            var templateCard = page.locator(XPATH_HOME_SOLUTION_TEMPLATE_CARDS).nth(index);
            String title = normalizeText(templateCard.locator("xpath=.//h3").textContent());
            String description = normalizeText(templateCard.locator("xpath=.//p").textContent());
            String href = templateCard.getAttribute("href");
            templates.add(new SolutionTemplateData(title, description, href));
            LOGGER.info("[ACTION] Captured GO solution template: {} - {}", title, href);
        }

        LOGGER.info("[ACTION] Get displayed solution templates completed with count: {}", templates.size());
        return templates;
    }

    public void clickSolutionTemplate(SolutionTemplateData templateData) {
        LOGGER.info("[ACTION] Click GO solution template: {}", templateData.title());
        page.locator(XPATH_HOME_SOLUTION_TEMPLATE_CARDS + "[@href='" + templateData.href() + "']").click();
        LOGGER.info("[ACTION] Click GO solution template completed");
    }

    protected void verifyElementDisplayed(BaseElement element) {
        element.scrollIntoView();
        element.shouldBeVisible();
    }

    protected void clickButton(Button button) {
        button.scrollIntoView();
        button.clickButton();
    }

    protected void clickElement(BaseElement element) {
        element.scrollIntoView();
        element.click();
    }

    private String normalizeText(String value) {
        return value == null ? "" : value.replaceAll("\\s+", " ").trim();
    }
}
