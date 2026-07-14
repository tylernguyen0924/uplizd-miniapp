package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import core.config.EnvironmentConfig;
import core.elements.BaseElement;
import core.elements.TextBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class UnicornBlogsPage extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(UnicornBlogsPage.class);

    private static final String CSS_BLOGS_MAIN = "main, body";
    private static final String CSS_BLOG_GRID = "#blog-grid";
    private static final String CSS_BLOG_CARDS = "#blog-grid > a";
    private static final String CSS_BLOG_SENTINEL = "#blog-sentinel";
    private static final String CSS_INPUT_SEARCH = "#blog-search";
    private static final String CSS_BLOG_LOADING = "#blog-loading";
    private static final String XPATH_CARD_TITLE = "xpath=.//h3";
    private static final String XPATH_CARD_EXCERPT = "xpath=.//p[contains(@class,'text-slate-500')]";
    private static final String XPATH_BLOGS_BADGE = "//*[contains(normalize-space(),'Uplizd Blog')]";
    private static final String XPATH_BLOGS_H1 = "//h1[contains(normalize-space(),'Insights for')]";
    private static final String XPATH_BLOGS_H1_GRADIENT = "//h1//span[contains(normalize-space(),'AI Founders')]";

    private final BaseElement blogsMain;
    private final BaseElement containerBlogGrid;
    private final TextBox inputSearch;
    private final BaseElement blogsBadge;
    private final BaseElement blogsH1;
    private final BaseElement blogsH1Gradient;

    public UnicornBlogsPage(Page page) {
        super(page);
        this.blogsMain = new BaseElement(page.locator(CSS_BLOGS_MAIN).first(), "main_Blogs");
        this.containerBlogGrid = elementByCss(CSS_BLOG_GRID, "container_Blog_Grid");
        this.inputSearch = new TextBox(page.locator(CSS_INPUT_SEARCH).first(), "input_Blog_Search");
        this.blogsBadge = elementByXpath(XPATH_BLOGS_BADGE, "txt_Blogs_Badge");
        this.blogsH1 = elementByXpath(XPATH_BLOGS_H1, "txt_Blogs_H1");
        this.blogsH1Gradient = elementByXpath(XPATH_BLOGS_H1_GRADIENT, "txt_Blogs_H1_Gradient");
    }

    public record PostCardData(String title, String excerpt) {
    }

    public void openBlogsPage() {
        LOGGER.info("[ACTION] Open Unicorn blogs page");
        navigateTo(EnvironmentConfig.getApplicationUrl("blogs.html"));
        LOGGER.info("[ACTION] Open Unicorn blogs page completed");
    }

    public void verifyBlogsPageLoaded() {
        LOGGER.info("[ACTION] Verify Unicorn blogs page loaded");
        verifyElementDisplayed(blogsMain);
        if (!getCurrentUrl().contains("blogs.html")) {
            throw new AssertionError("Current URL should contain blogs.html.");
        }
        LOGGER.info("[ACTION] Verify Unicorn blogs page loaded completed");
    }

    public void verifyBlogsHeroDisplayed() {
        LOGGER.info("[ACTION] Verify Unicorn blogs hero displayed");
        verifyElementDisplayed(blogsBadge);
        verifyElementDisplayed(blogsH1);
        verifyElementDisplayed(blogsH1Gradient);
        LOGGER.info("[ACTION] Verify Unicorn blogs hero displayed completed");
    }

    public void verifyBlogGridDisplayed() {
        LOGGER.info("[ACTION] Verify blog grid displayed");
        verifyElementDisplayed(containerBlogGrid);
        waitForBlogCards();
        int count = getBlogCardCount();
        if (count <= 0) {
            throw new AssertionError("Blog grid should contain at least 1 blog card. Actual count: " + count);
        }
        LOGGER.info("[ACTION] Verify blog grid displayed completed with count: {}", count);
    }

    public void scrollToLoadAllBlogs() {
        LOGGER.info("[ACTION] Scroll to load all blogs");
        int previousCount;
        int currentCount;
        int attempts = 0;
        int maxAttempts = 10;

        do {
            currentCount = getBlogCardCount();
            previousCount = currentCount;
            scrollToBlogSentinel();
            waitForBlogCountToChangeOrFinish(previousCount);
            currentCount = getBlogCardCount();
            attempts++;
            LOGGER.info("[ACTION] Blog load attempt {} completed: previous count = {}, current count = {}",
                    attempts, previousCount, currentCount);
        } while (currentCount > previousCount && attempts < maxAttempts);

        LOGGER.info("[ACTION] Blog scroll completed: {} blogs loaded after {} scroll(s)", currentCount, attempts);
    }

    public void verifyBlogCountAtLeast(int minimum) {
        LOGGER.info("[ACTION] Verify blog count at least: {}", minimum);
        int count = getVisibleBlogCardCount();
        if (count < minimum) {
            throw new AssertionError("Expected at least " + minimum + " blogs, found: " + count);
        }
        LOGGER.info("[ACTION] Blog count verified: {}", count);
    }

    public PostCardData clickRandomBlogCard() {
        LOGGER.info("[ACTION] Click random blog card");
        List<Locator> cards = page.locator(CSS_BLOG_CARDS).all();
        if (cards.isEmpty()) {
            throw new AssertionError("Blog cards should not be empty.");
        }

        int index = ThreadLocalRandom.current().nextInt(cards.size());
        Locator selectedCard = cards.get(index);
        PostCardData cardData = captureDataAndClick(selectedCard, index);
        LOGGER.info("[ACTION] Click random blog card completed");
        return cardData;
    }

    public PostCardData clickFirstBlogCard() {
        LOGGER.info("[ACTION] Click first visible blog card");
        List<Locator> visibleCards = getVisibleBlogCards();
        if (visibleCards.isEmpty()) {
            throw new AssertionError("Visible blog cards should not be empty.");
        }

        PostCardData cardData = captureDataAndClick(visibleCards.get(0), 0);
        LOGGER.info("[ACTION] Click first visible blog card completed");
        return cardData;
    }

    public List<String> getRandomBlogTitles(int count) {
        LOGGER.info("[ACTION] Get {} random blog titles", count);
        List<Locator> cards = page.locator(CSS_BLOG_CARDS).all();
        if (cards.size() < count) {
            throw new AssertionError("Not enough blogs to select " + count + " random titles. Actual count: " + cards.size());
        }

        List<String> allTitles = new ArrayList<>();
        for (Locator card : cards) {
            String title = normalizeText(card.locator(XPATH_CARD_TITLE).first().textContent());
            if (!title.isBlank()) {
                allTitles.add(title);
            }
        }
        if (allTitles.size() < count) {
            throw new AssertionError("Not enough non-blank blog titles to select " + count + " random titles. Actual count: " + allTitles.size());
        }

        Collections.shuffle(allTitles);
        List<String> randomTitles = new ArrayList<>(allTitles.subList(0, count));
        LOGGER.info("[ACTION] Random blog titles selected: {}", randomTitles);
        return randomTitles;
    }

    public void searchBlog(String keyword) {
        LOGGER.info("[ACTION] Search blog from title: {}", keyword);
        inputSearch.scrollIntoView();

        List<String> candidates = buildSearchKeywordCandidates(keyword);
        for (String searchKeyword : candidates) {
            LOGGER.info("[ACTION] Try blog search keyword: {}", searchKeyword);
            page.waitForResponse(
                    response -> response.url().contains("/ghost/api/content/posts/"),
                    () -> inputSearch.fill(searchKeyword)
            );
            waitForSearchToFinish();

            int visibleCount = getVisibleBlogCardCount();
            if (visibleCount > 0) {
                LOGGER.info("[ACTION] Search blog completed with keyword: {} and visible results: {}",
                        searchKeyword, visibleCount);
                return;
            }
            LOGGER.info("[ACTION] Search keyword returned no visible results: {}", searchKeyword);
        }

        throw new AssertionError("No matching blog result found for title: " + keyword);
    }

    private int getBlogCardCount() {
        return page.locator(CSS_BLOG_CARDS).count();
    }

    private int getVisibleBlogCardCount() {
        return getVisibleBlogCards().size();
    }

    private List<Locator> getVisibleBlogCards() {
        List<Locator> visibleCards = new ArrayList<>();
        for (Locator card : page.locator(CSS_BLOG_CARDS).all()) {
            if (card.isVisible()) {
                visibleCards.add(card);
            }
        }
        return visibleCards;
    }

    private PostCardData captureDataAndClick(Locator card, int index) {
        String title = normalizeText(card.locator(XPATH_CARD_TITLE).first().textContent());
        String excerpt = normalizeText(card.locator(XPATH_CARD_EXCERPT).first().textContent());

        if (title.isBlank()) {
            throw new AssertionError("Selected blog card title should not be blank.");
        }
        if (excerpt.isBlank()) {
            throw new AssertionError("Selected blog card excerpt should not be blank.");
        }

        LOGGER.info("[ACTION] Selected blog [{}]: {}", index, title);
        card.scrollIntoViewIfNeeded();
        card.click();
        waitForPageLoaded();
        return new PostCardData(title, excerpt);
    }

    private void waitForSearchToFinish() {
        page.waitForFunction(
                """
                        ([loadingSelector, gridSelector]) => {
                            const loading = document.querySelector(loadingSelector);
                            const grid = document.querySelector(gridSelector);
                            return loading && loading.classList.contains('hidden') && grid;
                        }
                        """,
                List.of(CSS_BLOG_LOADING, CSS_BLOG_GRID),
                new Page.WaitForFunctionOptions().setTimeout(15000)
        );
    }

    private List<String> buildSearchKeywordCandidates(String title) {
        String normalizedTitle = normalizeText(title);
        List<String> candidates = new ArrayList<>();

        int colonIndex = normalizedTitle.indexOf(':');
        String firstSegment = normalizedTitle;
        if (colonIndex > 0) {
            firstSegment = normalizedTitle.substring(0, colonIndex);
        }

        addSearchCandidate(candidates, firstSegment);
        addSearchCandidate(candidates, firstSegment.replaceFirst("(?i)^(the|a|an)\\s+", ""));

        String tokenText = normalizedTitle
                .replaceAll("[\"'‘’“”]", "")
                .replaceAll("[^A-Za-z0-9.\\s-]", " ")
                .replaceAll("\\s+", " ")
                .trim();
        String[] words = tokenText.isBlank() ? new String[0] : tokenText.split("\\s+");

        for (int index = 0; index < words.length - 1; index++) {
            String phrase = words[index] + " " + words[index + 1];
            addSearchCandidate(candidates, phrase);
        }

        for (String word : words) {
            if (word.length() >= 4 && !isStopWord(word)) {
                addSearchCandidate(candidates, word);
            }
        }

        if (candidates.isEmpty()) {
            throw new AssertionError("Search keyword candidates should not be empty for title: " + title);
        }
        return candidates;
    }

    private void addSearchCandidate(List<String> candidates, String keyword) {
        String safeKeyword = normalizeText(keyword)
                .replaceAll("[\"'‘’“”]", "")
                .replaceAll("\\s+", " ")
                .trim();
        if (!safeKeyword.isBlank() && !candidates.contains(safeKeyword)) {
            candidates.add(safeKeyword);
        }
    }

    private boolean isStopWord(String word) {
        return List.of("the", "and", "for", "with", "from", "that", "this", "your", "are", "why", "how")
                .contains(word.toLowerCase());
    }

    private void scrollToBlogSentinel() {
        page.evaluate(
                """
                        (sentinelSelector) => {
                            const sentinel = document.querySelector(sentinelSelector);
                            if (sentinel && !sentinel.classList.contains('hidden')) {
                                sentinel.scrollIntoView({ block: 'center' });
                                return;
                            }
                            window.scrollTo(0, document.body.scrollHeight);
                        }
                        """,
                CSS_BLOG_SENTINEL
        );
    }

    private void waitForBlogCountToChangeOrFinish(int previousCount) {
        try {
            page.waitForFunction(
                    """
                            ([cardSelector, sentinelSelector, previous]) => {
                                const cardCount = document.querySelectorAll(cardSelector).length;
                                const sentinel = document.querySelector(sentinelSelector);
                                const sentinelHidden = !sentinel || sentinel.classList.contains('hidden');
                                return cardCount > previous || sentinelHidden;
                            }
                            """,
                    List.of(CSS_BLOG_CARDS, CSS_BLOG_SENTINEL, previousCount),
                    new Page.WaitForFunctionOptions().setTimeout(10000)
            );
        } catch (PlaywrightException exception) {
            LOGGER.info("[ACTION] Blog count stayed stable after scroll attempt");
        }
    }

    private void waitForBlogCards() {
        page.locator(CSS_BLOG_CARDS).first().waitFor();
    }

    private BaseElement elementByCss(String cssSelector, String elementName) {
        return new BaseElement(page.locator(cssSelector).first(), elementName);
    }

    private BaseElement elementByXpath(String xpath, String elementName) {
        return new BaseElement(page.locator("xpath=" + xpath).first(), elementName);
    }

    private String normalizeText(String text) {
        return text == null ? "" : text.replaceAll("\\s+", " ").trim();
    }
}
