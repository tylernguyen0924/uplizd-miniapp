package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HauseyHomePage;
import pages.HauseyPricing;
import pages.component.HeaderComponent;
import tests.base.BaseTest;

public class PricingTest extends BaseTest {

    private HauseyHomePage homePage;
    private HeaderComponent header;
    private HauseyPricing pricing;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HauseyHomePage(page);
        header = new HeaderComponent(page);
        pricing = header.pricing();
        homePage.openHomePage();
    }

    @Test
    public void pricing_HeaderNav_navigatesToPricingPage() {
        // Act
        header.clickNavPricing();

        // Assert
        pricing.verifyPricingPageLoaded();
        pricing.verifyPricingHeadingVisible();
    }

    @Test
    public void pricing_SubscriptionPlans_allSixPlansVisible() {
        // Arrange
        header.clickNavPricing();
        pricing.verifyPricingPageLoaded();

        // Assert
        pricing.verifyAllSubscriptionPlansVisible();
    }

    @Test
    public void pricing_PayPerUsePacks_allPacksVisible() {
        // Arrange
        header.clickNavPricing();
        pricing.verifyPricingPageLoaded();

        // Assert
        pricing.verifyPayPerUsePacksVisible();
    }
}
