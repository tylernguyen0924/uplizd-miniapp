package tests;

import core.constants.UnicornUrlConstants;
import core.config.EnvironmentConfig;
import core.data.ContactInfo;
import core.data.ContactInfoReader;
import handlers.popup.NewTabHandler;
import handlers.popup.UnicornNewTabVerificationHandler;
import org.testng.annotations.Test;
import pages.UnicornBlogsPage;
import pages.UnicornHomePage;
import pages.component.ContactFormComponent;
import pages.component.FooterComponent;
import pages.component.HeaderComponent;
import pages.component.WebinarModalComponent;
import tests.base.BaseTest;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UnicornHomeTest extends BaseTest {

    @Test
    public void UnicornHome_HealthCheck() {
        UnicornHomePage homePage = new UnicornHomePage(page);

        homePage.openHomePage();
        homePage.verifyHomePageLoaded();
    }

    @Test
    public void UnicornHome_SmokeTest() {
        UnicornHomePage homePage = new UnicornHomePage(page);

        homePage.openHomePage();
        homePage.verifyHeroSectionDisplayed();
        homePage.verifyHeroCardsDisplayed();
        homePage.verifyHeroButtonsDisplayed();
        homePage.verifyInfoSectionDisplayed();
        homePage.verifyInfoImageDisplayed();
        homePage.verifyOfferCardsDisplayed();
        homePage.verifyBuiltForSectionDisplayed();
        homePage.verifyPricingTableDisplayed();
        homePage.verifyPricePromiseSectionDisplayed();
        homePage.verifyCoreValuesSectionDisplayed();
        homePage.verifyAgentsSectionDisplayed();
        homePage.verifyCtaSectionDisplayed();
        homePage.verifyContactFormDisplayed();
    }

    @Test
    public void UnicornHome_HeaderNavTest() {
        UnicornHomePage homePage = new UnicornHomePage(page);
        HeaderComponent header = new HeaderComponent(page);

        homePage.openHomePage();
        header.clickLogo();
        homePage.verifyHomePageLoaded();

        header.clickNavAbout();
        homePage.verifyInfoSectionInView();

        header.clickNavWhoWeBuildFor();
        homePage.verifyBuiltForSectionInView();

        header.clickNavPricing();
        homePage.verifyPricingSectionInView();

        header.clickNavAIAgents();
        homePage.verifyAgentsBadgeInView();

        header.clickNavBlogs();
        UnicornBlogsPage blogsPage = new UnicornBlogsPage(page);
        blogsPage.verifyBlogsPageLoaded();
        blogsPage.verifyBlogsHeroDisplayed();

        homePage.openHomePage();
        header.clickContactUs();
        homePage.verifyCtaSectionInView();
    }

    @Test
    public void UnicornHome_FooterNavTest() {
        UnicornHomePage homePage = new UnicornHomePage(page);
        FooterComponent footer = new FooterComponent(page);

        homePage.openHomePage();
        footer.verifyFooterLinksDisplayed();

        NewTabHandler.openVerifyAndClose(
                page,
                footer::clickLicensing,
                UnicornUrlConstants.LICENSING_PAGE,
                UnicornNewTabVerificationHandler::verifyLicensingTab
        );

        NewTabHandler.openVerifyAndClose(
                page,
                footer::clickPrivacyPolicy,
                UnicornUrlConstants.PRIVACY_POLICY_PAGE,
                UnicornNewTabVerificationHandler::verifyPrivacyPolicyTab
        );
    }

    @Test
    public void UnicornHome_HeroCTATest() {
        UnicornHomePage homePage = new UnicornHomePage(page);

        homePage.openHomePage();

        NewTabHandler.openVerifyAndClose(
                page,
                homePage::clickExploreUplizd,
                EnvironmentConfig.getUplizdMainUrl(),
                UnicornNewTabVerificationHandler::verifyUplizdMainTab
        );

        homePage.clickOurOffers();
        homePage.verifyPricingSectionInView();

        NewTabHandler.openVerifyAndClose(
                page,
                homePage::clickExploreRegularPrice,
                EnvironmentConfig.getPortalSignUpUrl(),
                UnicornNewTabVerificationHandler::verifyPortalSignUpTab
        );

        NewTabHandler.openVerifyAndClose(
                page,
                homePage::clickExploreOnUplizd,
                EnvironmentConfig.getUplizdSolutionsUrl(),
                UnicornNewTabVerificationHandler::verifyUplizdSolutionsTab
        );
    }

    @Test
    public void UnicornHome_ContactFormTest() {
        UnicornHomePage homePage = new UnicornHomePage(page);
        ContactFormComponent contactForm = new ContactFormComponent(page);
        WebinarModalComponent webinarModal = new WebinarModalComponent(page);
        ContactInfo contactInfo = ContactInfoReader.load();

        String timestamp = String.valueOf(Instant.now().getEpochSecond());
        String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String subject = "QAQC Test " + timestamp;
        String message = "QAQC AUTOMATION TEST " + currentDate;

        homePage.openHomePage();
        contactForm.verifyFormDisplayed();

        contactForm.fillName(contactInfo.getName());
        contactForm.fillCompanyName(contactInfo.getCompanyName());
        contactForm.fillPhone(contactInfo.getPhone());
        contactForm.fillEmail(contactInfo.getEmail());
        contactForm.fillSubject(subject);
        contactForm.fillMessage(message);

        contactForm.clickSubmit();
        contactForm.verifySubmissionSuccessful();

        webinarModal.verifyModalVisible();
        webinarModal.verifyWelcomeStepDisplayed();
        webinarModal.clickSkipForNow();
        webinarModal.verifyModalHidden();
    }
}
