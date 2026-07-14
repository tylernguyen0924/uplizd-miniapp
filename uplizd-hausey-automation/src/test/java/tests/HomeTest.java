package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HauseyHomePage;
import tests.base.BaseTest;

public class HomeTest extends BaseTest {

    private HauseyHomePage homePage;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HauseyHomePage(page);
    }

    @Test
    public void home_HealthCheck() {
        // Arrange
        homePage.openHomePage();

        // Act
        // No extra user action is required for the initial health check.

        // Assert
        homePage.verifyHomePageLoaded();
        page.pause();
    }
}
