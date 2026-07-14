package tests;

import core.config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HauseyHomePage;
import pages.HauseyWorkspace;
import pages.component.AuthPopupComponent;
import pages.component.HeaderComponent;
import tests.base.BaseTest;

public class E2ETest extends BaseTest {

    private HauseyHomePage homePage;
    private HeaderComponent header;
    private AuthPopupComponent authPopup;
    private HauseyWorkspace workspace;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HauseyHomePage(page);
        header = new HeaderComponent(page);
        authPopup = new AuthPopupComponent(page);
        workspace = new HauseyWorkspace(page);
    }

    @Test
    public void e2e_Login_FromHeader_WithValidCredentials() {
        // Arrange
        String email = ConfigReader.get("LOGIN_EMAIL");
        String password = ConfigReader.get("LOGIN_PASSWORD");
        Assert.assertNotNull(email, "LOGIN_EMAIL must be configured for the selected environment.");
        Assert.assertFalse(email.isBlank(), "LOGIN_EMAIL must not be blank for the selected environment.");
        Assert.assertNotNull(password, "LOGIN_PASSWORD must be configured for the selected environment.");
        Assert.assertFalse(password.isBlank(), "LOGIN_PASSWORD must not be blank for the selected environment.");

        // Act - Login
        homePage.openHomePage();
        header.clickSignIn();
        authPopup.verifyLoginPageFormDisplayed();

        // Act
        authPopup.loginWithCredentials(email, password);

        // Assert - Login success
        authPopup.verifyWelcomeBackDisplayed();

        // Act - Create new design
        workspace.clickStartNewDesign();
        workspace.uploadDesignImage(HauseyWorkspace.DEFAULT_UPLOAD_IMAGE_NAME);
        workspace.waitForImageUploadSuccess();
        workspace.enableMlsSaferMode();
        workspace.clickGenerateLuxuryStyles();

        // Assert - Design generation complete
        workspace.waitForDesignComplete();
    }
}
