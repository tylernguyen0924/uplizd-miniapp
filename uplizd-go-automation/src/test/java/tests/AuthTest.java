package tests;

import core.config.ConfigReader;
import flows.auth.AuthFlow;
import handlers.email.MaildropHandler;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.base.BaseTest;

import java.time.Instant;

public class AuthTest extends BaseTest {

    @Test
    public void auth_Register_NewAccount_WithValidData() {
        // Arrange
        long timestamp = System.currentTimeMillis() / 1000;
        String name = "QAQC Autotest " + timestamp;
        String email = "qaqc_automation_" + timestamp + "@maildrop.cc";
        String password = ConfigReader.get("REGISTER_PASSWORD");
        Assert.assertNotNull(password, "REGISTER_PASSWORD must be configured for the selected environment.");
        Assert.assertFalse(password.isBlank(), "REGISTER_PASSWORD must not be blank for the selected environment.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.openRegisterPopup();

        // Assert
        authFlow.verifyRegisterPopupDisplayed();
        authFlow.verifyRegisterPopupFormDisplayed();

        // Act
        authFlow.registerNewAccount(name, email, password);
    }

    @Test
    public void auth_Login_WithValidCredentials() {
        // Arrange
        String email = ConfigReader.get("LOGIN_EMAIL");
        String password = ConfigReader.get("LOGIN_PASSWORD");
        Assert.assertNotNull(email, "LOGIN_EMAIL must be configured for pre_staging.");
        Assert.assertFalse(email.isBlank(), "LOGIN_EMAIL must not be blank for pre_staging.");
        Assert.assertNotNull(password, "LOGIN_PASSWORD must be configured for pre_staging.");
        Assert.assertFalse(password.isBlank(), "LOGIN_PASSWORD must not be blank for pre_staging.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.openLoginPopupFromRegister();

        // Assert
        authFlow.verifyLoginPopupDisplayed();
        authFlow.verifyLoginPopupFormDisplayed();

        // Act
        authFlow.loginWithCredentials(email, password);
    }

    @Test
    public void auth_Register_FromHeaderVerifyStudentStatus_WithValidData() {
        // Arrange
        long timestamp = System.currentTimeMillis() / 1000;
        String name = "QAQC Autotest " + timestamp;
        String email = "qaqc_automation_" + timestamp + "@maildrop.cc";
        String password = ConfigReader.get("REGISTER_PASSWORD");
        Assert.assertNotNull(password, "REGISTER_PASSWORD must be configured for the selected environment.");
        Assert.assertFalse(password.isBlank(), "REGISTER_PASSWORD must not be blank for the selected environment.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.openRegisterPopupFromHeaderVerifyStudentStatus();

        // Assert
        authFlow.verifyRegisterPopupDisplayed();
        authFlow.verifyRegisterPopupFormDisplayed();

        // Act
        authFlow.registerNewAccount(name, email, password);
    }

    @Test
    public void auth_Login_FromHeaderVerifyStudentStatus_WithValidCredentials() {
        // Arrange
        String email = ConfigReader.get("LOGIN_EMAIL");
        String password = ConfigReader.get("LOGIN_PASSWORD");
        Assert.assertNotNull(email, "LOGIN_EMAIL must be configured for pre_staging.");
        Assert.assertFalse(email.isBlank(), "LOGIN_EMAIL must not be blank for pre_staging.");
        Assert.assertNotNull(password, "LOGIN_PASSWORD must be configured for pre_staging.");
        Assert.assertFalse(password.isBlank(), "LOGIN_PASSWORD must not be blank for pre_staging.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.openLoginPopupFromHeaderVerifyStudentStatus();

        // Assert
        authFlow.verifyLoginPopupDisplayed();
        authFlow.verifyLoginPopupFormDisplayed();

        // Act
        authFlow.loginWithCredentials(email, password);
    }

    @Test
    public void auth_ForgotPassword_RequestOtpAndVerify() {
        // Arrange
        String email = ConfigReader.get("FORGOT_PASSWORD_EMAIL");
        String newPassword = ConfigReader.get("FORGOT_PASSWORD_NEW_PASSWORD");
        Assert.assertNotNull(email, "FORGOT_PASSWORD_EMAIL must be configured for pre_staging.");
        Assert.assertFalse(email.isBlank(), "FORGOT_PASSWORD_EMAIL must not be blank for pre_staging.");
        Assert.assertNotNull(newPassword, "FORGOT_PASSWORD_NEW_PASSWORD must be configured for pre_staging.");
        Assert.assertFalse(newPassword.isBlank(), "FORGOT_PASSWORD_NEW_PASSWORD must not be blank for pre_staging.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.openForgotPasswordPopup();

        // Assert
        authFlow.verifyForgotPasswordPopupDisplayed();
        authFlow.verifyForgotPasswordFormDisplayed();

        // Act
        authFlow.fillForgotPasswordEmail(email);
        Instant otpRequestedAfter = Instant.now();
        authFlow.clickResetPassword();
        String otp = MaildropHandler.fetchOtpFromMaildrop(page, email, otpRequestedAfter);
        authFlow.enterOtpCode(otp);
        authFlow.clickVerifyOtp();

        // Assert
        authFlow.verifyCreatePasswordPopupDisplayed();
        authFlow.verifyCreatePasswordFormDisplayed();

        // Act
        authFlow.resetPassword(newPassword);
    }

    @Test
    public void auth_Login_WithGoogle() {
        // Arrange
        String email = ConfigReader.get("GOOGLE_EMAIL");
        String password = ConfigReader.get("GOOGLE_PASSWORD");
        Assert.assertNotNull(email, "GOOGLE_EMAIL must be configured for the selected env.");
        Assert.assertFalse(email.isBlank(), "GOOGLE_EMAIL must not be blank for the selected env.");
        Assert.assertNotNull(password, "GOOGLE_PASSWORD must be configured for the selected env.");
        Assert.assertFalse(password.isBlank(), "GOOGLE_PASSWORD must not be blank for the selected env.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.openRegisterPopup();
        authFlow.loginWithGoogle(email, password);
    }

    @Test
    public void auth_Login_WithGoogle_FromLoginPopup() {
        // Arrange
        String email = ConfigReader.get("GOOGLE_EMAIL");
        String password = ConfigReader.get("GOOGLE_PASSWORD");
        Assert.assertNotNull(email, "GOOGLE_EMAIL must be configured for the selected env.");
        Assert.assertFalse(email.isBlank(), "GOOGLE_EMAIL must not be blank for the selected env.");
        Assert.assertNotNull(password, "GOOGLE_PASSWORD must be configured for the selected env.");
        Assert.assertFalse(password.isBlank(), "GOOGLE_PASSWORD must not be blank for the selected env.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.openLoginPopupFromRegister();
        authFlow.loginWithGoogleFromLoginPopup(email, password);
    }

    @Test
    public void auth_Login_WithGitHub() {
        // Arrange
        String email = ConfigReader.get("GITHUB_EMAIL");
        String password = ConfigReader.get("GITHUB_PASSWORD");
        Assert.assertNotNull(email, "GITHUB_EMAIL must be configured for the selected env.");
        Assert.assertFalse(email.isBlank(), "GITHUB_EMAIL must not be blank for the selected env.");
        Assert.assertNotNull(password, "GITHUB_PASSWORD must be configured for the selected env.");
        Assert.assertFalse(password.isBlank(), "GITHUB_PASSWORD must not be blank for the selected env.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.loginWithGitHubFromHomePage(email, password);
    }

    @Test
    public void auth_Login_WithGitHub_FromLoginPopup() {
        // Arrange
        String email = ConfigReader.get("GITHUB_EMAIL");
        String password = ConfigReader.get("GITHUB_PASSWORD");
        Assert.assertNotNull(email, "GITHUB_EMAIL must be configured for the selected env.");
        Assert.assertFalse(email.isBlank(), "GITHUB_EMAIL must not be blank for the selected env.");
        Assert.assertNotNull(password, "GITHUB_PASSWORD must be configured for the selected env.");
        Assert.assertFalse(password.isBlank(), "GITHUB_PASSWORD must not be blank for the selected env.");
        AuthFlow authFlow = new AuthFlow(page);

        // Act
        authFlow.openLoginPopupFromRegister();
        authFlow.loginWithGitHubFromLoginPopup(email, password);
    }
}
