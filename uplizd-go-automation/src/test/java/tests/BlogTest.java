package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BlogDetailPage;
import pages.BlogsPage;
import pages.HomePage;
import pages.component.HeaderComponent;
import tests.base.BaseTest;

public class BlogTest extends BaseTest {

    private HomePage homePage;
    private HeaderComponent header;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HomePage(page);
        header = new HeaderComponent(page);
    }

    @Test
    public void blog_Eng_NavigateToBlogsPage() {
        // Arrange
        homePage.openHomePage();

        // Act
        header.clickNavBlogs();

        // Assert
        BlogsPage blogsPage = new BlogsPage(page);
        blogsPage.verifyBlogsPageLoaded();
        blogsPage.verifyPostListDisplayed();
    }

    @Test
    public void blog_Eng_RandomPostAndVerifyDetail() {
        // Arrange
        homePage.openHomePage();
        header.clickNavBlogs();
        BlogsPage blogsPage = new BlogsPage(page);
        blogsPage.verifyBlogsPageLoaded();
        blogsPage.verifyPostListDisplayed();

        // Act
        BlogsPage.PostCardData cardData = blogsPage.clickRandomPost();

        // Assert
        BlogDetailPage detailPage = new BlogDetailPage(page);
        detailPage.verifyDetailPageLoaded();
        detailPage.verifyDetailMatchesCard(cardData);
    }
}
