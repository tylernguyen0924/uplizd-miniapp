package pages;

import com.microsoft.playwright.Page;
import core.elements.BaseElement;
import core.elements.Button;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.component.AuthPopupComponent;

public class HomePage_VI extends HomePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HomePage_VI.class);

    private static final String XPATH_VI_HERO_BADGE = "//*[normalize-space()='Hạ tầng AI hợp nhất dành riêng cho sinh viên']";
    private static final String XPATH_VI_HERO_H1 = "//h1[contains(normalize-space(),'Nhận ngay Gói Pro-Pack Miễn phí 100%')]";
    private static final String XPATH_VI_HERO_GRADIENT_SPAN = "//span[contains(normalize-space(),'Học tập & Sáng tạo')]";
    private static final String XPATH_VI_HERO_PARAGRAPH = "//p[contains(normalize-space(),'Xây dựng AI chuyên nghiệp')]";
    private static final String XPATH_VI_BUTTON_CONTINUE_GOOGLE = "//button[contains(normalize-space(),'Đăng ký với Google')]";
    private static final String XPATH_VI_BUTTON_CONTINUE_GITHUB = "//button[contains(normalize-space(),'Đăng ký với GitHub')]";
    private static final String XPATH_VI_BUTTON_ACTIVATE_ACCOUNT = "//button[contains(normalize-space(),'Kích Hoạt Tài Khoản Miễn Phí')]";

    private static final String XPATH_VI_ABOUT_BADGE = "//*[normalize-space()='Sức mạnh đằng sau Uplizd']";
    private static final String XPATH_VI_ABOUT_H2 = "//h2[contains(normalize-space(),'Xây dựng sản phẩm AI và tạo dựng sự nghiệp')]";
    private static final String XPATH_VI_ABOUT_QUOTE = "(//*[@id='about']//*[contains(normalize-space(),'Các công cụ lỗi thời')])[last()]";
    private static final String XPATH_VI_ABOUT_CARD_DRAGDROP = "//h3[contains(normalize-space(),'Kéo thả trực quan')]";
    private static final String XPATH_VI_ABOUT_CARD_TEMPLATES = "//h3[contains(normalize-space(),'Kho hơn 3,000 mẫu')]";
    private static final String XPATH_VI_ABOUT_CARD_DEPLOY = "//h3[contains(normalize-space(),'Deploy tức thì')]";

    private static final String XPATH_VI_CREDITS_HEADING = "//span[contains(normalize-space(),'Toàn diện & Mạnh mẽ')]";
    private static final String XPATH_VI_CREDITS_PERK_EXECUTIONS = "//strong[contains(normalize-space(),'5,000 Lượt chạy')]";
    private static final String XPATH_VI_CREDITS_PERK_LLM_MESSAGES = "//strong[contains(normalize-space(),'2.000 Tin nhắn LLM')]";
    private static final String XPATH_VI_CREDITS_PERK_VERSION_CONTROL = "//strong[contains(normalize-space(),'Quản lý Phiên bản')]";
    private static final String XPATH_VI_CREDITS_PROPACK_TITLE = "//h4[contains(normalize-space(),'Thông tin Pro-Pack')]";
    private static final String XPATH_VI_BUTTON_VERIFY = "//button[contains(normalize-space(),'Xác thực để nhận ngay')]";

    private static final String XPATH_VI_STUDENTS_BADGE = "//*[normalize-space()='Dành cho sinh viên']";
    private static final String XPATH_VI_STUDENTS_H2 = "//h2[contains(normalize-space(),'Tại sao sinh viên chọn Uplizd GO')]";
    private static final String XPATH_VI_STUDENTS_AGENT_STUDY_PLANNER = "//h3[contains(normalize-space(),'AI Lập Kế Hoạch Học Tập')]";
    private static final String XPATH_VI_STUDENTS_AGENT_RESEARCH_ASSISTANT = "//h3[contains(normalize-space(),'Trợ Lý Nghiên Cứu')]";
    private static final String XPATH_VI_STUDENTS_AGENT_RESUME_OPTIMIZER = "//h3[contains(normalize-space(),'Tối Ưu Hóa CV')]";
    private static final String XPATH_VI_STUDENTS_PILLAR_CAREER = "(//*[normalize-space()='Định Hướng Sự Nghiệp'])[1]";
    private static final String XPATH_VI_STUDENTS_PILLAR_PRODUCTIVITY = "(//*[normalize-space()='Tập Trung Hiệu Suất'])[1]";
    private static final String XPATH_VI_STUDENTS_PILLAR_EDUCATIONAL = "(//*[normalize-space()='Giáo Dục & Kỹ Năng'])[1]";

    private static final String XPATH_VI_WHO_BADGE = "//*[@id='audience']//*[normalize-space()='Dành cho ai']";
    private static final String XPATH_VI_WHO_H2 = "//h2[contains(normalize-space(),'Không Chỉ Là Công Cụ')]";
    private static final String XPATH_VI_WHO_CARD_IT = "//h3[contains(normalize-space(),'Sinh viên IT & Kỹ thuật')]";
    private static final String XPATH_VI_WHO_CARD_STARTUPS = "//h3[contains(normalize-space(),'Khởi nghiệp')]";
    private static final String XPATH_VI_WHO_CARD_CAREER = "//h3[contains(normalize-space(),'Sẵn sàng cho sự nghiệp')]";
    private static final String XPATH_VI_WHO_DISCORD_BOX = "//*[@id='community']//h2[contains(normalize-space(),'Cộng Đồng Dev')]";
    private static final String XPATH_VI_LINK_JOIN_DISCORD = "//a[contains(normalize-space(),'Tham gia Discord')]";

    private static final String XPATH_VI_WHY_BADGE = "//*[normalize-space()='Tại sao chọn Uplizd GO?']";
    private static final String XPATH_VI_WHY_H2 = "//h2[contains(normalize-space(),'Đơn Giản Hóa Mọi Đồ Án Kỹ Thuật Số')]";
    private static final String XPATH_VI_WHY_CARD_LAUNCH = "//h3[contains(normalize-space(),'Ra mắt thần tốc')]";
    private static final String XPATH_VI_WHY_CARD_FREE = "//h3[contains(normalize-space(),'MIỄN PHÍ')]";
    private static final String XPATH_VI_WHY_CARD_KNOWLEDGE = "//h3[contains(normalize-space(),'Kiến thức vượt bậc')]";
    private static final String XPATH_VI_WHY_CARD_ARCHITECTURE = "//h3[contains(normalize-space(),'Xây dựng kiến trúc AI đa tầng')]";

    private static final String XPATH_VI_AGENTS_BADGE = "//*[@id='marketplace']//*[normalize-space()='AI Agents']";
    private static final String XPATH_VI_AGENTS_H2 = "//h2[contains(normalize-space(),'Khám Phá Thư Viện')]";
    private static final String XPATH_VI_AGENTS_CARD_REGULATORY = "//h3[contains(normalize-space(),'Giám sát Tuân thủ Quy định')]";
    private static final String XPATH_VI_AGENTS_CARD_CLIENT_INTAKE = "//h3[contains(normalize-space(),'Tác tử Xử lý Tài liệu Khách hàng')]";
    private static final String XPATH_VI_LINK_EXPLORE_AGENTS = "(//a[contains(normalize-space(),'Khám phá trên Uplizd')])[1]";

    private static final String XPATH_VI_TEMPLATES_BADGE = "(//*[normalize-space()='Mẫu'])[last()]";
    private static final String XPATH_VI_TEMPLATES_H2 = "//h2[contains(normalize-space(),'Độc quyền trên Uplizd')]";
    private static final String XPATH_VI_TEMPLATES_CARD_PRESENTATION = "//h3[contains(normalize-space(),'Trình Tối Ưu Hóa Gói Trình Bày')]";
    private static final String XPATH_VI_TEMPLATES_CARD_COURSE = "//h3[contains(normalize-space(),'Trình Quản Lý Hoàn Thành Khóa Học')]";
    private static final String XPATH_VI_TEMPLATES_LINK_EXPLORE = "(//a[contains(normalize-space(),'Khám phá trên Uplizd')])[last()]";

    private final BaseElement labelViHeroBadge;
    private final BaseElement labelViHeroHeading;
    private final BaseElement labelViHeroGradientSpan;
    private final BaseElement labelViHeroParagraph;
    private final Button buttonViContinueGoogle;
    private final Button buttonViContinueGithub;
    private final Button buttonViActivateAccount;
    private final AuthPopupComponent authPopupComponent;
    private final BaseElement labelViAboutBadge;
    private final BaseElement labelViAboutHeading;
    private final BaseElement labelViAboutQuote;
    private final BaseElement labelViAboutCardDragDrop;
    private final BaseElement labelViAboutCardTemplates;
    private final BaseElement labelViAboutCardDeploy;
    private final BaseElement labelViCreditsHeading;
    private final BaseElement labelViCreditsPerkExecutions;
    private final BaseElement labelViCreditsPerkLlmMessages;
    private final BaseElement labelViCreditsPerkVersionControl;
    private final BaseElement labelViCreditsProPackTitle;
    private final Button buttonViVerify;
    private final BaseElement labelViStudentsBadge;
    private final BaseElement labelViStudentsHeading;
    private final BaseElement labelViStudentsAgentStudyPlanner;
    private final BaseElement labelViStudentsAgentResearchAssistant;
    private final BaseElement labelViStudentsAgentResumeOptimizer;
    private final BaseElement labelViStudentsPillarCareer;
    private final BaseElement labelViStudentsPillarProductivity;
    private final BaseElement labelViStudentsPillarEducational;
    private final BaseElement labelViWhoBadge;
    private final BaseElement labelViWhoHeading;
    private final BaseElement labelViWhoCardIt;
    private final BaseElement labelViWhoCardStartups;
    private final BaseElement labelViWhoCardCareer;
    private final BaseElement labelViWhoDiscordBox;
    private final BaseElement linkViJoinDiscord;
    private final BaseElement labelViWhyBadge;
    private final BaseElement labelViWhyHeading;
    private final BaseElement labelViWhyCardLaunch;
    private final BaseElement labelViWhyCardFree;
    private final BaseElement labelViWhyCardKnowledge;
    private final BaseElement labelViWhyCardArchitecture;
    private final BaseElement labelViAgentsBadge;
    private final BaseElement labelViAgentsHeading;
    private final BaseElement labelViAgentsCardRegulatory;
    private final BaseElement labelViAgentsCardClientIntake;
    private final BaseElement linkViExploreAgents;
    private final BaseElement labelViTemplatesBadge;
    private final BaseElement labelViTemplatesHeading;
    private final BaseElement labelViTemplatesCardPresentation;
    private final BaseElement labelViTemplatesCardCourse;
    private final BaseElement linkViTemplatesExplore;

    public HomePage_VI(Page page) {
        super(page);
        this.labelViHeroBadge = new BaseElement(page.locator(XPATH_VI_HERO_BADGE), "lbl_VI_Home_HeroBadge");
        this.labelViHeroHeading = new BaseElement(page.locator(XPATH_VI_HERO_H1), "lbl_VI_Home_HeroHeading");
        this.labelViHeroGradientSpan = new BaseElement(page.locator(XPATH_VI_HERO_GRADIENT_SPAN), "lbl_VI_Home_HeroGradientSpan");
        this.labelViHeroParagraph = new BaseElement(page.locator(XPATH_VI_HERO_PARAGRAPH), "lbl_VI_Home_HeroParagraph");
        this.buttonViContinueGoogle = new Button(page.locator(XPATH_VI_BUTTON_CONTINUE_GOOGLE), "btn_VI_Home_ContinueGoogle");
        this.buttonViContinueGithub = new Button(page.locator(XPATH_VI_BUTTON_CONTINUE_GITHUB), "btn_VI_Home_ContinueGithub");
        this.buttonViActivateAccount = new Button(page.locator(XPATH_VI_BUTTON_ACTIVATE_ACCOUNT), "btn_VI_Home_ActivateAccount");
        this.authPopupComponent = AuthPopupComponent.vietnamese(page);
        this.labelViAboutBadge = new BaseElement(page.locator(XPATH_VI_ABOUT_BADGE), "lbl_VI_Home_AboutBadge");
        this.labelViAboutHeading = new BaseElement(page.locator(XPATH_VI_ABOUT_H2), "lbl_VI_Home_AboutHeading");
        this.labelViAboutQuote = new BaseElement(page.locator(XPATH_VI_ABOUT_QUOTE), "lbl_VI_Home_AboutQuote");
        this.labelViAboutCardDragDrop = new BaseElement(page.locator(XPATH_VI_ABOUT_CARD_DRAGDROP), "lbl_VI_Home_AboutCardDragDrop");
        this.labelViAboutCardTemplates = new BaseElement(page.locator(XPATH_VI_ABOUT_CARD_TEMPLATES), "lbl_VI_Home_AboutCardTemplates");
        this.labelViAboutCardDeploy = new BaseElement(page.locator(XPATH_VI_ABOUT_CARD_DEPLOY), "lbl_VI_Home_AboutCardDeploy");
        this.labelViCreditsHeading = new BaseElement(page.locator(XPATH_VI_CREDITS_HEADING), "lbl_VI_Home_CreditsHeading");
        this.labelViCreditsPerkExecutions = new BaseElement(page.locator(XPATH_VI_CREDITS_PERK_EXECUTIONS), "lbl_VI_Home_CreditsPerkExecutions");
        this.labelViCreditsPerkLlmMessages = new BaseElement(page.locator(XPATH_VI_CREDITS_PERK_LLM_MESSAGES), "lbl_VI_Home_CreditsPerkLlmMessages");
        this.labelViCreditsPerkVersionControl = new BaseElement(page.locator(XPATH_VI_CREDITS_PERK_VERSION_CONTROL), "lbl_VI_Home_CreditsPerkVersionControl");
        this.labelViCreditsProPackTitle = new BaseElement(page.locator(XPATH_VI_CREDITS_PROPACK_TITLE), "lbl_VI_Home_CreditsProPackTitle");
        this.buttonViVerify = new Button(page.locator(XPATH_VI_BUTTON_VERIFY), "btn_VI_Home_VerifyToGetNow");
        this.labelViStudentsBadge = new BaseElement(page.locator(XPATH_VI_STUDENTS_BADGE), "lbl_VI_Home_StudentsBadge");
        this.labelViStudentsHeading = new BaseElement(page.locator(XPATH_VI_STUDENTS_H2), "lbl_VI_Home_StudentsHeading");
        this.labelViStudentsAgentStudyPlanner = new BaseElement(page.locator(XPATH_VI_STUDENTS_AGENT_STUDY_PLANNER), "lbl_VI_Home_StudentsAgentStudyPlanner");
        this.labelViStudentsAgentResearchAssistant = new BaseElement(page.locator(XPATH_VI_STUDENTS_AGENT_RESEARCH_ASSISTANT), "lbl_VI_Home_StudentsAgentResearchAssistant");
        this.labelViStudentsAgentResumeOptimizer = new BaseElement(page.locator(XPATH_VI_STUDENTS_AGENT_RESUME_OPTIMIZER), "lbl_VI_Home_StudentsAgentResumeOptimizer");
        this.labelViStudentsPillarCareer = new BaseElement(page.locator(XPATH_VI_STUDENTS_PILLAR_CAREER), "lbl_VI_Home_StudentsPillarCareer");
        this.labelViStudentsPillarProductivity = new BaseElement(page.locator(XPATH_VI_STUDENTS_PILLAR_PRODUCTIVITY), "lbl_VI_Home_StudentsPillarProductivity");
        this.labelViStudentsPillarEducational = new BaseElement(page.locator(XPATH_VI_STUDENTS_PILLAR_EDUCATIONAL), "lbl_VI_Home_StudentsPillarEducational");
        this.labelViWhoBadge = new BaseElement(page.locator(XPATH_VI_WHO_BADGE), "lbl_VI_Home_WhoBadge");
        this.labelViWhoHeading = new BaseElement(page.locator(XPATH_VI_WHO_H2), "lbl_VI_Home_WhoHeading");
        this.labelViWhoCardIt = new BaseElement(page.locator(XPATH_VI_WHO_CARD_IT), "lbl_VI_Home_WhoCardIt");
        this.labelViWhoCardStartups = new BaseElement(page.locator(XPATH_VI_WHO_CARD_STARTUPS), "lbl_VI_Home_WhoCardStartups");
        this.labelViWhoCardCareer = new BaseElement(page.locator(XPATH_VI_WHO_CARD_CAREER), "lbl_VI_Home_WhoCardCareer");
        this.labelViWhoDiscordBox = new BaseElement(page.locator(XPATH_VI_WHO_DISCORD_BOX), "lbl_VI_Home_WhoDiscordBox");
        this.linkViJoinDiscord = new BaseElement(page.locator(XPATH_VI_LINK_JOIN_DISCORD), "link_VI_Home_JoinDiscord");
        this.labelViWhyBadge = new BaseElement(page.locator(XPATH_VI_WHY_BADGE), "lbl_VI_Home_WhyBadge");
        this.labelViWhyHeading = new BaseElement(page.locator(XPATH_VI_WHY_H2), "lbl_VI_Home_WhyHeading");
        this.labelViWhyCardLaunch = new BaseElement(page.locator(XPATH_VI_WHY_CARD_LAUNCH), "lbl_VI_Home_WhyCardLaunch");
        this.labelViWhyCardFree = new BaseElement(page.locator(XPATH_VI_WHY_CARD_FREE), "lbl_VI_Home_WhyCardFree");
        this.labelViWhyCardKnowledge = new BaseElement(page.locator(XPATH_VI_WHY_CARD_KNOWLEDGE), "lbl_VI_Home_WhyCardKnowledge");
        this.labelViWhyCardArchitecture = new BaseElement(page.locator(XPATH_VI_WHY_CARD_ARCHITECTURE), "lbl_VI_Home_WhyCardArchitecture");
        this.labelViAgentsBadge = new BaseElement(page.locator(XPATH_VI_AGENTS_BADGE), "lbl_VI_Home_AgentsBadge");
        this.labelViAgentsHeading = new BaseElement(page.locator(XPATH_VI_AGENTS_H2), "lbl_VI_Home_AgentsHeading");
        this.labelViAgentsCardRegulatory = new BaseElement(page.locator(XPATH_VI_AGENTS_CARD_REGULATORY), "lbl_VI_Home_AgentsCardRegulatory");
        this.labelViAgentsCardClientIntake = new BaseElement(page.locator(XPATH_VI_AGENTS_CARD_CLIENT_INTAKE), "lbl_VI_Home_AgentsCardClientIntake");
        this.linkViExploreAgents = new BaseElement(page.locator(XPATH_VI_LINK_EXPLORE_AGENTS), "link_VI_Home_ExploreAgents");
        this.labelViTemplatesBadge = new BaseElement(page.locator(XPATH_VI_TEMPLATES_BADGE), "lbl_VI_Home_TemplatesBadge");
        this.labelViTemplatesHeading = new BaseElement(page.locator(XPATH_VI_TEMPLATES_H2), "lbl_VI_Home_TemplatesHeading");
        this.labelViTemplatesCardPresentation = new BaseElement(page.locator(XPATH_VI_TEMPLATES_CARD_PRESENTATION), "lbl_VI_Home_TemplatesCardPresentation");
        this.labelViTemplatesCardCourse = new BaseElement(page.locator(XPATH_VI_TEMPLATES_CARD_COURSE), "lbl_VI_Home_TemplatesCardCourse");
        this.linkViTemplatesExplore = new BaseElement(page.locator(XPATH_VI_TEMPLATES_LINK_EXPLORE), "link_VI_Home_TemplatesExplore");
    }

    @Override
    public void verifyHeroSectionDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese hero section displayed");
        verifyElementDisplayed(labelViHeroBadge);
        verifyElementDisplayed(labelViHeroHeading);
        verifyElementDisplayed(labelViHeroGradientSpan);
        verifyElementDisplayed(labelViHeroParagraph);
        LOGGER.info("[ACTION] Verify Vietnamese hero section displayed completed");
    }

    @Override
    public void verifyHeroButtonsDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese hero buttons displayed");
        verifyElementDisplayed(buttonViContinueGoogle);
        verifyElementDisplayed(buttonViContinueGithub);
        verifyElementDisplayed(buttonViActivateAccount);
        LOGGER.info("[ACTION] Verify Vietnamese hero buttons displayed completed");
    }

    @Override
    public void clickActivateFreeAccount() {
        LOGGER.info("[ACTION] Click Vietnamese Activate Free Account button");
        clickButton(buttonViActivateAccount);
        LOGGER.info("[ACTION] Click Vietnamese Activate Free Account button completed");
    }

    @Override
    public void verifyActivatePopupDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese Activate Free Account popup displayed");
        authPopupComponent.verifyAuthPopupDisplayed();
        LOGGER.info("[ACTION] Verify Vietnamese Activate Free Account popup displayed completed");
    }

    @Override
    public void verifyActivatePopupFormDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese Activate Free Account popup form displayed");
        authPopupComponent.verifyAuthPopupFormDisplayed();
        LOGGER.info("[ACTION] Verify Vietnamese Activate Free Account popup form displayed completed");
    }

    @Override
    public void closeActivatePopup() {
        LOGGER.info("[ACTION] Close Vietnamese Activate Free Account popup");
        authPopupComponent.clickClose();
        LOGGER.info("[ACTION] Close Vietnamese Activate Free Account popup completed");
    }

    @Override
    public void verifyVerifyPopupDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese Verify to get now popup displayed");
        authPopupComponent.verifyAuthPopupDisplayed();
        LOGGER.info("[ACTION] Verify Vietnamese Verify to get now popup displayed completed");
    }

    @Override
    public void verifyVerifyPopupFormDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese Verify to get now popup form displayed");
        authPopupComponent.verifyAuthPopupFormDisplayed();
        LOGGER.info("[ACTION] Verify Vietnamese Verify to get now popup form displayed completed");
    }

    @Override
    public void closeVerifyPopup() {
        LOGGER.info("[ACTION] Close Vietnamese Verify to get now popup");
        authPopupComponent.clickClose();
        LOGGER.info("[ACTION] Close Vietnamese Verify to get now popup completed");
    }

    @Override
    public void verifyAboutSectionDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese about section displayed");
        verifyElementDisplayed(labelViAboutBadge);
        verifyElementDisplayed(labelViAboutHeading);
        verifyElementDisplayed(labelViAboutQuote);
        verifyElementDisplayed(labelViAboutCardDragDrop);
        verifyElementDisplayed(labelViAboutCardTemplates);
        verifyElementDisplayed(labelViAboutCardDeploy);
        LOGGER.info("[ACTION] Verify Vietnamese about section displayed completed");
    }

    @Override
    public void verifyCreditsSectionDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese monthly credits section displayed");
        verifyElementDisplayed(labelViCreditsHeading);
        verifyElementDisplayed(labelViCreditsPerkExecutions);
        verifyElementDisplayed(labelViCreditsPerkLlmMessages);
        verifyElementDisplayed(labelViCreditsPerkVersionControl);
        verifyElementDisplayed(labelViCreditsProPackTitle);
        verifyElementDisplayed(buttonViVerify);
        LOGGER.info("[ACTION] Verify Vietnamese monthly credits section displayed completed");
    }

    @Override
    public void clickVerifyToGetNow() {
        LOGGER.info("[ACTION] Click Vietnamese Verify to get now button");
        clickButton(buttonViVerify);
        LOGGER.info("[ACTION] Click Vietnamese Verify to get now button completed");
    }

    @Override
    public void verifyWhyStudentsSectionDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese why students section displayed");
        verifyElementDisplayed(labelViStudentsBadge);
        verifyElementDisplayed(labelViStudentsHeading);
        verifyElementDisplayed(labelViStudentsAgentStudyPlanner);
        verifyElementDisplayed(labelViStudentsAgentResearchAssistant);
        verifyElementDisplayed(labelViStudentsAgentResumeOptimizer);
        verifyElementDisplayed(labelViStudentsPillarCareer);
        verifyElementDisplayed(labelViStudentsPillarProductivity);
        verifyElementDisplayed(labelViStudentsPillarEducational);
        LOGGER.info("[ACTION] Verify Vietnamese why students section displayed completed");
    }

    @Override
    public void verifyWhoIsItForSectionDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese who is it for section displayed");
        verifyElementDisplayed(labelViWhoBadge);
        verifyElementDisplayed(labelViWhoHeading);
        verifyElementDisplayed(labelViWhoCardIt);
        verifyElementDisplayed(labelViWhoCardStartups);
        verifyElementDisplayed(labelViWhoCardCareer);
        verifyElementDisplayed(labelViWhoDiscordBox);
        verifyElementDisplayed(linkViJoinDiscord);
        LOGGER.info("[ACTION] Verify Vietnamese who is it for section displayed completed");
    }

    @Override
    public void clickJoinDiscord() {
        LOGGER.info("[ACTION] Click Vietnamese Join Discord link");
        clickElement(linkViJoinDiscord);
        LOGGER.info("[ACTION] Click Vietnamese Join Discord link completed");
    }

    @Override
    public void verifyWhyChooseSectionDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese why choose Uplizd GO section displayed");
        verifyElementDisplayed(labelViWhyBadge);
        verifyElementDisplayed(labelViWhyHeading);
        verifyElementDisplayed(labelViWhyCardLaunch);
        verifyElementDisplayed(labelViWhyCardFree);
        verifyElementDisplayed(labelViWhyCardKnowledge);
        verifyElementDisplayed(labelViWhyCardArchitecture);
        LOGGER.info("[ACTION] Verify Vietnamese why choose Uplizd GO section displayed completed");
    }

    @Override
    public void verifyAgentsSectionDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese AI agents section displayed");
        verifyElementDisplayed(labelViAgentsBadge);
        verifyElementDisplayed(labelViAgentsHeading);
        verifyElementDisplayed(labelViAgentsCardRegulatory);
        verifyElementDisplayed(labelViAgentsCardClientIntake);
        verifyElementDisplayed(linkViExploreAgents);
        LOGGER.info("[ACTION] Verify Vietnamese AI agents section displayed completed");
    }

    @Override
    public void clickExploreOnUplizd() {
        LOGGER.info("[ACTION] Click Vietnamese Explore on Uplizd link from AI Agents section");
        clickElement(linkViExploreAgents);
        LOGGER.info("[ACTION] Click Vietnamese Explore on Uplizd link from AI Agents section completed");
    }

    @Override
    public void verifyTemplatesSectionDisplayed() {
        LOGGER.info("[ACTION] Verify Vietnamese templates section displayed");
        verifyElementDisplayed(labelViTemplatesBadge);
        verifyElementDisplayed(labelViTemplatesHeading);
        verifyElementDisplayed(labelViTemplatesCardPresentation);
        verifyElementDisplayed(labelViTemplatesCardCourse);
        verifyElementDisplayed(linkViTemplatesExplore);
        LOGGER.info("[ACTION] Verify Vietnamese templates section displayed completed");
    }

    @Override
    public void clickExploreOnUplizdHrefFromTemplates() {
        LOGGER.info("[ACTION] Click Vietnamese Explore on Uplizd link from Templates section");
        clickElement(linkViTemplatesExplore);
        LOGGER.info("[ACTION] Click Vietnamese Explore on Uplizd link from Templates section completed");
    }
}
