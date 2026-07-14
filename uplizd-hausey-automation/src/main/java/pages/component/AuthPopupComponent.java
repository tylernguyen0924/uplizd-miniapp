package pages.component;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.Link;
import core.elements.TextBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuthPopupComponent {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthPopupComponent.class);

    private static final String TEXT_WELCOME_BACK = "Welcome back";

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
    private final TextBox textBoxLoginEmail;
    private final TextBox textBoxLoginPassword;
    private final Button buttonLoginSubmit;
    private final Button buttonLoginGoogle;
    private final Link linkForgotPassword;
    private final Link linkSignUp;
    private final BaseElement labelWelcomeBack;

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
        this.textBoxLoginEmail = new TextBox(
                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email")),
                "txt_LoginPage_Email");
        this.textBoxLoginPassword = new TextBox(
                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")),
                "txt_LoginPage_Password");
        this.buttonLoginSubmit = new Button(
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")),
                "btn_LoginPage_SignIn");
        this.buttonLoginGoogle = new Button(
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue with Google")),
                "btn_LoginPage_Google");
        this.linkForgotPassword = new Link(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Forgot your password?")),
                "lnk_LoginPage_ForgotPassword");
        this.linkSignUp = new Link(
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Sign up")),
                "lnk_LoginPage_SignUp");
        this.labelWelcomeBack = new BaseElement(page.getByText(TEXT_WELCOME_BACK), "lbl_LoginSuccess_WelcomeBack");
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

    public void verifyLoginPageDisplayed() {
        LOGGER.info("[ACTION] Verify login page displayed");
        verifyElementDisplayed(textBoxLoginEmail);
        verifyElementDisplayed(textBoxLoginPassword);
        verifyElementDisplayed(buttonLoginSubmit);
        verifyElementDisplayed(buttonLoginGoogle);
        LOGGER.info("[ACTION] Verify login page displayed completed");
    }

    public void verifyLoginPopupDisplayed() {
        verifyLoginPageDisplayed();
    }

    public void verifyLoginPageFormDisplayed() {
        LOGGER.info("[ACTION] Verify login page form displayed");
        verifyElementDisplayed(textBoxLoginEmail);
        verifyElementDisplayed(textBoxLoginPassword);
        verifyElementDisplayed(buttonLoginSubmit);
        LOGGER.info("[ACTION] Verify login page form displayed completed");
    }

    public void verifyLoginPopupFormDisplayed() {
        verifyLoginPageFormDisplayed();
    }

    public void fillLoginEmail(String email) {
        LOGGER.info("[ACTION] Fill login page email");
        textBoxLoginEmail.click();
        textBoxLoginEmail.clearAndFill(email);
        LOGGER.info("[ACTION] Fill login page email completed");
    }

    public void fillLoginPassword(String password) {
        LOGGER.info("[ACTION] Fill login page password");
        textBoxLoginPassword.clearAndFill(password);
        LOGGER.info("[ACTION] Fill login page password completed");
    }

    public void clickLoginSubmit() {
        LOGGER.info("[ACTION] Click login page Sign in button");
        buttonLoginSubmit.clickButton();
        LOGGER.info("[ACTION] Click login page Sign in button completed");
    }

    public void loginWithCredentials(String email, String password) {
        LOGGER.info("[ACTION] Login with email: {}", email);
        fillLoginEmail(email);
        fillLoginPassword(password);
        clickLoginSubmit();
        LOGGER.info("[ACTION] Login with email completed");
    }

    public void verifyWelcomeBackDisplayed() {
        LOGGER.info("[ACTION] Verify Welcome back message displayed");
        verifyElementDisplayed(labelWelcomeBack);
        LOGGER.info("[ACTION] Verify Welcome back message displayed completed");
    }

    public void verifyLoginSuccess() {
        verifyWelcomeBackDisplayed();
    }

    public void clickLoginWithGoogle() {
        LOGGER.info("[ACTION] Click login page Continue with Google button");
        buttonLoginGoogle.clickButton();
        LOGGER.info("[ACTION] Click login page Continue with Google button completed");
    }

    public void clickForgotPassword() {
        LOGGER.info("[ACTION] Click login page Forgot your password link");
        linkForgotPassword.clickLink();
        LOGGER.info("[ACTION] Click login page Forgot your password link completed");
    }

    public void clickSignUpLink() {
        LOGGER.info("[ACTION] Click login page Sign up link");
        linkSignUp.clickLink();
        LOGGER.info("[ACTION] Click login page Sign up link completed");
    }

    private void verifyElementDisplayed(BaseElement element) {
        element.scrollIntoView();
        element.shouldBeVisible();
    }
}
