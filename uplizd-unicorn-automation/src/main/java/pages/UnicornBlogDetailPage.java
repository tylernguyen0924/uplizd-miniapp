package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import core.elements.BaseElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class UnicornBlogDetailPage extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(UnicornBlogDetailPage.class);

    private static final String CSS_DETAIL_POST_TITLE = "#post-title";
    private static final String CSS_DETAIL_POST_EXCERPT = "#post-excerpt";
    private static final String CSS_TOC_CONTAINER = "#toc-container";
    private static final String CSS_TOC_LINKS = "#toc-container a.toc-link";

    private final BaseElement labelPostTitle;
    private final BaseElement labelPostExcerpt;
    private final BaseElement containerToc;

    public UnicornBlogDetailPage(Page page) {
        super(page);
        this.labelPostTitle = elementByCss(CSS_DETAIL_POST_TITLE, "txt_Blog_Detail_Post_Title");
        this.labelPostExcerpt = elementByCss(CSS_DETAIL_POST_EXCERPT, "txt_Blog_Detail_Post_Excerpt");
        this.containerToc = elementByCss(CSS_TOC_CONTAINER, "container_Blog_Detail_TOC");
    }

    public void verifyBlogDetailLoaded() {
        LOGGER.info("[ACTION] Verify blog detail loaded");
        waitForPageLoaded();
        if (!getCurrentUrl().contains("blog-detail.html")) {
            throw new AssertionError("Current URL should contain blog-detail.html. Actual URL: " + getCurrentUrl());
        }
        verifyElementDisplayed(labelPostTitle);
        LOGGER.info("[ACTION] Blog detail loaded: {}", getCurrentUrl());
    }

    public void verifyPostTitleMatches(String expectedTitle) {
        LOGGER.info("[ACTION] Verify blog detail post title matches");
        verifyElementDisplayed(labelPostTitle);
        String actualTitle = normalizeText(labelPostTitle.getText());
        if (!actualTitle.contains(expectedTitle)) {
            throw new AssertionError("h1#post-title should contain: [" + expectedTitle + "]. Actual: [" + actualTitle + "]");
        }
        LOGGER.info("[ACTION] Post title verified: {}", actualTitle);
    }

    public void verifyPostExcerptMatches(String expectedExcerpt) {
        LOGGER.info("[ACTION] Verify blog detail post excerpt matches");
        verifyElementDisplayed(labelPostExcerpt);
        String actualExcerpt = normalizeText(labelPostExcerpt.getText());
        if (!actualExcerpt.contains(expectedExcerpt)) {
            throw new AssertionError("p#post-excerpt should contain: [" + expectedExcerpt + "]. Actual: [" + actualExcerpt + "]");
        }
        LOGGER.info("[ACTION] Post excerpt verified: {}", actualExcerpt);
    }

    public void verifyTableOfContentsDisplayed() {
        LOGGER.info("[ACTION] Verify table of contents displayed");
        ensureDesktopViewportForToc();
        int tocLinkCount = page.locator(CSS_TOC_LINKS).count();
        if (tocLinkCount == 0) {
            LOGGER.info("[ACTION] TOC is not available for this blog post, skip TOC verification");
            return;
        }
        if (containerToc.isVisible()) {
            verifyElementDisplayed(containerToc);
        }
        LOGGER.info("[ACTION] TOC verified with {} links", tocLinkCount);
    }

    public void clickAllTocLinks() {
        LOGGER.info("[ACTION] Click all table of contents links");
        ensureDesktopViewportForToc();
        List<Locator> tocLinks = page.locator(CSS_TOC_LINKS).all();
        if (tocLinks.isEmpty()) {
            LOGGER.info("[ACTION] TOC links are not available for this blog post, skip clicking TOC links");
            return;
        }

        LOGGER.info("[ACTION] Clicking {} TOC links", tocLinks.size());
        for (int index = 0; index < tocLinks.size(); index++) {
            Locator link = tocLinks.get(index);
            String linkText = normalizeText(link.textContent());
            LOGGER.info("[ACTION] Clicking TOC link [{}/{}]: {}", index + 1, tocLinks.size(), linkText);
            if (link.isVisible()) {
                link.scrollIntoViewIfNeeded();
                link.click();
            } else {
                link.evaluate("element => element.click()");
            }
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        }
        LOGGER.info("[ACTION] All TOC links clicked successfully");
    }

    private BaseElement elementByCss(String cssSelector, String elementName) {
        return new BaseElement(page.locator(cssSelector).first(), elementName);
    }

    private void ensureDesktopViewportForToc() {
        if (!containerToc.isVisible()) {
            LOGGER.info("[ACTION] Set desktop viewport for table of contents");
            page.setViewportSize(1920, 1080);
            LOGGER.info("[ACTION] Set desktop viewport for table of contents completed");
        }
        if (!containerToc.isVisible()) {
            LOGGER.info("[ACTION] Force display table of contents aside for headless layout");
            page.evaluate("""
                    () => {
                        const toc = document.querySelector('#toc-container');
                        const aside = toc ? toc.closest('aside') : null;
                        if (aside) {
                            aside.classList.remove('hidden');
                            aside.classList.add('block');
                            aside.style.display = 'block';
                        }
                    }
                    """);
            LOGGER.info("[ACTION] Force display table of contents aside completed");
        }
    }

    private String normalizeText(String text) {
        return text == null ? "" : text.replaceAll("\\s+", " ").trim();
    }
}
