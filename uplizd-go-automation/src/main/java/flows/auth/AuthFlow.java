package flows.auth;

import com.microsoft.playwright.Page;
import handlers.oauth.GitHubOAuthHandler;
import handlers.oauth.GoogleOAuthHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.HomePage;
import pages.component.AuthPopupComponent;
import pages.component.ForgotPasswordPopupComponent;
import pages.component.HeaderComponent;

public class AuthFlow {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthFlow.class);

    private final HomePage homePage;
    private final AuthPopupComponent authPopup;
    private final ForgotPasswordPopupComponent forgotPasswordPopup;
    private final HeaderComponent headerComponent;
    private final Page page;

    public AuthFlow(Page page) {
        this.page = page;
        this.homePage = new HomePage(page);
        this.authPopup = new AuthPopupComponent(page);
        this.forgotPasswordPopup = new ForgotPasswordPopupComponent(page);
        this.headerComponent = new HeaderComponent(page);
    }

    public void openRegisterPopup() {
        LOGGER.info("[ACTION] Open register popup from home page");
        homePage.openHomePage();
        homePage.clickActivateFreeAccount();
        LOGGER.info("[ACTION] Open register popup from home page completed");
    }

    public void openRegisterPopupFromHeaderVerifyStudentStatus() {
        LOGGER.info("[ACTION] Open register popup from Header Verify Student Status button");
        homePage.openHomePage();
        headerComponent.clickVerifyStudentStatus();
        LOGGER.info("[ACTION] Open register popup from Header Verify Student Status button completed");
    }

    public void verifyRegisterPopupDisplayed() {
        LOGGER.info("[ACTION] Verify register popup displayed");
        authPopup.verifyRegisterPopupDisplayed();
        LOGGER.info("[ACTION] Verify register popup displayed completed");
    }

    public void verifyRegisterPopupFormDisplayed() {
        LOGGER.info("[ACTION] Verify register popup form displayed");
        authPopup.verifyRegisterPopupFormDisplayed();
        LOGGER.info("[ACTION] Verify register popup form displayed completed");
    }

    public void registerNewAccount(String name, String email, String password) {
        LOGGER.info("[ACTION] Register new account with generated email: {}", email);
        authPopup.fillRegisterName(name);
        authPopup.fillRegisterEmail(email);
        authPopup.fillRegisterPassword(password);
        authPopup.clickRegisterSubmit();
        LOGGER.info("[ACTION] Register new account completed");
    }

    public void closeRegisterPopup() {
        LOGGER.info("[ACTION] Close register popup");
        authPopup.clickClose();
        LOGGER.info("[ACTION] Close register popup completed");
    }

    public void openLoginPopupFromRegister() {
        LOGGER.info("[ACTION] Open login popup from register popup");
        openRegisterPopup();
        authPopup.clickLoginLink();
        LOGGER.info("[ACTION] Open login popup from register popup completed");
    }

    public void openLoginPopupFromHeaderVerifyStudentStatus() {
        LOGGER.info("[ACTION] Open login popup from Header Verify Student Status button");
        openRegisterPopupFromHeaderVerifyStudentStatus();
        authPopup.clickLoginLink();
        LOGGER.info("[ACTION] Open login popup from Header Verify Student Status button completed");
    }

    public void verifyLoginPopupDisplayed() {
        LOGGER.info("[ACTION] Verify login popup displayed");
        authPopup.verifyLoginPopupDisplayed();
        LOGGER.info("[ACTION] Verify login popup displayed completed");
    }

    public void verifyLoginPopupFormDisplayed() {
        LOGGER.info("[ACTION] Verify login popup form displayed");
        authPopup.verifyLoginPopupFormDisplayed();
        LOGGER.info("[ACTION] Verify login popup form displayed completed");
    }

    public void loginWithCredentials(String email, String password) {
        LOGGER.info("[ACTION] Login with configured email: {}", email);
        authPopup.fillLoginEmail(email);
        authPopup.fillLoginPassword(password);
        authPopup.clickLoginSubmit();
        LOGGER.info("[ACTION] Login with configured email completed");
    }

    public void closeLoginPopup() {
        LOGGER.info("[ACTION] Close login popup");
        authPopup.clickLoginClose();
        LOGGER.info("[ACTION] Close login popup completed");
    }

    public void openForgotPasswordPopup() {
        LOGGER.info("[ACTION] Open forgot password popup from login popup");
        openLoginPopupFromRegister();
        authPopup.clickForgotPassword();
        LOGGER.info("[ACTION] Open forgot password popup from login popup completed");
    }

    public void verifyForgotPasswordPopupDisplayed() {
        LOGGER.info("[ACTION] Verify forgot password popup displayed");
        forgotPasswordPopup.verifyForgotPasswordPopupDisplayed();
        LOGGER.info("[ACTION] Verify forgot password popup displayed completed");
    }

    public void verifyForgotPasswordFormDisplayed() {
        LOGGER.info("[ACTION] Verify forgot password form displayed");
        forgotPasswordPopup.verifyForgotPasswordFormDisplayed();
        LOGGER.info("[ACTION] Verify forgot password form displayed completed");
    }

    public void fillForgotPasswordEmail(String email) {
        LOGGER.info("[ACTION] Fill forgot password email: {}", email);
        forgotPasswordPopup.fillForgotEmail(email);
        LOGGER.info("[ACTION] Fill forgot password email completed");
    }

    public void clickResetPassword() {
        LOGGER.info("[ACTION] Click forgot password Reset Password button");
        forgotPasswordPopup.clickResetPassword();
        LOGGER.info("[ACTION] Click forgot password Reset Password button completed");
    }

    public void enterOtpCode(String otp) {
        LOGGER.info("[ACTION] Enter forgot password OTP code");
        forgotPasswordPopup.enterOtpCode(otp);
        LOGGER.info("[ACTION] Enter forgot password OTP code completed");
    }

    public void clickVerifyOtp() {
        LOGGER.info("[ACTION] Click forgot password OTP Verify button");
        forgotPasswordPopup.clickVerify();
        LOGGER.info("[ACTION] Click forgot password OTP Verify button completed");
    }

    public void verifyCreatePasswordPopupDisplayed() {
        LOGGER.info("[ACTION] Verify create new password popup displayed");
        forgotPasswordPopup.verifyCreatePasswordPopupDisplayed();
        LOGGER.info("[ACTION] Verify create new password popup displayed completed");
    }

    public void verifyCreatePasswordFormDisplayed() {
        LOGGER.info("[ACTION] Verify create new password form displayed");
        forgotPasswordPopup.verifyCreatePasswordFormDisplayed();
        LOGGER.info("[ACTION] Verify create new password form displayed completed");
    }

    public void resetPassword(String newPassword) {
        LOGGER.info("[ACTION] Reset password with configured new password");
        forgotPasswordPopup.fillNewPassword(newPassword);
        forgotPasswordPopup.fillConfirmNewPassword(newPassword);
        forgotPasswordPopup.clickResetNewPassword();
        LOGGER.info("[ACTION] Reset password with configured new password completed");
    }

    public void loginWithGoogle(String email, String password) {
        LOGGER.info("[ACTION] Login with Google OAuth email: {}", email);
        GoogleOAuthHandler.signIn(page, authPopup::clickSignUpWithGoogle, email, password);
        LOGGER.info("[ACTION] Login with Google OAuth completed");
    }

    public void loginWithGoogleFromLoginPopup(String email, String password) {
        LOGGER.info("[ACTION] Login with Google OAuth from login popup email: {}", email);
        GoogleOAuthHandler.signIn(page, authPopup::clickLoginWithGoogle, email, password);
        LOGGER.info("[ACTION] Login with Google OAuth from login popup completed");
    }

    public void loginWithGitHub(String email, String password) {
        LOGGER.info("[ACTION] Login with GitHub OAuth email: {}", email);
        GitHubOAuthHandler.signIn(page, authPopup::clickSignUpWithGitHub, email, password);
        LOGGER.info("[ACTION] Login with GitHub OAuth completed");
    }

    public void loginWithGitHubFromHomePage(String email, String password) {
        LOGGER.info("[ACTION] Login with GitHub OAuth from home page email: {}", email);
        homePage.openHomePage();
        GitHubOAuthHandler.signIn(page, homePage::clickContinueWithGithub, email, password);
        LOGGER.info("[ACTION] Login with GitHub OAuth from home page completed");
    }

    public void loginWithGitHubFromLoginPopup(String email, String password) {
        LOGGER.info("[ACTION] Login with GitHub OAuth from login popup email: {}", email);
        GitHubOAuthHandler.signIn(page, authPopup::clickLoginWithGitHub, email, password);
        LOGGER.info("[ACTION] Login with GitHub OAuth from login popup completed");
    }
}
