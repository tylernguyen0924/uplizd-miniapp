package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HauseyBlog;
import pages.HauseyHomePage;
import pages.component.HeaderComponent;
import tests.base.BaseTest;

public class BlogTest extends BaseTest {

    private static final String POST_CA_AB_723 = "California AB 723, in plain";
    private static final String POST_STATE_RULES = "Virtual staging rules, state-";
    private static final String POST_STRUCTURAL_DRIFT = "What is 'structural drift' in";

    private HauseyHomePage homePage;
    private HeaderComponent header;
    private HauseyBlog blog;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HauseyHomePage(page);
        header = new HeaderComponent(page);
        blog = header.blog();
        homePage.openHomePage();
    }

    @Test
    public void blog_HeaderNav_navigatesToBlogPage() {
        // Act
        header.clickNavBlog();

        // Assert
        blog.verifyBlogPageLoaded();
        blog.verifyBlogHeadingVisible();
    }

    @Test
    public void blog_Posts_visibleAndNavigateToDetailWithMatchingHeading() {
        // Arrange
        header.clickNavBlog();
        blog.verifyBlogPageLoaded();
        blog.verifyAllBlogPostsVisible();

        // Act & Assert - California AB 723
        blog.clickPostCaAb723();
        blog.verifyPostHeading(POST_CA_AB_723);

        // Act & Assert - Virtual staging rules
        blog.openBlogPage();
        blog.clickPostStateRules();
        blog.verifyPostHeading(POST_STATE_RULES);

        // Act & Assert - Structural drift
        blog.openBlogPage();
        blog.clickPostStructuralDrift();
        blog.verifyPostHeading(POST_STRUCTURAL_DRIFT);
    }
}
