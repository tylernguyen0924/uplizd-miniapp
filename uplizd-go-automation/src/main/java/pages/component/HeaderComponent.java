package pages.component;

import com.microsoft.playwright.Page;
import core.elements.Button;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HeaderComponent {

    private static final Logger LOGGER = LoggerFactory.getLogger(HeaderComponent.class);

    private static final String XPATH_HEADER_NAV_ABOUT =
            "//a[contains(normalize-space(),'About Uplizd GO') and not(contains(@class,'block'))]";
    private static final String XPATH_HEADER_NAV_STUDENT_PLAN =
            "//a[contains(normalize-space(),'Student Plan') and not(contains(@class,'block'))]";
    private static final String XPATH_HEADER_NAV_WHO_IS_IT_FOR =
            "//a[contains(normalize-space(),'Who is it for') and not(contains(@class,'block'))]";
    private static final String XPATH_HEADER_NAV_AI_AGENTS =
            "//a[contains(normalize-space(),'AI Agents') and not(contains(@class,'block'))]";
    private static final String XPATH_HEADER_NAV_TEMPLATES =
            "//a[contains(normalize-space(),'Templates') and not(contains(@class,'block'))]";
    private static final String XPATH_HEADER_NAV_BLOGS =
            "//a[contains(normalize-space(),'Blogs') and not(contains(@class,'block'))]";
    private static final String XPATH_HEADER_LOGO =
            "//*[@id='navbar']//a[.//img[@alt='Uplizd Logo']]";
    private static final String XPATH_HEADER_BUTTON_LANG_SWITCHER =
            "(//button[.//span and .//*[local-name()='svg' and contains(@class,'lucide-globe')]])[1]";
    private static final String XPATH_HEADER_BUTTON_VERIFY_STUDENT_STATUS =
            "//*[@id='navbar']//button[normalize-space()='Verify Student Status']";

    private final Button buttonNavAbout;
    private final Button buttonNavStudentPlan;
    private final Button buttonNavWhoIsItFor;
    private final Button buttonNavAIAgents;
    private final Button buttonNavTemplates;
    private final Button buttonNavBlogs;
    private final Button buttonLogo;
    private final Button buttonLanguageSwitcher;
    private final Button buttonVerifyStudentStatus;

    public HeaderComponent(Page page) {
        this.buttonNavAbout = new Button(page.locator(XPATH_HEADER_NAV_ABOUT), "btn_Header_NavAbout");
        this.buttonNavStudentPlan = new Button(page.locator(XPATH_HEADER_NAV_STUDENT_PLAN), "btn_Header_NavStudentPlan");
        this.buttonNavWhoIsItFor = new Button(page.locator(XPATH_HEADER_NAV_WHO_IS_IT_FOR), "btn_Header_NavWhoIsItFor");
        this.buttonNavAIAgents = new Button(page.locator(XPATH_HEADER_NAV_AI_AGENTS), "btn_Header_NavAIAgents");
        this.buttonNavTemplates = new Button(page.locator(XPATH_HEADER_NAV_TEMPLATES), "btn_Header_NavTemplates");
        this.buttonNavBlogs = new Button(page.locator(XPATH_HEADER_NAV_BLOGS), "btn_Header_NavBlogs");
        this.buttonLogo = new Button(page.locator(XPATH_HEADER_LOGO), "btn_Header_Logo");
        this.buttonLanguageSwitcher = new Button(page.locator(XPATH_HEADER_BUTTON_LANG_SWITCHER), "btn_Header_LanguageSwitcher");
        this.buttonVerifyStudentStatus = new Button(page.locator(XPATH_HEADER_BUTTON_VERIFY_STUDENT_STATUS), "btn_Header_VerifyStudentStatus");
    }

    public void clickNavAbout() {
        LOGGER.info("[ACTION] Click Header nav - About Uplizd GO");
        buttonNavAbout.scrollIntoView();
        buttonNavAbout.clickButton();
        LOGGER.info("[ACTION] Click Header nav - About Uplizd GO completed");
    }

    public void clickNavStudentPlan() {
        LOGGER.info("[ACTION] Click Header nav - Student Plan");
        buttonNavStudentPlan.scrollIntoView();
        buttonNavStudentPlan.clickButton();
        LOGGER.info("[ACTION] Click Header nav - Student Plan completed");
    }

    public void clickNavWhoIsItFor() {
        LOGGER.info("[ACTION] Click Header nav - Who is it for");
        buttonNavWhoIsItFor.scrollIntoView();
        buttonNavWhoIsItFor.clickButton();
        LOGGER.info("[ACTION] Click Header nav - Who is it for completed");
    }

    public void clickNavAIAgents() {
        LOGGER.info("[ACTION] Click Header nav - AI Agents");
        buttonNavAIAgents.scrollIntoView();
        buttonNavAIAgents.clickButton();
        LOGGER.info("[ACTION] Click Header nav - AI Agents completed");
    }

    public void clickNavTemplates() {
        LOGGER.info("[ACTION] Click Header nav - Templates");
        buttonNavTemplates.scrollIntoView();
        buttonNavTemplates.clickButton();
        LOGGER.info("[ACTION] Click Header nav - Templates completed");
    }

    public void clickNavBlogs() {
        LOGGER.info("[ACTION] Click Header nav - Blogs");
        buttonNavBlogs.scrollIntoView();
        buttonNavBlogs.clickButton();
        LOGGER.info("[ACTION] Click Header nav - Blogs completed");
    }

    public void clickLogo() {
        LOGGER.info("[ACTION] Click Header logo");
        buttonLogo.scrollIntoView();
        buttonLogo.clickButton();
        LOGGER.info("[ACTION] Click Header logo completed");
    }

    public void clickLanguageSwitcher() {
        LOGGER.info("[ACTION] Click Header language switcher");
        buttonLanguageSwitcher.scrollIntoView();
        buttonLanguageSwitcher.clickButton();
        LOGGER.info("[ACTION] Click Header language switcher completed");
    }

    public void clickVerifyStudentStatus() {
        LOGGER.info("[ACTION] Click Header Verify Student Status button");
        buttonVerifyStudentStatus.scrollIntoView();
        buttonVerifyStudentStatus.clickButton();
        LOGGER.info("[ACTION] Click Header Verify Student Status button completed");
    }
}
