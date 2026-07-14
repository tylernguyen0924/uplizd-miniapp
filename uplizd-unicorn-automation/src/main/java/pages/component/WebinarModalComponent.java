package pages.component;

import com.microsoft.playwright.Page;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.Dropdown;
import core.elements.TextBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;

public class WebinarModalComponent extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(WebinarModalComponent.class);

    private static final String CSS_MODAL_CONTAINER = "#consultation-modal-content";
    private static final String CSS_STEP_WELCOME = "#consultation-step-welcome";
    private static final String XPATH_MODAL_CLOSE_BTN = "(//button[@onclick='hideConsultationModal()'])[1]";
    private static final String XPATH_WELCOME_H2 = "//h2[contains(normalize-space(),'Welcome to Uplizd!')]";
    private static final String XPATH_WELCOME_SUBTITLE = "//p[contains(normalize-space(),\"You're in!\")]";
    private static final String XPATH_CONSULTATION_CARD_H3 = "//h3[contains(normalize-space(),'Free 1:1 live consultation')]";
    private static final String XPATH_CONSULTATION_BADGE_RECOMMENDED = "//*[contains(normalize-space(),'Recommended for you')]";
    private static final String XPATH_CONSULTATION_BADGE_LIMITED = "//*[contains(normalize-space(),'Limited availability')]";
    private static final String XPATH_CONSULTATION_DESCRIPTION = "//p[contains(normalize-space(),'Schedule a private session')]";
    private static final String XPATH_BTN_BOOK_NOW = "//button[@onclick=\"showConsultationForm('consultation')\"][contains(normalize-space(),'Book now')]";
    private static final String XPATH_WEBINAR_CARD_TEXT = "//p[contains(normalize-space(),'Sign up for live webinars')]";
    private static final String XPATH_BTN_REGISTER = "//button[@onclick=\"showConsultationForm('webinar')\"][contains(normalize-space(),'Register')]";
    private static final String XPATH_BTN_SKIP_FOR_NOW = "//button[@onclick='hideConsultationModal()'][contains(normalize-space(),'Skip for now')]";

    private static final String CSS_STEP_FORM = "#consultation-step-form";
    private static final String CSS_FORM_TITLE = "#consultation-form-title";
    private static final String CSS_INPUT_DATE = "#consultation-date";
    private static final String CSS_SELECT_TIMEZONE = "#consultation-timezone";
    private static final String CSS_SELECT_TIME_FROM = "#consultation-time-from";
    private static final String CSS_SELECT_TIME_TO = "#consultation-time-to";
    private static final String XPATH_BTN_BACK = "//button[@onclick='backToConsultationWelcome()'][contains(normalize-space(),'Back')]";
    private static final String XPATH_BTN_SUBMIT_REQUEST = "//button[@type='submit'][contains(normalize-space(),'Submit request')]";

    private static final String CSS_STEP_SUCCESS = "#consultation-step-success";
    private static final String XPATH_SUCCESS_H2 = "//h2[contains(normalize-space(),'Request submitted successfully')]";
    private static final String XPATH_SUCCESS_DESCRIPTION = "//p[contains(normalize-space(),\"We've received your request\")]";
    private static final String XPATH_BTN_CLOSE_SUCCESS = "//button[contains(normalize-space(),'Close')]";

    private final BaseElement modalContainer;
    private final BaseElement stepWelcome;
    private final Button buttonModalClose;
    private final BaseElement welcomeH2;
    private final BaseElement welcomeSubtitle;
    private final BaseElement consultationCardH3;
    private final BaseElement consultationBadgeRecommended;
    private final BaseElement consultationBadgeLimited;
    private final BaseElement consultationDescription;
    private final Button buttonBookNow;
    private final BaseElement webinarCardText;
    private final Button buttonRegister;
    private final Button buttonSkipForNow;

    private final BaseElement stepForm;
    private final BaseElement formTitle;
    private final TextBox inputDate;
    private final Dropdown selectTimezone;
    private final Dropdown selectTimeFrom;
    private final Dropdown selectTimeTo;
    private final Button buttonBack;
    private final Button buttonSubmitRequest;

    private final BaseElement stepSuccess;
    private final BaseElement successH2;
    private final BaseElement successDescription;
    private final Button buttonCloseSuccess;

    public WebinarModalComponent(Page page) {
        super(page);
        this.modalContainer = elementByCss(CSS_MODAL_CONTAINER, "modal_Webinar_Container");
        this.stepWelcome = elementByCss(CSS_STEP_WELCOME, "modal_Webinar_Welcome_Step");
        this.buttonModalClose = buttonByXpath(XPATH_MODAL_CLOSE_BTN, "btn_Webinar_Modal_Close");
        this.welcomeH2 = elementByXpath(XPATH_WELCOME_H2, "txt_Webinar_Welcome_H2");
        this.welcomeSubtitle = elementByXpath(XPATH_WELCOME_SUBTITLE, "txt_Webinar_Welcome_Subtitle");
        this.consultationCardH3 = elementByXpath(XPATH_CONSULTATION_CARD_H3, "txt_Webinar_Consultation_Card_H3");
        this.consultationBadgeRecommended = elementByXpath(XPATH_CONSULTATION_BADGE_RECOMMENDED, "txt_Webinar_Recommended_Badge");
        this.consultationBadgeLimited = elementByXpath(XPATH_CONSULTATION_BADGE_LIMITED, "txt_Webinar_Limited_Badge");
        this.consultationDescription = elementByXpath(XPATH_CONSULTATION_DESCRIPTION, "txt_Webinar_Consultation_Description");
        this.buttonBookNow = buttonByXpath(XPATH_BTN_BOOK_NOW, "btn_Webinar_Book_Now");
        this.webinarCardText = elementByXpath(XPATH_WEBINAR_CARD_TEXT, "txt_Webinar_Card_Text");
        this.buttonRegister = buttonByXpath(XPATH_BTN_REGISTER, "btn_Webinar_Register");
        this.buttonSkipForNow = buttonByXpath(XPATH_BTN_SKIP_FOR_NOW, "btn_Webinar_Skip_For_Now");

        this.stepForm = elementByCss(CSS_STEP_FORM, "modal_Webinar_Form_Step");
        this.formTitle = elementByCss(CSS_FORM_TITLE, "txt_Webinar_Form_Title");
        this.inputDate = textBoxByCss(CSS_INPUT_DATE, "txt_Webinar_Date");
        this.selectTimezone = dropdownByCss(CSS_SELECT_TIMEZONE, "ddl_Webinar_Timezone");
        this.selectTimeFrom = dropdownByCss(CSS_SELECT_TIME_FROM, "ddl_Webinar_Time_From");
        this.selectTimeTo = dropdownByCss(CSS_SELECT_TIME_TO, "ddl_Webinar_Time_To");
        this.buttonBack = buttonByXpath(XPATH_BTN_BACK, "btn_Webinar_Back");
        this.buttonSubmitRequest = buttonByXpath(XPATH_BTN_SUBMIT_REQUEST, "btn_Webinar_Submit_Request");

        this.stepSuccess = elementByCss(CSS_STEP_SUCCESS, "modal_Webinar_Success_Step");
        this.successH2 = elementByXpath(XPATH_SUCCESS_H2, "txt_Webinar_Success_H2");
        this.successDescription = elementByXpath(XPATH_SUCCESS_DESCRIPTION, "txt_Webinar_Success_Description");
        this.buttonCloseSuccess = buttonByXpath(XPATH_BTN_CLOSE_SUCCESS, "btn_Webinar_Close_Success");
    }

    public void verifyWelcomeStepDisplayed() {
        LOGGER.info("[ACTION] Verify webinar modal welcome step displayed");
        verifyModalVisible();
        verifyElementDisplayed(stepWelcome);
        verifyElementDisplayed(welcomeH2);
        verifyElementDisplayed(welcomeSubtitle);
        verifyConsultationCardDisplayed();
        verifyWebinarCardDisplayed();
        verifyElementDisplayed(buttonSkipForNow);
        LOGGER.info("[ACTION] Verify webinar modal welcome step displayed completed");
    }

    public void verifyConsultationCardDisplayed() {
        LOGGER.info("[ACTION] Verify webinar modal consultation card displayed");
        verifyElementDisplayed(consultationCardH3);
        verifyElementDisplayed(consultationBadgeRecommended);
        verifyElementDisplayed(consultationBadgeLimited);
        verifyElementDisplayed(consultationDescription);
        verifyElementDisplayed(buttonBookNow);
        LOGGER.info("[ACTION] Verify webinar modal consultation card displayed completed");
    }

    public void verifyWebinarCardDisplayed() {
        LOGGER.info("[ACTION] Verify webinar modal webinar card displayed");
        verifyElementDisplayed(webinarCardText);
        verifyElementDisplayed(buttonRegister);
        LOGGER.info("[ACTION] Verify webinar modal webinar card displayed completed");
    }

    public void clickBookNow() {
        LOGGER.info("[ACTION] Click webinar modal Book now");
        buttonBookNow.clickButton();
        LOGGER.info("[ACTION] Click webinar modal Book now completed");
    }

    public void clickRegister() {
        LOGGER.info("[ACTION] Click webinar modal Register");
        buttonRegister.clickButton();
        LOGGER.info("[ACTION] Click webinar modal Register completed");
    }

    public void clickSkipForNow() {
        LOGGER.info("[ACTION] Click webinar modal Skip for now");
        buttonSkipForNow.clickButton();
        LOGGER.info("[ACTION] Click webinar modal Skip for now completed");
    }

    public void clickModalClose() {
        LOGGER.info("[ACTION] Click webinar modal close");
        buttonModalClose.clickButton();
        LOGGER.info("[ACTION] Click webinar modal close completed");
    }

    public void verifyFormStepDisplayed() {
        LOGGER.info("[ACTION] Verify webinar modal form step displayed");
        verifyModalVisible();
        verifyElementDisplayed(stepForm);
        verifyElementDisplayed(formTitle);
        verifyElementDisplayed(inputDate);
        verifyElementDisplayed(selectTimezone);
        verifyElementDisplayed(selectTimeFrom);
        verifyElementDisplayed(selectTimeTo);
        verifyElementDisplayed(buttonBack);
        verifyElementDisplayed(buttonSubmitRequest);
        LOGGER.info("[ACTION] Verify webinar modal form step displayed completed");
    }

    public void fillDate(String isoDate) {
        LOGGER.info("[ACTION] Fill webinar modal date");
        inputDate.clearAndFill(isoDate);
        LOGGER.info("[ACTION] Fill webinar modal date completed");
    }

    public void selectTimezone(String value) {
        LOGGER.info("[ACTION] Select webinar modal timezone");
        selectTimezone.selectByValue(value);
        LOGGER.info("[ACTION] Select webinar modal timezone completed");
    }

    public void selectTimeFrom(String time) {
        LOGGER.info("[ACTION] Select webinar modal time from");
        selectTimeFrom.selectByValue(time);
        LOGGER.info("[ACTION] Select webinar modal time from completed");
    }

    public void selectTimeTo(String time) {
        LOGGER.info("[ACTION] Select webinar modal time to");
        selectTimeTo.selectByValue(time);
        LOGGER.info("[ACTION] Select webinar modal time to completed");
    }

    public void clickBack() {
        LOGGER.info("[ACTION] Click webinar modal Back");
        buttonBack.clickButton();
        LOGGER.info("[ACTION] Click webinar modal Back completed");
    }

    public void clickSubmitRequest() {
        LOGGER.info("[ACTION] Click webinar modal Submit request");
        buttonSubmitRequest.clickButton();
        LOGGER.info("[ACTION] Click webinar modal Submit request completed");
    }

    public void verifySuccessStepDisplayed() {
        LOGGER.info("[ACTION] Verify webinar modal success step displayed");
        verifyModalVisible();
        verifyElementDisplayed(stepSuccess);
        verifyElementDisplayed(successH2);
        verifyElementDisplayed(successDescription);
        LOGGER.info("[ACTION] Verify webinar modal success step displayed completed");
    }

    public void clickClose() {
        LOGGER.info("[ACTION] Click webinar modal success close");
        buttonCloseSuccess.clickButton();
        LOGGER.info("[ACTION] Click webinar modal success close completed");
    }

    public void verifyModalVisible() {
        LOGGER.info("[ACTION] Verify webinar modal visible");
        verifyElementDisplayed(modalContainer);
        LOGGER.info("[ACTION] Verify webinar modal visible completed");
    }

    public void verifyModalHidden() {
        LOGGER.info("[ACTION] Verify webinar modal hidden");
        modalContainer.shouldBeHidden();
        LOGGER.info("[ACTION] Verify webinar modal hidden completed");
    }

    private BaseElement elementByCss(String cssSelector, String elementName) {
        return new BaseElement(page.locator(cssSelector).first(), elementName);
    }

    private BaseElement elementByXpath(String xpath, String elementName) {
        return new BaseElement(page.locator("xpath=" + xpath).first(), elementName);
    }

    private Button buttonByXpath(String xpath, String elementName) {
        return new Button(page.locator("xpath=" + xpath).first(), elementName);
    }

    private TextBox textBoxByCss(String cssSelector, String elementName) {
        return new TextBox(page.locator(cssSelector).first(), elementName);
    }

    private Dropdown dropdownByCss(String cssSelector, String elementName) {
        return new Dropdown(page.locator(cssSelector).first(), elementName);
    }
}
