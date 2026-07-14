package pages.component;

import com.microsoft.playwright.Page;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.TextBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class ForgotPasswordPopupComponent {

    private static final Logger LOGGER = LoggerFactory.getLogger(ForgotPasswordPopupComponent.class);

    private static final String XPATH_FORGOT_POPUP_TITLE =
            "(//h2[normalize-space()='Reset your password' and contains(@class,'truncate')])[last()]";
    private static final String XPATH_FORGOT_POPUP_BUTTON_CLOSE =
            "(//div[.//h2[normalize-space()='Reset your password' and contains(@class,'truncate')]]//button[.//*[local-name()='svg' and contains(@class,'lucide-x')]])[last()]";
    private static final String XPATH_FORGOT_POPUP_INPUT_EMAIL =
            "(//div[.//h2[normalize-space()='Reset your password']]//input[@type='email'])[last()]";
    private static final String XPATH_FORGOT_POPUP_BUTTON_RESET =
            "(//button[@type='submit'][contains(normalize-space(),'Reset Password')])[last()]";
    private static final String XPATH_FORGOT_POPUP_BUTTON_BACK_TO_LOGIN =
            "(//button[@type='button' and normalize-space()='Back to login'])[last()]";
    private static final String CSS_OTP_INPUT_0 = "#forgot-otp-0";
    private static final String CSS_OTP_INPUT_1 = "#forgot-otp-1";
    private static final String CSS_OTP_INPUT_2 = "#forgot-otp-2";
    private static final String CSS_OTP_INPUT_3 = "#forgot-otp-3";
    private static final String CSS_OTP_INPUT_4 = "#forgot-otp-4";
    private static final String CSS_OTP_INPUT_5 = "#forgot-otp-5";
    private static final String XPATH_OTP_BUTTON_VERIFY =
            "(//button[@type='submit'][contains(normalize-space(),'Verify')])[last()]";
    private static final String XPATH_CREATE_PASSWORD_POPUP_TITLE =
            "(//h2[normalize-space()='Create New Password' and contains(@class,'font-bold')])[last()]";
    private static final String XPATH_CREATE_PASSWORD_INPUT_NEW =
            "(//div[.//h2[normalize-space()='Create New Password']]//label[normalize-space()='New Password']/following-sibling::input[@type='password'])[last()]";
    private static final String XPATH_CREATE_PASSWORD_INPUT_CONFIRM =
            "(//div[.//h2[normalize-space()='Create New Password']]//label[normalize-space()='Confirm New Password']/following-sibling::input[@type='password'])[last()]";
    private static final String XPATH_CREATE_PASSWORD_BUTTON_RESET =
            "(//div[.//h2[normalize-space()='Create New Password']]//button[@type='submit'][contains(normalize-space(),'Reset Password')])[last()]";

    private final BaseElement labelForgotPopupTitle;
    private final Button buttonForgotPopupClose;
    private final TextBox textBoxForgotPopupEmail;
    private final Button buttonForgotPopupReset;
    private final Button buttonForgotPopupBackToLogin;
    private final TextBox textBoxOtpInput0;
    private final TextBox textBoxOtpInput1;
    private final TextBox textBoxOtpInput2;
    private final TextBox textBoxOtpInput3;
    private final TextBox textBoxOtpInput4;
    private final TextBox textBoxOtpInput5;
    private final Button buttonOtpVerify;
    private final BaseElement labelCreatePasswordPopupTitle;
    private final TextBox textBoxCreatePasswordNew;
    private final TextBox textBoxCreatePasswordConfirm;
    private final Button buttonCreatePasswordReset;

    public ForgotPasswordPopupComponent(Page page) {
        this.labelForgotPopupTitle = new BaseElement(page.locator(XPATH_FORGOT_POPUP_TITLE), "lbl_ForgotPopup_Title");
        this.buttonForgotPopupClose = new Button(page.locator(XPATH_FORGOT_POPUP_BUTTON_CLOSE), "btn_ForgotPopup_Close");
        this.textBoxForgotPopupEmail = new TextBox(page.locator(XPATH_FORGOT_POPUP_INPUT_EMAIL), "txt_ForgotPopup_Email");
        this.buttonForgotPopupReset = new Button(page.locator(XPATH_FORGOT_POPUP_BUTTON_RESET), "btn_ForgotPopup_Reset");
        this.buttonForgotPopupBackToLogin = new Button(page.locator(XPATH_FORGOT_POPUP_BUTTON_BACK_TO_LOGIN), "btn_ForgotPopup_BackToLogin");
        this.textBoxOtpInput0 = new TextBox(page.locator(CSS_OTP_INPUT_0), "txt_ForgotOtp_0");
        this.textBoxOtpInput1 = new TextBox(page.locator(CSS_OTP_INPUT_1), "txt_ForgotOtp_1");
        this.textBoxOtpInput2 = new TextBox(page.locator(CSS_OTP_INPUT_2), "txt_ForgotOtp_2");
        this.textBoxOtpInput3 = new TextBox(page.locator(CSS_OTP_INPUT_3), "txt_ForgotOtp_3");
        this.textBoxOtpInput4 = new TextBox(page.locator(CSS_OTP_INPUT_4), "txt_ForgotOtp_4");
        this.textBoxOtpInput5 = new TextBox(page.locator(CSS_OTP_INPUT_5), "txt_ForgotOtp_5");
        this.buttonOtpVerify = new Button(page.locator(XPATH_OTP_BUTTON_VERIFY), "btn_ForgotOtp_Verify");
        this.labelCreatePasswordPopupTitle = new BaseElement(page.locator(XPATH_CREATE_PASSWORD_POPUP_TITLE), "lbl_CreatePasswordPopup_Title");
        this.textBoxCreatePasswordNew = new TextBox(page.locator(XPATH_CREATE_PASSWORD_INPUT_NEW), "txt_CreatePasswordPopup_NewPassword");
        this.textBoxCreatePasswordConfirm = new TextBox(page.locator(XPATH_CREATE_PASSWORD_INPUT_CONFIRM), "txt_CreatePasswordPopup_ConfirmPassword");
        this.buttonCreatePasswordReset = new Button(page.locator(XPATH_CREATE_PASSWORD_BUTTON_RESET), "btn_CreatePasswordPopup_Reset");
    }

    public void verifyForgotPasswordPopupDisplayed() {
        LOGGER.info("[ACTION] Verify forgot password popup displayed");
        verifyElementDisplayed(labelForgotPopupTitle);
        LOGGER.info("[ACTION] Verify forgot password popup displayed completed");
    }

    public void verifyForgotPasswordFormDisplayed() {
        LOGGER.info("[ACTION] Verify forgot password form displayed");
        verifyElementDisplayed(textBoxForgotPopupEmail);
        verifyElementDisplayed(buttonForgotPopupReset);
        LOGGER.info("[ACTION] Verify forgot password form displayed completed");
    }

    public void fillForgotEmail(String email) {
        LOGGER.info("[ACTION] Fill forgot password email: {}", email);
        textBoxForgotPopupEmail.clearAndFill(email);
        LOGGER.info("[ACTION] Fill forgot password email completed");
    }

    public void clickResetPassword() {
        LOGGER.info("[ACTION] Click Reset Password button");
        buttonForgotPopupReset.clickButton();
        LOGGER.info("[ACTION] Click Reset Password button completed");
    }

    public void clickForgotClose() {
        LOGGER.info("[ACTION] Click forgot password close button");
        buttonForgotPopupClose.clickButton();
        LOGGER.info("[ACTION] Click forgot password close button completed");
    }

    public void clickBackToLogin() {
        LOGGER.info("[ACTION] Click Back to login button");
        buttonForgotPopupBackToLogin.clickButton();
        LOGGER.info("[ACTION] Click Back to login button completed");
    }

    public void enterOtpCode(String sixDigitOtp) {
        LOGGER.info("[ACTION] Enter forgot password OTP code");
        Assert.assertNotNull(sixDigitOtp, "OTP code must not be null.");
        Assert.assertTrue(sixDigitOtp.matches("\\d{6}"), "OTP code must be exactly 6 digits.");
        textBoxOtpInput0.clearAndFill(String.valueOf(sixDigitOtp.charAt(0)));
        textBoxOtpInput1.clearAndFill(String.valueOf(sixDigitOtp.charAt(1)));
        textBoxOtpInput2.clearAndFill(String.valueOf(sixDigitOtp.charAt(2)));
        textBoxOtpInput3.clearAndFill(String.valueOf(sixDigitOtp.charAt(3)));
        textBoxOtpInput4.clearAndFill(String.valueOf(sixDigitOtp.charAt(4)));
        textBoxOtpInput5.clearAndFill(String.valueOf(sixDigitOtp.charAt(5)));
        LOGGER.info("[ACTION] Enter forgot password OTP code completed");
    }

    public void clickVerify() {
        LOGGER.info("[ACTION] Click forgot password OTP Verify button");
        buttonOtpVerify.clickButton();
        LOGGER.info("[ACTION] Click forgot password OTP Verify button completed");
    }

    public void verifyCreatePasswordPopupDisplayed() {
        LOGGER.info("[ACTION] Verify create new password popup displayed");
        verifyElementDisplayed(labelCreatePasswordPopupTitle);
        LOGGER.info("[ACTION] Verify create new password popup displayed completed");
    }

    public void verifyCreatePasswordFormDisplayed() {
        LOGGER.info("[ACTION] Verify create new password form displayed");
        verifyElementDisplayed(textBoxCreatePasswordNew);
        verifyElementDisplayed(textBoxCreatePasswordConfirm);
        verifyElementDisplayed(buttonCreatePasswordReset);
        LOGGER.info("[ACTION] Verify create new password form displayed completed");
    }

    public void fillNewPassword(String newPassword) {
        LOGGER.info("[ACTION] Fill create new password field");
        textBoxCreatePasswordNew.clearAndFill(newPassword);
        LOGGER.info("[ACTION] Fill create new password field completed");
    }

    public void fillConfirmNewPassword(String newPassword) {
        LOGGER.info("[ACTION] Fill confirm new password field");
        textBoxCreatePasswordConfirm.clearAndFill(newPassword);
        LOGGER.info("[ACTION] Fill confirm new password field completed");
    }

    public void clickResetNewPassword() {
        LOGGER.info("[ACTION] Click create new password Reset Password button");
        buttonCreatePasswordReset.clickButton();
        LOGGER.info("[ACTION] Click create new password Reset Password button completed");
    }

    private void verifyElementDisplayed(BaseElement element) {
        element.scrollIntoView();
        element.shouldBeVisible();
    }
}
