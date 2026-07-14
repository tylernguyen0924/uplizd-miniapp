package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.UnicornBlogDetailPage;
import pages.UnicornBlogsPage;
import tests.base.BaseTest;

import java.util.List;

public class UnicornBlogTest extends BaseTest {

    private UnicornBlogsPage blogsPage;

    @BeforeMethod
    public void setUpPage() {
        blogsPage = new UnicornBlogsPage(page);
    }

    @Test
    public void UnicornBlog_HealthCheck() {
        blogsPage.openBlogsPage();
        blogsPage.verifyBlogsPageLoaded();
        blogsPage.verifyBlogsHeroDisplayed();
        blogsPage.verifyBlogGridDisplayed();
    }

    @Test
    public void UnicornBlog_RandomPostAndVerifyDetail() {
        blogsPage.openBlogsPage();
        blogsPage.verifyBlogsPageLoaded();
        blogsPage.verifyBlogGridDisplayed();
        blogsPage.scrollToLoadAllBlogs();
        blogsPage.verifyBlogCountAtLeast(1);

        UnicornBlogsPage.PostCardData cardData = blogsPage.clickRandomBlogCard();

        UnicornBlogDetailPage detailPage = new UnicornBlogDetailPage(page);
        detailPage.verifyBlogDetailLoaded();
        detailPage.verifyPostTitleMatches(cardData.title());
        detailPage.verifyPostExcerptMatches(cardData.excerpt());
        detailPage.verifyTableOfContentsDisplayed();
        detailPage.clickAllTocLinks();
    }

    @Test
    public void UnicornBlog_SearchAndVerifyDetail() {
        blogsPage.openBlogsPage();
        blogsPage.verifyBlogsPageLoaded();
        blogsPage.verifyBlogGridDisplayed();
        blogsPage.scrollToLoadAllBlogs();

        List<String> randomTitles = blogsPage.getRandomBlogTitles(5);
        UnicornBlogsPage.PostCardData lastCardData = null;

        for (int index = 0; index < randomTitles.size(); index++) {
            blogsPage.searchBlog(randomTitles.get(index));
            blogsPage.verifyBlogCountAtLeast(1);

            if (index == randomTitles.size() - 1) {
                lastCardData = blogsPage.clickFirstBlogCard();
            }
        }

        UnicornBlogDetailPage detailPage = new UnicornBlogDetailPage(page);
        detailPage.verifyBlogDetailLoaded();
        detailPage.verifyPostTitleMatches(lastCardData.title());
        detailPage.verifyPostExcerptMatches(lastCardData.excerpt());
        detailPage.verifyTableOfContentsDisplayed();
        detailPage.clickAllTocLinks();
    }
}
