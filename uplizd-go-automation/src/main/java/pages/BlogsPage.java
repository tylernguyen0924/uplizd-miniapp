package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import core.base.BasePage;
import core.config.EnvironmentConfig;
import core.constants.TimeoutConstants;
import core.constants.UrlConstants;
import core.elements.BaseElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.util.List;
import java.util.Random;

public class BlogsPage extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(BlogsPage.class);

    private static final String XPATH_BLOGS_BADGE =
            "//div[contains(@class,'rounded-full') and normalize-space()='Uplizd Blog']";
    private static final String XPATH_BLOGS_H1 =
            "//h1[contains(normalize-space(),'Insights for')]";
    private static final String XPATH_BLOGS_PARAGRAPH =
            "//p[contains(normalize-space(),'Latest updates, guides')]";
    private static final String CSS_BLOGS_POST_CARDS =
            "a[href*='/en/blogs/'].group";
    private static final String XPATH_BLOGS_CARD_TITLE =
            "xpath=.//h3";
    private static final String XPATH_BLOGS_CARD_DESCRIPTION =
            "xpath=.//p[contains(@class,'line-clamp')]";
    private static final String XPATH_BLOGS_CARD_CATEGORY =
            "xpath=.//span[contains(@class,'text-primary-400')]";

    private final BaseElement labelBlogsBadge;
    private final BaseElement labelBlogsHeading;
    private final BaseElement labelBlogsParagraph;

    public BlogsPage(Page page) {
        super(page);
        this.labelBlogsBadge = new BaseElement(page.locator(XPATH_BLOGS_BADGE), "lbl_Blogs_Badge");
        this.labelBlogsHeading = new BaseElement(page.locator(XPATH_BLOGS_H1), "lbl_Blogs_Heading");
        this.labelBlogsParagraph = new BaseElement(page.locator(XPATH_BLOGS_PARAGRAPH), "lbl_Blogs_Paragraph");
    }

    public void verifyBlogsPageLoaded() {
        LOGGER.info("[ACTION] Verify blogs page loaded");
        page.waitForURL("**/en/blogs**");
        waitForPageLoaded();
        String expectedBlogsUrl = EnvironmentConfig.getApplicationUrl(UrlConstants.EN_BLOGS_PAGE_PATH);
        Assert.assertTrue(
                getCurrentUrl().contains(expectedBlogsUrl),
                "Blogs page URL should contain: " + expectedBlogsUrl + ". Actual URL: " + getCurrentUrl()
        );
        labelBlogsBadge.shouldBeVisible();
        labelBlogsHeading.shouldBeVisible();
        labelBlogsParagraph.shouldBeVisible();
        LOGGER.info("[ACTION] Verify blogs page loaded completed");
    }

    public void verifyPostListDisplayed() {
        LOGGER.info("[ACTION] Verify blog post list displayed");
        Locator postCards = getPostCards();
        postCards.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(TimeoutConstants.LONG_TIMEOUT));
        int postCount = postCards.count();
        Assert.assertTrue(postCount > 0, "Blog post list should have at least 1 post. Actual count: " + postCount);
        LOGGER.info("[ACTION] Verify blog post list displayed completed with count: {}", postCount);
    }

    public PostCardData clickRandomPost() {
        LOGGER.info("[ACTION] Click random blog post card");
        verifyPostListDisplayed();
        List<Locator> postCards = getPostCards().all();
        Assert.assertFalse(postCards.isEmpty(), "Blog post list should not be empty before random click.");

        int selectedIndex = new Random().nextInt(postCards.size());
        Locator selectedCard = postCards.get(selectedIndex);
        PostCardData cardData = capturePostCardData(selectedCard);

        LOGGER.info("[ACTION] Click blog post at index: {} with title: {}", selectedIndex, cardData.title());
        selectedCard.click();
        waitForPageLoaded();
        LOGGER.info("[ACTION] Click random blog post card completed");
        return cardData;
    }

    private PostCardData capturePostCardData(Locator postCard) {
        LOGGER.info("[ACTION] Capture blog post card data before click");
        String title = normalizeText(postCard.locator(XPATH_BLOGS_CARD_TITLE).first().textContent());
        String description = normalizeText(postCard.locator(XPATH_BLOGS_CARD_DESCRIPTION).first().textContent());
        String category = normalizeText(postCard.locator(XPATH_BLOGS_CARD_CATEGORY).first().textContent());
        Assert.assertFalse(title.isBlank(), "Blog post title should not be blank.");
        Assert.assertFalse(description.isBlank(), "Blog post description should not be blank.");
        Assert.assertFalse(category.isBlank(), "Blog post category should not be blank.");
        LOGGER.info("[ACTION] Capture blog post card data completed with category: {}", category);
        return new PostCardData(title, description, category);
    }

    private Locator getPostCards() {
        return page.locator(CSS_BLOGS_POST_CARDS);
    }

    private String normalizeText(String text) {
        return text == null ? "" : text.replaceAll("\\s+", " ").trim();
    }

    public record PostCardData(String title, String description, String category) {
    }
}
