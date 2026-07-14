package pages.component;

import com.microsoft.playwright.Page;
import core.constants.TimeoutConstants;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.TextBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;

public class ContactFormComponent extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(ContactFormComponent.class);

    private static final String CSS_FORM_INPUT_NAME = "input[name='name']";
    private static final String CSS_FORM_INPUT_COMPANY = "input[name='companyName']";
    private static final String CSS_FORM_INPUT_PHONE = "input[name='phone']";
    private static final String CSS_FORM_INPUT_EMAIL = "input[name='_replyto']";
    private static final String CSS_FORM_INPUT_SUBJECT = "input[name='subject']";
    private static final String CSS_FORM_TEXTAREA_MESSAGE = "textarea[name='message']";
    private static final String XPATH_BTN_SUBMIT = "//button[@type='submit'][contains(normalize-space(),'Submit Now')]";
    private static final String CSS_FORM_MESSAGE = "#contact-form-message";
    private static final String SUCCESS_MESSAGE = "Sent successfully";

    private final TextBox inputName;
    private final TextBox inputCompanyName;
    private final TextBox inputPhone;
    private final TextBox inputEmail;
    private final TextBox inputSubject;
    private final TextBox textareaMessage;
    private final Button buttonSubmit;
    private final BaseElement formMessage;

    public ContactFormComponent(Page page) {
        super(page);
        this.inputName = textBoxByCss(CSS_FORM_INPUT_NAME, "txt_Contact_Name");
        this.inputCompanyName = textBoxByCss(CSS_FORM_INPUT_COMPANY, "txt_Contact_Company_Name");
        this.inputPhone = textBoxByCss(CSS_FORM_INPUT_PHONE, "txt_Contact_Phone");
        this.inputEmail = textBoxByCss(CSS_FORM_INPUT_EMAIL, "txt_Contact_Email");
        this.inputSubject = textBoxByCss(CSS_FORM_INPUT_SUBJECT, "txt_Contact_Subject");
        this.textareaMessage = textBoxByCss(CSS_FORM_TEXTAREA_MESSAGE, "txa_Contact_Message");
        this.buttonSubmit = new Button(page.locator("xpath=" + XPATH_BTN_SUBMIT).first(), "btn_Contact_Submit");
        this.formMessage = new BaseElement(page.locator(CSS_FORM_MESSAGE).first(), "txt_Contact_Form_Message");
    }

    public void verifyFormDisplayed() {
        LOGGER.info("[ACTION] Verify contact form displayed");
        verifyElementDisplayed(inputName);
        verifyElementDisplayed(inputCompanyName);
        verifyElementDisplayed(inputPhone);
        verifyElementDisplayed(inputEmail);
        verifyElementDisplayed(inputSubject);
        verifyElementDisplayed(textareaMessage);
        verifyElementDisplayed(buttonSubmit);
        LOGGER.info("[ACTION] Verify contact form displayed completed");
    }

    public void fillName(String name) {
        LOGGER.info("[ACTION] Fill contact name");
        inputName.clearAndFill(name);
        LOGGER.info("[ACTION] Fill contact name completed");
    }

    public void fillCompanyName(String companyName) {
        LOGGER.info("[ACTION] Fill contact company name");
        inputCompanyName.clearAndFill(companyName);
        LOGGER.info("[ACTION] Fill contact company name completed");
    }

    public void fillPhone(String phone) {
        LOGGER.info("[ACTION] Fill contact phone");
        inputPhone.clearAndFill(phone);
        LOGGER.info("[ACTION] Fill contact phone completed");
    }

    public void fillEmail(String email) {
        LOGGER.info("[ACTION] Fill contact email");
        inputEmail.clearAndFillMasked(email);
        LOGGER.info("[ACTION] Fill contact email completed");
    }

    public void fillSubject(String subject) {
        LOGGER.info("[ACTION] Fill contact subject");
        inputSubject.clearAndFill(subject);
        LOGGER.info("[ACTION] Fill contact subject completed");
    }

    public void fillMessage(String message) {
        LOGGER.info("[ACTION] Fill contact message");
        textareaMessage.clearAndFill(message);
        LOGGER.info("[ACTION] Fill contact message completed");
    }

    public void clickSubmit() {
        LOGGER.info("[ACTION] Click contact form submit");
        buttonSubmit.scrollIntoView();
        buttonSubmit.clickButton();
        LOGGER.info("[ACTION] Click contact form submit completed");
    }

    public void verifySubmissionSuccessful() {
        LOGGER.info("[ACTION] Verify contact form submission successful");
        formMessage.shouldBeVisible(TimeoutConstants.LONG_TIMEOUT);
        String message = formMessage.getText();
        if (!message.contains(SUCCESS_MESSAGE)) {
            throw new AssertionError("Contact form success message should contain: " + SUCCESS_MESSAGE
                    + ". Actual message: " + message);
        }
        LOGGER.info("[ACTION] Verify contact form submission successful completed");
    }

    private TextBox textBoxByCss(String cssSelector, String elementName) {
        return new TextBox(page.locator(cssSelector).first(), elementName);
    }
}
