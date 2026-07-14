package tests;

import core.constants.UrlConstants;
import core.config.EnvironmentConfig;
import handlers.popup.NewTabHandler;
import handlers.popup.NewTabVerificationHandler;
import handlers.solutions.SolutionTemplateData;
import handlers.solutions.UplizdSolutionsHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BlogsPage;
import pages.component.FooterComponent;
import pages.component.HeaderComponent;
import pages.HomePage;
import pages.HomePage_VI;
import tests.base.BaseTest;

import java.util.List;

public class HomeTest extends BaseTest {

    private HomePage homePage;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HomePage(page);
    }



    @Test
    public void HomePage_Eng_HealthCheck() {
        // Arrange
        homePage.openHomePage();

        // Act
        // No extra user action is required for the initial health check.

        // Assert
        homePage.verifyHomePageLoaded();
    }

    @Test
    public void HomePage_Eng_SmokeTest() {
        // Arrange
        homePage.openHomePage();

        // Act & Assert - Hero Section
        homePage.verifyHeroSectionDisplayed();
        homePage.verifyHeroButtonsDisplayed();

        // Act & Assert - Activate Free Account popup
        homePage.clickActivateFreeAccount();
        homePage.verifyActivatePopupDisplayed();
        homePage.verifyActivatePopupFormDisplayed();
        homePage.closeActivatePopup();

        // Act & Assert - About Section
        homePage.verifyAboutSectionDisplayed();

        // Act & Assert - Monthly Credits Section and Verify to get now popup
        homePage.verifyCreditsSectionDisplayed();
        homePage.clickVerifyToGetNow();
        homePage.verifyVerifyPopupDisplayed();
        homePage.verifyVerifyPopupFormDisplayed();
        homePage.closeVerifyPopup();

        // Act & Assert - Built For Students Section
        homePage.verifyWhyStudentsSectionDisplayed();

        // Act & Assert - Who is it for Section and Discord link
        homePage.verifyWhoIsItForSectionDisplayed();
        NewTabHandler.openVerifyAndClose(
                page,
                () -> homePage.clickJoinDiscord(),
                UrlConstants.DISCORD_INVITE_PATH,
                NewTabVerificationHandler::verifyDiscordInviteTab
        );

        // Act & Assert - Why Choose Uplizd GO Section
        homePage.verifyWhyChooseSectionDisplayed();

        // Act & Assert - AI Agents Section and Explore link
        homePage.verifyAgentsSectionDisplayed();
        NewTabHandler.openVerifyAndClose(
                page,
                () -> homePage.clickExploreOnUplizd(),
                EnvironmentConfig.getUplizdSolutionsUrl(),
                NewTabVerificationHandler::verifyUplizdSolutionsTab
        );

        // Act & Assert - Templates Section and Explore link
        homePage.verifyTemplatesSectionDisplayed();
        NewTabHandler.openVerifyAndClose(
                page,
                () -> homePage.clickExploreOnUplizdHrefFromTemplates(),
                EnvironmentConfig.getUplizdSolutionsUrl(),
                NewTabVerificationHandler::verifyUplizdSolutionsTab
        );
    }

    @Test
    public void HomePage_VI_SmokeTest() {
        // Arrange
        homePage.openHomePage();
        homePage.clickLanguageSwitcher();
        homePage.verifyCurrentUrlContains(EnvironmentConfig.getApplicationUrl(UrlConstants.VI_HOME_PAGE_PATH));
        HomePage_VI homePageVI = new HomePage_VI(page);

        // Act & Assert - Hero Section
        homePageVI.verifyHeroSectionDisplayed();
        homePageVI.verifyHeroButtonsDisplayed();

        // Act & Assert - Activate Free Account popup
        homePageVI.clickActivateFreeAccount();
        homePageVI.verifyActivatePopupDisplayed();
        homePageVI.verifyActivatePopupFormDisplayed();
        homePageVI.closeActivatePopup();

        // Act & Assert - About Section
        homePageVI.verifyAboutSectionDisplayed();

        // Act & Assert - Monthly Credits Section and Verify to get now popup
        homePageVI.verifyCreditsSectionDisplayed();
        homePageVI.clickVerifyToGetNow();
        homePageVI.verifyVerifyPopupDisplayed();
        homePageVI.verifyVerifyPopupFormDisplayed();
        homePageVI.closeVerifyPopup();

        // Act & Assert - Built For Students Section
        homePageVI.verifyWhyStudentsSectionDisplayed();

        // Act & Assert - Who is it for Section and Discord link
        homePageVI.verifyWhoIsItForSectionDisplayed();
        NewTabHandler.openVerifyAndClose(
                page,
                () -> homePageVI.clickJoinDiscord(),
                UrlConstants.DISCORD_INVITE_PATH,
                NewTabVerificationHandler::verifyDiscordInviteTab
        );

        // Act & Assert - Why Choose Uplizd GO Section
        homePageVI.verifyWhyChooseSectionDisplayed();

        // Act & Assert - AI Agents Section and Explore link
        homePageVI.verifyAgentsSectionDisplayed();
        NewTabHandler.openVerifyAndClose(
                page,
                () -> homePageVI.clickExploreOnUplizd(),
                EnvironmentConfig.getUplizdSolutionsUrl(),
                NewTabVerificationHandler::verifyUplizdSolutionsTab
        );

        // Act & Assert - Templates Section and Explore link
        homePageVI.verifyTemplatesSectionDisplayed();
        NewTabHandler.openVerifyAndClose(
                page,
                () -> homePageVI.clickExploreOnUplizdHrefFromTemplates(),
                EnvironmentConfig.getUplizdSolutionsUrl(),
                NewTabVerificationHandler::verifyUplizdSolutionsTab
        );
    }

    @Test
    public void HomePage_Eng_HeaderNavTest() {
        // Arrange
        homePage.openHomePage();
        HeaderComponent header = new HeaderComponent(page);

        // Act & Assert - About Uplizd GO → About section
        header.clickNavAbout();
        homePage.verifyAboutSectionDisplayed();

        // Act & Assert - Student Plan → Monthly Credits section
        header.clickNavStudentPlan();
        homePage.verifyCreditsSectionDisplayed();

        // Act & Assert - Who is it for → Why Students section
        header.clickNavWhoIsItFor();
        homePage.verifyWhyStudentsSectionDisplayed();

        // Act & Assert - AI Agents → AI Agents section
        header.clickNavAIAgents();
        homePage.verifyAgentsSectionDisplayed();

        // Act & Assert - Templates → Templates section
        header.clickNavTemplates();
        homePage.verifyTemplatesSectionDisplayed();

        // Act & Assert - Blogs → navigates to /en/blogs
        header.clickNavBlogs();
        BlogsPage blogsPage = new BlogsPage(page);
        blogsPage.verifyBlogsPageLoaded();

        // Act & Assert - Logo → back to home page
        header.clickLogo();
        homePage.verifyHomePageLoaded();
    }

    @Test
    public void HomePage_Eng_FooterNavTest() {
        // Arrange
        homePage.openHomePage();
        FooterComponent footer = new FooterComponent(page);

        // Act & Assert - Footer links visible
        footer.verifyFooterLinksDisplayed();

        // Act & Assert - Licensing opens a verified new tab
        NewTabHandler.openVerifyAndClose(
                page,
                footer::clickLicensing,
                EnvironmentConfig.getApplicationUrl(UrlConstants.EN_LICENSING_PAGE_PATH),
                NewTabVerificationHandler::verifyLicensingTab);

        // Act & Assert - Privacy Policy opens a verified new tab
        NewTabHandler.openVerifyAndClose(
                page,
                footer::clickPrivacyPolicy,
                EnvironmentConfig.getApplicationUrl(UrlConstants.EN_PRIVACY_POLICY_PAGE_PATH),
                NewTabVerificationHandler::verifyPrivacyPolicyTab);
    }

    @Test
    public void HomePage_Eng_SolutionTemplatesVerifyTest() {
        // Arrange
        homePage.openHomePage();

        // Act & Assert - Templates section Explore link opens Uplizd solutions listing.
        NewTabHandler.openVerifyAndClose(
                page,
                () -> homePage.clickExploreOnUplizdHrefFromTemplates(),
                EnvironmentConfig.getUplizdSolutionsUrl(),
                NewTabVerificationHandler::verifyUplizdSolutionsTab);

        // Act & Assert - Every displayed GO solution template opens matching Uplizd solution detail.
        List<SolutionTemplateData> solutionTemplates = homePage.getDisplayedSolutionTemplates();
        for (SolutionTemplateData solutionTemplate : solutionTemplates) {
            NewTabHandler.openVerifyAndClose(
                    page,
                    () -> homePage.clickSolutionTemplate(solutionTemplate),
                    solutionTemplate.href(),
                    solutionPage -> UplizdSolutionsHandler.verifySolutionDetail(solutionPage, solutionTemplate));
        }
    }
}
