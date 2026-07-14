package pages;

import com.microsoft.playwright.Page;
import core.base.BasePage;
import core.config.EnvironmentConfig;
import core.constants.UrlConstants;
import core.elements.BaseElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class BlogDetailPage extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(BlogDetailPage.class);

    private static final String XPATH_DETAIL_CATEGORY_BADGE =
            "(//span[contains(@class,'text-primary-600') and (translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='BLOG' or translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='NEWS')])[1]";
    private static final String XPATH_DETAIL_H1_TITLE =
            "//h1[contains(@class,'bg-gradient-to-r')]";
    private static final String XPATH_DETAIL_SUBTITLE =
            "//p[contains(@class,'text-xl') and contains(@class,'text-gray-100')]";

    private final BaseElement labelDetailCategoryBadge;
    private final BaseElement labelDetailTitle;
    private final BaseElement labelDetailSubtitle;

    public BlogDetailPage(Page page) {
        super(page);
        this.labelDetailCategoryBadge = new BaseElement(page.locator(XPATH_DETAIL_CATEGORY_BADGE), "lbl_BlogDetail_CategoryBadge");
        this.labelDetailTitle = new BaseElement(page.locator(XPATH_DETAIL_H1_TITLE), "lbl_BlogDetail_Title");
        this.labelDetailSubtitle = new BaseElement(page.locator(XPATH_DETAIL_SUBTITLE), "lbl_BlogDetail_Subtitle");
    }

    public void verifyDetailPageLoaded() {
        LOGGER.info("[ACTION] Verify blog detail page loaded");
        page.waitForURL("**/en/blogs/**");
        waitForPageLoaded();
        String blogsPath = EnvironmentConfig.getApplicationUrl(UrlConstants.EN_BLOGS_PAGE_PATH);
        Assert.assertTrue(
                getCurrentUrl().contains(blogsPath + "/"),
                "Blog detail page URL should contain: " + blogsPath + "/. Actual URL: " + getCurrentUrl()
        );
        labelDetailTitle.shouldBeVisible();
        LOGGER.info("[ACTION] Verify blog detail page loaded completed");
    }

    public void verifyDetailMatchesCard(BlogsPage.PostCardData cardData) {
        LOGGER.info("[ACTION] Verify blog detail page matches selected card data");
        String actualTitle = normalizeText(labelDetailTitle.getText());
        String actualSubtitle = normalizeText(labelDetailSubtitle.getText());
        String actualCategory = normalizeText(labelDetailCategoryBadge.getText());

        Assert.assertTrue(
                actualTitle.contains(cardData.title()),
                "Blog detail title should contain card title. Expected: " + cardData.title() + ". Actual: " + actualTitle
        );
        Assert.assertTrue(
                actualSubtitle.contains(cardData.description()),
                "Blog detail subtitle should contain card description. Expected: " + cardData.description() + ". Actual: " + actualSubtitle
        );
        Assert.assertEquals(
                actualCategory.toLowerCase(),
                cardData.category().toLowerCase(),
                "Blog detail category should match selected card category."
        );
        LOGGER.info("[ACTION] Verify blog detail page matches selected card data completed");
    }

    private String normalizeText(String text) {
        return text == null ? "" : text.replaceAll("\\s+", " ").trim();
    }
}
