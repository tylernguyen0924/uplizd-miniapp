package pages.component;

import com.microsoft.playwright.Page;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.TextBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuthPopupComponent {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthPopupComponent.class);

    private static final String XPATH_REGISTER_POPUP_TITLE =
            "(//h2[contains(normalize-space(),'Create a new account')])[last()]";
    private static final String XPATH_REGISTER_POPUP_BUTTON_GITHUB =
            "(//button[contains(normalize-space(),'Sign up with GitHub')])[last()]";
    private static final String XPATH_REGISTER_POPUP_BUTTON_GOOGLE =
            "(//button[contains(normalize-space(),'Sign up with Google')])[last()]";
    private static final String XPATH_REGISTER_POPUP_INPUT_NAME =
            "(//input[@placeholder='Ex: Nguyen Van A'])[last()]";
    private static final String XPATH_REGISTER_POPUP_INPUT_EMAIL =
            "(//input[@placeholder='Ex: name@student.edu.vn'])[last()]";
    private static final String XPATH_REGISTER_POPUP_INPUT_PASSWORD =
            "(//input[@type='password'])[last()]";
    private static final String XPATH_REGISTER_POPUP_BUTTON_SUBMIT =
            "(//button[@type='submit'][contains(normalize-space(),'Sign Up')])[last()]";
    private static final String XPATH_REGISTER_POPUP_BUTTON_CLOSE =
            "(//div[.//h2[contains(normalize-space(),'Create a new account')]]//button[.//*[local-name()='svg' and contains(@class,'lucide-x')]])[last()]";
    private static final String XPATH_REGISTER_POPUP_BUTTON_LOGIN_LINK =
            "(//div[.//h2[contains(normalize-space(),'Create a new account')]]//button[@type='button' and normalize-space()='Log In'])[last()]";

    private static final String XPATH_LOGIN_POPUP_TITLE =
            "(//h2[normalize-space()='Welcome back!'])[last()]";
    private static final String XPATH_LOGIN_POPUP_BUTTON_CLOSE =
            "(//div[.//h2[normalize-space()='Welcome back!']]//button[.//*[local-name()='svg' and contains(@class,'lucide-x')]])[last()]";
    private static final String XPATH_LOGIN_POPUP_BUTTON_GITHUB =
            "(//div[.//h2[normalize-space()='Welcome back!']]//button[.//span[normalize-space()='Log in with GitHub']])[last()]";
    private static final String XPATH_LOGIN_POPUP_BUTTON_GOOGLE =
            "(//div[.//h2[normalize-space()='Welcome back!']]//button[.//span[normalize-space()='Log in with Google']])[last()]";
    private static final String XPATH_LOGIN_POPUP_INPUT_EMAIL =
            "(//div[.//h2[normalize-space()='Welcome back!']]//input[@type='email'])[last()]";
    private static final String XPATH_LOGIN_POPUP_INPUT_PASSWORD =
            "(//div[.//h2[normalize-space()='Welcome back!']]//input[@type='password'])[last()]";
    private static final String XPATH_LOGIN_POPUP_BUTTON_SUBMIT =
            "(//div[.//h2[normalize-space()='Welcome back!']]//button[@type='submit'][contains(normalize-space(),'Log In')])[last()]";
    private static final String XPATH_LOGIN_POPUP_BUTTON_FORGOT_PASSWORD =
            "(//div[.//h2[normalize-space()='Welcome back!']]//button[@type='button' and normalize-space()='Forgot password?'])[last()]";
    private static final String XPATH_LOGIN_POPUP_BUTTON_SIGNUP_LINK =
            "(//div[.//h2[normalize-space()='Welcome back!']]//button[@type='button' and normalize-space()='Sign Up'])[last()]";

    private static final String XPATH_VI_AUTH_POPUP_TITLE =
            "(//h2[contains(normalize-space(),'Tạo tài khoản mới')])[last()]";
    private static final String XPATH_VI_AUTH_POPUP_BUTTON_GITHUB =
            "(//button[contains(normalize-space(),'Đăng ký với GitHub')])[last()]";
    private static final String XPATH_VI_AUTH_POPUP_BUTTON_GOOGLE =
            "(//button[contains(normalize-space(),'Đăng ký với Google')])[last()]";
    private static final String XPATH_VI_AUTH_POPUP_INPUT_NAME =
            "(//input[contains(@placeholder,'Nguyen Van A')])[last()]";
    private static final String XPATH_VI_AUTH_POPUP_INPUT_EMAIL =
            "(//input[contains(@placeholder,'student.edu.vn')])[last()]";
    private static final String XPATH_VI_AUTH_POPUP_INPUT_PASSWORD =
            "(//input[@type='password'])[last()]";
    private static final String XPATH_VI_AUTH_POPUP_BUTTON_SIGNUP =
            "(//button[@type='submit'][contains(normalize-space(),'Đăng ký')])[last()]";
    private static final String XPATH_VI_AUTH_POPUP_BUTTON_CLOSE =
            "(//div[.//h2[contains(normalize-space(),'Tạo tài khoản mới')]]//button[.//*[local-name()='svg' and contains(@class,'lucide-x')]])[last()]";

    private final BaseElement labelRegisterPopupTitle;
    private final Button buttonRegisterPopupClose;
    private final TextBox textBoxRegisterPopupName;
    private final TextBox textBoxRegisterPopupEmail;
    private final TextBox textBoxRegisterPopupPassword;
    private final Button buttonRegisterPopupSubmit;
    private final Button buttonRegisterPopupGitHub;
    private final Button buttonRegisterPopupGoogle;
    private final Button buttonRegisterPopupLoginLink;
    private final BaseElement labelLoginPopupTitle;
    private final Button buttonLoginPopupClose;
    private final Button buttonLoginPopupGitHub;
    private final Button buttonLoginPopupGoogle;
    private final TextBox textBoxLoginPopupEmail;
    private final TextBox textBoxLoginPopupPassword;
    private final Button buttonLoginPopupSubmit;
    private final Button buttonLoginPopupForgotPassword;
    private final Button buttonLoginPopupSignUpLink;

    public AuthPopupComponent(Page page) {
        this(
                page,
                XPATH_REGISTER_POPUP_TITLE,
                XPATH_REGISTER_POPUP_BUTTON_CLOSE,
                XPATH_REGISTER_POPUP_INPUT_NAME,
                XPATH_REGISTER_POPUP_INPUT_EMAIL,
                XPATH_REGISTER_POPUP_INPUT_PASSWORD,
                XPATH_REGISTER_POPUP_BUTTON_SUBMIT,
                XPATH_REGISTER_POPUP_BUTTON_GITHUB,
                XPATH_REGISTER_POPUP_BUTTON_GOOGLE,
                XPATH_REGISTER_POPUP_BUTTON_LOGIN_LINK
        );
    }

    public static AuthPopupComponent vietnamese(Page page) {
        return new AuthPopupComponent(
                page,
                XPATH_VI_AUTH_POPUP_TITLE,
                XPATH_VI_AUTH_POPUP_BUTTON_CLOSE,
                XPATH_VI_AUTH_POPUP_INPUT_NAME,
                XPATH_VI_AUTH_POPUP_INPUT_EMAIL,
                XPATH_VI_AUTH_POPUP_INPUT_PASSWORD,
                XPATH_VI_AUTH_POPUP_BUTTON_SIGNUP,
                XPATH_VI_AUTH_POPUP_BUTTON_GITHUB,
                XPATH_VI_AUTH_POPUP_BUTTON_GOOGLE,
                XPATH_REGISTER_POPUP_BUTTON_LOGIN_LINK
        );
    }

    private AuthPopupComponent(
            Page page,
            String titleLocator,
            String closeButtonLocator,
            String nameInputLocator,
            String emailInputLocator,
            String passwordInputLocator,
            String signUpButtonLocator,
            String gitHubButtonLocator,
            String googleButtonLocator,
            String loginLinkLocator) {
        this.labelRegisterPopupTitle = new BaseElement(page.locator(titleLocator), "lbl_RegisterPopup_Title");
        this.buttonRegisterPopupClose = new Button(page.locator(closeButtonLocator), "btn_RegisterPopup_Close");
        this.textBoxRegisterPopupName = new TextBox(page.locator(nameInputLocator), "txt_RegisterPopup_Name");
        this.textBoxRegisterPopupEmail = new TextBox(page.locator(emailInputLocator), "txt_RegisterPopup_Email");
        this.textBoxRegisterPopupPassword = new TextBox(page.locator(passwordInputLocator), "txt_RegisterPopup_Password");
        this.buttonRegisterPopupSubmit = new Button(page.locator(signUpButtonLocator), "btn_RegisterPopup_Submit");
        this.buttonRegisterPopupGitHub = new Button(page.locator(gitHubButtonLocator), "btn_RegisterPopup_GitHub");
        this.buttonRegisterPopupGoogle = new Button(page.locator(googleButtonLocator), "btn_RegisterPopup_Google");
        this.buttonRegisterPopupLoginLink = new Button(page.locator(loginLinkLocator), "btn_RegisterPopup_LoginLink");
        this.labelLoginPopupTitle = new BaseElement(page.locator(XPATH_LOGIN_POPUP_TITLE), "lbl_LoginPopup_Title");
        this.buttonLoginPopupClose = new Button(page.locator(XPATH_LOGIN_POPUP_BUTTON_CLOSE), "btn_LoginPopup_Close");
        this.buttonLoginPopupGitHub = new Button(page.locator(XPATH_LOGIN_POPUP_BUTTON_GITHUB), "btn_LoginPopup_GitHub");
        this.buttonLoginPopupGoogle = new Button(page.locator(XPATH_LOGIN_POPUP_BUTTON_GOOGLE), "btn_LoginPopup_Google");
        this.textBoxLoginPopupEmail = new TextBox(page.locator(XPATH_LOGIN_POPUP_INPUT_EMAIL), "txt_LoginPopup_Email");
        this.textBoxLoginPopupPassword = new TextBox(page.locator(XPATH_LOGIN_POPUP_INPUT_PASSWORD), "txt_LoginPopup_Password");
        this.buttonLoginPopupSubmit = new Button(page.locator(XPATH_LOGIN_POPUP_BUTTON_SUBMIT), "btn_LoginPopup_Submit");
        this.buttonLoginPopupForgotPassword = new Button(page.locator(XPATH_LOGIN_POPUP_BUTTON_FORGOT_PASSWORD), "btn_LoginPopup_ForgotPassword");
        this.buttonLoginPopupSignUpLink = new Button(page.locator(XPATH_LOGIN_POPUP_BUTTON_SIGNUP_LINK), "btn_LoginPopup_SignUpLink");
    }

    public void verifyAuthPopupDisplayed() {
        verifyRegisterPopupDisplayed();
    }

    public void verifyAuthPopupFormDisplayed() {
        verifyRegisterPopupFormDisplayed();
    }

    public void verifyRegisterPopupDisplayed() {
        LOGGER.info("[ACTION] Verify register popup displayed");
        verifyElementDisplayed(labelRegisterPopupTitle);
        verifyElementDisplayed(buttonRegisterPopupGitHub);
        verifyElementDisplayed(buttonRegisterPopupGoogle);
        LOGGER.info("[ACTION] Verify register popup displayed completed");
    }

    public void verifyRegisterPopupFormDisplayed() {
        LOGGER.info("[ACTION] Verify register popup form displayed");
        verifyElementDisplayed(textBoxRegisterPopupName);
        verifyElementDisplayed(textBoxRegisterPopupEmail);
        verifyElementDisplayed(textBoxRegisterPopupPassword);
        verifyElementDisplayed(buttonRegisterPopupSubmit);
        LOGGER.info("[ACTION] Verify register popup form displayed completed");
    }

    public void fillName(String name) {
        fillRegisterName(name);
    }

    public void fillEmail(String email) {
        fillRegisterEmail(email);
    }

    public void fillPassword(String password) {
        fillRegisterPassword(password);
    }

    public void clickSignUp() {
        clickRegisterSubmit();
    }

    public void clickClose() {
        clickRegisterClose();
    }

    public void fillRegisterName(String name) {
        LOGGER.info("[ACTION] Fill register popup name");
        textBoxRegisterPopupName.clearAndFill(name);
        LOGGER.info("[ACTION] Fill register popup name completed");
    }

    public void fillRegisterEmail(String email) {
        LOGGER.info("[ACTION] Fill register popup email");
        textBoxRegisterPopupEmail.clearAndFill(email);
        LOGGER.info("[ACTION] Fill register popup email completed");
    }

    public void fillRegisterPassword(String password) {
        LOGGER.info("[ACTION] Fill register popup password");
        textBoxRegisterPopupPassword.clearAndFill(password);
        LOGGER.info("[ACTION] Fill register popup password completed");
    }

    public void clickRegisterSubmit() {
        LOGGER.info("[ACTION] Click register popup Sign Up button");
        buttonRegisterPopupSubmit.clickButton();
        LOGGER.info("[ACTION] Click register popup Sign Up button completed");
    }

    public void clickSignUpWithGoogle() {
        LOGGER.info("[ACTION] Click register popup Sign up with Google button");
        buttonRegisterPopupGoogle.clickButton();
        LOGGER.info("[ACTION] Click register popup Sign up with Google button completed");
    }

    public void clickSignUpWithGitHub() {
        LOGGER.info("[ACTION] Click register popup Sign up with GitHub button");
        buttonRegisterPopupGitHub.clickButton();
        LOGGER.info("[ACTION] Click register popup Sign up with GitHub button completed");
    }

    public void clickLoginLink() {
        LOGGER.info("[ACTION] Click register popup Log In link");
        buttonRegisterPopupLoginLink.clickButton();
        LOGGER.info("[ACTION] Click register popup Log In link completed");
    }

    public void clickRegisterClose() {
        LOGGER.info("[ACTION] Click register popup close button");
        buttonRegisterPopupClose.clickButton();
        LOGGER.info("[ACTION] Click register popup close button completed");
    }

    public void verifyLoginPopupDisplayed() {
        LOGGER.info("[ACTION] Verify login popup displayed");
        verifyElementDisplayed(labelLoginPopupTitle);
        verifyElementDisplayed(buttonLoginPopupGitHub);
        verifyElementDisplayed(buttonLoginPopupGoogle);
        LOGGER.info("[ACTION] Verify login popup displayed completed");
    }

    public void verifyLoginPopupFormDisplayed() {
        LOGGER.info("[ACTION] Verify login popup form displayed");
        verifyElementDisplayed(textBoxLoginPopupEmail);
        verifyElementDisplayed(textBoxLoginPopupPassword);
        verifyElementDisplayed(buttonLoginPopupSubmit);
        LOGGER.info("[ACTION] Verify login popup form displayed completed");
    }

    public void fillLoginEmail(String email) {
        LOGGER.info("[ACTION] Fill login popup email");
        textBoxLoginPopupEmail.clearAndFill(email);
        LOGGER.info("[ACTION] Fill login popup email completed");
    }

    public void fillLoginPassword(String password) {
        LOGGER.info("[ACTION] Fill login popup password");
        textBoxLoginPopupPassword.clearAndFill(password);
        LOGGER.info("[ACTION] Fill login popup password completed");
    }

    public void clickLoginSubmit() {
        LOGGER.info("[ACTION] Click login popup Log In button");
        buttonLoginPopupSubmit.clickButton();
        LOGGER.info("[ACTION] Click login popup Log In button completed");
    }

    public void clickLoginWithGoogle() {
        LOGGER.info("[ACTION] Click login popup Log in with Google button");
        buttonLoginPopupGoogle.clickButton();
        LOGGER.info("[ACTION] Click login popup Log in with Google button completed");
    }

    public void clickLoginWithGitHub() {
        LOGGER.info("[ACTION] Click login popup Log in with GitHub button");
        buttonLoginPopupGitHub.clickButton();
        LOGGER.info("[ACTION] Click login popup Log in with GitHub button completed");
    }

    public void clickForgotPassword() {
        LOGGER.info("[ACTION] Click login popup Forgot password link");
        buttonLoginPopupForgotPassword.clickButton();
        LOGGER.info("[ACTION] Click login popup Forgot password link completed");
    }

    public void clickLoginClose() {
        LOGGER.info("[ACTION] Click login popup close button");
        buttonLoginPopupClose.clickButton();
        LOGGER.info("[ACTION] Click login popup close button completed");
    }

    public void clickSignUpLink() {
        LOGGER.info("[ACTION] Click login popup Sign Up link");
        buttonLoginPopupSignUpLink.clickButton();
        LOGGER.info("[ACTION] Click login popup Sign Up link completed");
    }

    private void verifyElementDisplayed(BaseElement element) {
        element.scrollIntoView();
        element.shouldBeVisible();
    }
}
