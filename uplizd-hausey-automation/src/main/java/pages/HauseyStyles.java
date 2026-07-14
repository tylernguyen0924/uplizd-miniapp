package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import core.base.BasePage;
import core.config.EnvironmentConfig;
import core.constants.UrlConstants;
import core.elements.BaseElement;
import core.elements.Button;
import core.elements.Dropdown;
import core.elements.Link;
import core.elements.TextBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class HauseyStyles extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HauseyStyles.class);
    private static final int MAX_SHOW_MORE_CLICKS = 20;
    private static final Pattern SHOW_MORE_BUTTON_NAME = Pattern.compile("Show \\d+ more · \\d+ left");

    // =========================================================================
    // 1. SEARCH & FILTERS
    // =========================================================================
    private static final String XPATH_STYLES_SEARCH_INPUT =
            "//input[contains(@placeholder, 'Search: japandi')]";
    private static final String XPATH_STYLES_SELECT_SPACE =
            "//select[option[@value='interior' and text()='Interior']]";
    private static final String XPATH_STYLES_SELECT_REGION =
            "//select[option[@value='asia' and text()='asia']]";
    private static final String XPATH_STYLES_SELECT_ERA =
            "//select[option[@value='contemporary' and text()='contemporary']]";

    // =========================================================================
    // 2. RESULT COUNT
    // =========================================================================
    private static final String XPATH_STYLES_SHOWING_COUNT_TEXT =
            "//div[contains(text(),'Showing') and contains(.,'styles')]";

    // =========================================================================
    // 3. STYLE CARDS
    // =========================================================================
    private static final String XPATH_STYLES_ANY_CARD =
            "//a[contains(@href, '/styles/') and .//h3]";
    private static final String XPATH_STYLE_CARD_ART_DECO =
            "//a[@href='/styles/art_deco']";
    private static final String XPATH_STYLE_CARD_ART_NOUVEAU =
            "//a[@href='/styles/art_nouveau']";
    private static final String XPATH_STYLE_CARD_ARTS_AND_CRAFTS =
            "//a[@href='/styles/arts_and_crafts']";
    private static final String XPATH_STYLE_CARD_BALINESE =
            "//a[@href='/styles/balinese']";
    private static final String XPATH_STYLE_CARD_BAROQUE =
            "//a[@href='/styles/baroque']";
    private static final String XPATH_STYLE_CARD_BAUHAUS =
            "//a[@href='/styles/bauhaus']";
    private static final String XPATH_STYLE_CARD_BENGAL_BUNGALOW =
            "//a[@href='/styles/bengal_bungalow']";
    private static final String XPATH_STYLE_CARD_BIOPHILIC =
            "//a[@href='/styles/biophilic']";
    private static final String XPATH_STYLE_CARD_BRUTALISM =
            "//a[@href='/styles/brutalism']";
    private static final String XPATH_STYLE_CARD_BYZANTINE =
            "//a[@href='/styles/byzantine']";
    private static final String XPATH_STYLE_CARD_CHETTINAD =
            "//a[@href='/styles/chettinad']";
    private static final String XPATH_STYLE_CARD_SIHEYUAN =
            "//a[@href='/styles/chinese_courtyard_siheyuan']";
    private static final String XPATH_STYLE_CARD_COLONIAL_REVIVAL =
            "//a[@href='/styles/colonial_revival']";
    private static final String XPATH_STYLE_CARD_CONSTRUCTIVISM =
            "//a[@href='/styles/constructivism']";
    private static final String XPATH_STYLE_CARD_CONTEMPORARY =
            "//a[@href='/styles/contemporary']";
    private static final String XPATH_STYLE_CARD_CRAFTSMAN =
            "//a[@href='/styles/craftsman']";
    private static final String XPATH_STYLE_CARD_DECONSTRUCTIVISM =
            "//a[@href='/styles/deconstructivism']";
    private static final String XPATH_STYLE_CARD_ETHIOPIAN =
            "//a[@href='/styles/ethiopian_highland_vernacular']";
    private static final String XPATH_STYLE_CARD_BAHAY_NA_BATO =
            "//a[@href='/styles/filipino_bahay_na_bato']";
    private static final String XPATH_STYLE_CARD_FUJIAN_TULOU =
            "//a[@href='/styles/fujian_tulou']";
    private static final String XPATH_STYLE_CARD_GEORGIAN =
            "//a[@href='/styles/georgian']";
    private static final String XPATH_STYLE_CARD_GOTHIC =
            "//a[@href='/styles/gothic']";
    private static final String XPATH_STYLE_CARD_WIND_TOWER =
            "//a[@href='/styles/gulf_wind_tower_house']";
    private static final String XPATH_STYLE_CARD_INDO_SARACENIC =
            "//a[@href='/styles/indo_saracenic']";

    // =========================================================================
    // 4. PAGINATION & ACTION BUTTONS
    // =========================================================================
    private static final String XPATH_STYLES_SHOW_MORE_BTN =
            "//button[contains(text(),'Show 24 more')]";
    private static final String XPATH_STYLES_HERO_TRY_FREE_BTN =
            "//section[.//h1]//a[@href='/auth/signup' and contains(.,'Try it free')]";
    private static final String XPATH_STYLES_BOTTOM_TRY_FREE_BTN =
            "//section[.//h2]//a[@href='/auth/signup' and contains(.,'Try it free')]";
    private static final String XPATH_STYLES_FEEDBACK_FAB_BTN =
            "//button[@aria-label='Give feedback']";

    private final TextBox inputSearch;
    private final Dropdown selectSpace;
    private final Dropdown selectRegion;
    private final Dropdown selectEra;
    private final BaseElement labelShowingCount;
    private final Locator locatorAnyStyleCard;
    private final Link linkCardArtDeco;
    private final Link linkCardArtNouveau;
    private final Link linkCardArtsAndCrafts;
    private final Link linkCardBalinese;
    private final Link linkCardBaroque;
    private final Link linkCardBauhaus;
    private final Link linkCardBengalBungalow;
    private final Link linkCardBiophilic;
    private final Link linkCardBrutalism;
    private final Link linkCardByzantine;
    private final Link linkCardChettinad;
    private final Link linkCardSiheyuan;
    private final Link linkCardColonialRevival;
    private final Link linkCardConstructivism;
    private final Link linkCardContemporary;
    private final Link linkCardCraftsman;
    private final Link linkCardDeconstructivism;
    private final Link linkCardEthiopian;
    private final Link linkCardBahayNaBato;
    private final Link linkCardFujianTulou;
    private final Link linkCardGeorgian;
    private final Link linkCardGothic;
    private final Link linkCardWindTower;
    private final Link linkCardIndoSaracenic;
    private final Button buttonShowMore;
    private final Link linkHeroTryFree;
    private final Link linkBottomTryFree;
    private final Button buttonFeedbackFab;

    public HauseyStyles(Page page) {
        super(page);
        this.inputSearch = new TextBox(page.locator(XPATH_STYLES_SEARCH_INPUT), "txt_Styles_Search");
        this.selectSpace = new Dropdown(page.locator(XPATH_STYLES_SELECT_SPACE), "ddl_Styles_Space");
        this.selectRegion = new Dropdown(page.locator(XPATH_STYLES_SELECT_REGION), "ddl_Styles_Region");
        this.selectEra = new Dropdown(page.locator(XPATH_STYLES_SELECT_ERA), "ddl_Styles_Era");
        this.labelShowingCount = new BaseElement(page.locator(XPATH_STYLES_SHOWING_COUNT_TEXT), "lbl_Styles_ShowingCount");
        this.locatorAnyStyleCard = page.locator(XPATH_STYLES_ANY_CARD);
        this.linkCardArtDeco = styleLink(XPATH_STYLE_CARD_ART_DECO, "lnk_Styles_CardArtDeco");
        this.linkCardArtNouveau = styleLink(XPATH_STYLE_CARD_ART_NOUVEAU, "lnk_Styles_CardArtNouveau");
        this.linkCardArtsAndCrafts = styleLink(XPATH_STYLE_CARD_ARTS_AND_CRAFTS, "lnk_Styles_CardArtsAndCrafts");
        this.linkCardBalinese = styleLink(XPATH_STYLE_CARD_BALINESE, "lnk_Styles_CardBalinese");
        this.linkCardBaroque = styleLink(XPATH_STYLE_CARD_BAROQUE, "lnk_Styles_CardBaroque");
        this.linkCardBauhaus = styleLink(XPATH_STYLE_CARD_BAUHAUS, "lnk_Styles_CardBauhaus");
        this.linkCardBengalBungalow = styleLink(XPATH_STYLE_CARD_BENGAL_BUNGALOW, "lnk_Styles_CardBengalBungalow");
        this.linkCardBiophilic = styleLink(XPATH_STYLE_CARD_BIOPHILIC, "lnk_Styles_CardBiophilic");
        this.linkCardBrutalism = styleLink(XPATH_STYLE_CARD_BRUTALISM, "lnk_Styles_CardBrutalism");
        this.linkCardByzantine = styleLink(XPATH_STYLE_CARD_BYZANTINE, "lnk_Styles_CardByzantine");
        this.linkCardChettinad = styleLink(XPATH_STYLE_CARD_CHETTINAD, "lnk_Styles_CardChettinad");
        this.linkCardSiheyuan = styleLink(XPATH_STYLE_CARD_SIHEYUAN, "lnk_Styles_CardSiheyuan");
        this.linkCardColonialRevival = styleLink(XPATH_STYLE_CARD_COLONIAL_REVIVAL, "lnk_Styles_CardColonialRevival");
        this.linkCardConstructivism = styleLink(XPATH_STYLE_CARD_CONSTRUCTIVISM, "lnk_Styles_CardConstructivism");
        this.linkCardContemporary = styleLink(XPATH_STYLE_CARD_CONTEMPORARY, "lnk_Styles_CardContemporary");
        this.linkCardCraftsman = styleLink(XPATH_STYLE_CARD_CRAFTSMAN, "lnk_Styles_CardCraftsman");
        this.linkCardDeconstructivism = styleLink(XPATH_STYLE_CARD_DECONSTRUCTIVISM, "lnk_Styles_CardDeconstructivism");
        this.linkCardEthiopian = styleLink(XPATH_STYLE_CARD_ETHIOPIAN, "lnk_Styles_CardEthiopian");
        this.linkCardBahayNaBato = styleLink(XPATH_STYLE_CARD_BAHAY_NA_BATO, "lnk_Styles_CardBahayNaBato");
        this.linkCardFujianTulou = styleLink(XPATH_STYLE_CARD_FUJIAN_TULOU, "lnk_Styles_CardFujianTulou");
        this.linkCardGeorgian = styleLink(XPATH_STYLE_CARD_GEORGIAN, "lnk_Styles_CardGeorgian");
        this.linkCardGothic = styleLink(XPATH_STYLE_CARD_GOTHIC, "lnk_Styles_CardGothic");
        this.linkCardWindTower = styleLink(XPATH_STYLE_CARD_WIND_TOWER, "lnk_Styles_CardWindTower");
        this.linkCardIndoSaracenic = styleLink(XPATH_STYLE_CARD_INDO_SARACENIC, "lnk_Styles_CardIndoSaracenic");
        this.buttonShowMore = new Button(page.locator(XPATH_STYLES_SHOW_MORE_BTN), "btn_Styles_ShowMore");
        this.linkHeroTryFree = styleLink(XPATH_STYLES_HERO_TRY_FREE_BTN, "lnk_Styles_HeroTryFree");
        this.linkBottomTryFree = styleLink(XPATH_STYLES_BOTTOM_TRY_FREE_BTN, "lnk_Styles_BottomTryFree");
        this.buttonFeedbackFab = new Button(page.locator(XPATH_STYLES_FEEDBACK_FAB_BTN), "btn_Styles_FeedbackFab");
    }

    public void openStylesPage() {
        LOGGER.info("[ACTION] Open Hausey styles page");
        navigateTo(EnvironmentConfig.getApplicationUrl(UrlConstants.STYLES_PAGE_PATH));
        LOGGER.info("[ACTION] Open Hausey styles page completed");
    }

    public void verifyStylesPageLoaded() {
        LOGGER.info("[ACTION] Verify Hausey styles page loaded");
        String currentUrl = getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains(UrlConstants.STYLES_PAGE_PATH),
                "Expected styles URL to contain " + UrlConstants.STYLES_PAGE_PATH + " but was " + currentUrl);
        inputSearch.shouldBeVisible();
        labelShowingCount.shouldBeVisible();
        LOGGER.info("[ACTION] Verify Hausey styles page loaded completed");
    }

    public void verifyDesignStyleCatalogVisible() {
        LOGGER.info("[ACTION] Verify Design style catalog heading visible");
        new BaseElement(page.getByText("Design style catalog"), "lbl_Styles_DesignStyleCatalog")
                .shouldBeVisible();
        LOGGER.info("[ACTION] Verify Design style catalog heading visible completed");
    }

    public void clickShowMoreUntilHidden() {
        LOGGER.info("[ACTION] Click Show more until all styles are loaded");
        Locator showMoreBtn = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(SHOW_MORE_BUTTON_NAME));
        int clicks = 0;
        while (showMoreBtn.count() > 0
                && showMoreBtn.first().isVisible()
                && clicks < MAX_SHOW_MORE_CLICKS) {
            showMoreBtn.first().scrollIntoViewIfNeeded();
            showMoreBtn.first().click();
            clicks++;
        }
        Assert.assertEquals(
                showMoreBtn.count(),
                0,
                "Show more button should not be present after loading all styles");
        LOGGER.info("[ACTION] Click Show more until all styles are loaded completed after {} clicks", clicks);
    }

    public List<String> getAllStyleNames() {
        LOGGER.info("[ACTION] Get all style names from catalog cards");
        Locator styleLinks = getStyleCardLinks();
        int count = styleLinks.count();
        List<String> styleNames = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String styleName = extractStyleNameBeforeDesign(getStyleLinkText(styleLinks.nth(i)));
            if (!styleName.isBlank()) {
                styleNames.add(styleName);
            }
        }
        LOGGER.info("[ACTION] Get all style names completed with count: {}", styleNames.size());
        return styleNames;
    }

    public void verifySearchResultsMatch(String styleName) {
        LOGGER.info("[ACTION] Verify search results match: {}", styleName);
        Locator styleLinks = getStyleCardLinks().filter(new Locator.FilterOptions().setVisible(true));
        styleLinks.first().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        int count = styleLinks.count();
        Assert.assertTrue(count > 0, "Expected at least one style card for search: " + styleName);

        boolean foundExactMatch = false;
        for (int i = 0; i < count; i++) {
            String cardName = getStyleLinkText(styleLinks.nth(i));
            if (cardName.equalsIgnoreCase(styleName)) {
                foundExactMatch = true;
                break;
            }
        }
        Assert.assertTrue(
                foundExactMatch,
                "Expected search results to include a style card named '" + styleName + "'");
        LOGGER.info("[ACTION] Verify search results match completed: {}", styleName);
    }

    public void search(String keyword) {
        LOGGER.info("[ACTION] Search styles with keyword: {}", keyword);
        Locator searchBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions().setName(Pattern.compile("Search: japandi.*")));
        searchBox.scrollIntoViewIfNeeded();
        searchBox.clear();
        searchBox.fill(keyword);
        LOGGER.info("[ACTION] Search styles completed");
    }

    public void selectSpace(String value) {
        selectSpace.scrollIntoView();
        selectSpace.selectByValue(value);
    }

    public void selectRegion(String value) {
        selectRegion.scrollIntoView();
        selectRegion.selectByValue(value);
    }

    public void selectEra(String value) {
        selectEra.scrollIntoView();
        selectEra.selectByValue(value);
    }

    public String getShowingCountText() {
        labelShowingCount.scrollIntoView();
        return labelShowingCount.getText();
    }

    public int getStyleCardCount() {
        int count = locatorAnyStyleCard.count();
        LOGGER.info("[ACTION] Get style card count with result: {}", count);
        return count;
    }

    public void clickShowMore() {
        LOGGER.info("[ACTION] Click Styles Show 24 more button");
        buttonShowMore.scrollIntoView();
        buttonShowMore.clickButton();
        LOGGER.info("[ACTION] Click Styles Show 24 more button completed");
    }

    public void clickHeroTryFree() {
        clickSignupLink(linkHeroTryFree, "hero Try it free");
    }

    public void clickBottomTryFree() {
        clickSignupLink(linkBottomTryFree, "bottom Try it free");
    }

    public void clickFeedbackFab() {
        LOGGER.info("[ACTION] Click Styles feedback FAB button");
        buttonFeedbackFab.scrollIntoView();
        buttonFeedbackFab.clickButton();
        LOGGER.info("[ACTION] Click Styles feedback FAB button completed");
    }

    public void clickArtDecoCard() {
        clickStyleCard(linkCardArtDeco, "/styles/art_deco", "Art Deco");
    }

    public void clickArtNouveauCard() {
        clickStyleCard(linkCardArtNouveau, "/styles/art_nouveau", "Art Nouveau");
    }

    public void clickArtsAndCraftsCard() {
        clickStyleCard(linkCardArtsAndCrafts, "/styles/arts_and_crafts", "Arts and Crafts");
    }

    public void clickBalineseCard() {
        clickStyleCard(linkCardBalinese, "/styles/balinese", "Balinese");
    }

    public void clickBaroqueCard() {
        clickStyleCard(linkCardBaroque, "/styles/baroque", "Baroque");
    }

    public void clickBauhausCard() {
        clickStyleCard(linkCardBauhaus, "/styles/bauhaus", "Bauhaus");
    }

    public void clickBengalBungalowCard() {
        clickStyleCard(linkCardBengalBungalow, "/styles/bengal_bungalow", "Bengal Bungalow");
    }

    public void clickBiophilicCard() {
        clickStyleCard(linkCardBiophilic, "/styles/biophilic", "Biophilic");
    }

    public void clickBrutalismCard() {
        clickStyleCard(linkCardBrutalism, "/styles/brutalism", "Brutalism");
    }

    public void clickByzantineCard() {
        clickStyleCard(linkCardByzantine, "/styles/byzantine", "Byzantine");
    }

    public void clickChettinadCard() {
        clickStyleCard(linkCardChettinad, "/styles/chettinad", "Chettinad");
    }

    public void clickSiheyuanCard() {
        clickStyleCard(linkCardSiheyuan, "/styles/chinese_courtyard_siheyuan", "Chinese Courtyard Siheyuan");
    }

    public void clickColonialRevivalCard() {
        clickStyleCard(linkCardColonialRevival, "/styles/colonial_revival", "Colonial Revival");
    }

    public void clickConstructivismCard() {
        clickStyleCard(linkCardConstructivism, "/styles/constructivism", "Constructivism");
    }

    public void clickContemporaryCard() {
        clickStyleCard(linkCardContemporary, "/styles/contemporary", "Contemporary");
    }

    public void clickCraftsmanCard() {
        clickStyleCard(linkCardCraftsman, "/styles/craftsman", "Craftsman");
    }

    public void clickDeconstructivismCard() {
        clickStyleCard(linkCardDeconstructivism, "/styles/deconstructivism", "Deconstructivism");
    }

    public void clickEthiopianCard() {
        clickStyleCard(linkCardEthiopian, "/styles/ethiopian_highland_vernacular", "Ethiopian Highland Vernacular");
    }

    public void clickBahayNaBatoCard() {
        clickStyleCard(linkCardBahayNaBato, "/styles/filipino_bahay_na_bato", "Filipino Bahay Na Bato");
    }

    public void clickFujianTulouCard() {
        clickStyleCard(linkCardFujianTulou, "/styles/fujian_tulou", "Fujian Tulou");
    }

    public void clickGeorgianCard() {
        clickStyleCard(linkCardGeorgian, "/styles/georgian", "Georgian");
    }

    public void clickGothicCard() {
        clickStyleCard(linkCardGothic, "/styles/gothic", "Gothic");
    }

    public void clickWindTowerCard() {
        clickStyleCard(linkCardWindTower, "/styles/gulf_wind_tower_house", "Gulf Wind Tower House");
    }

    public void clickIndoSaracenicCard() {
        clickStyleCard(linkCardIndoSaracenic, "/styles/indo_saracenic", "Indo Saracenic");
    }

    private Locator getStyleCardLinks() {
        return page.locator("a[href*='/styles/']")
                .filter(new Locator.FilterOptions().setHas(page.locator("h3")));
    }

    private String getStyleLinkText(Locator styleLink) {
        Locator heading = styleLink.locator("h3");
        if (heading.count() > 0) {
            String headingText = heading.first().textContent();
            if (headingText != null && !headingText.isBlank()) {
                return headingText.trim();
            }
        }

        String accessibleName = styleLink.getAttribute("aria-label");
        if (accessibleName == null || accessibleName.isBlank()) {
            accessibleName = styleLink.textContent();
        }
        return extractStyleNameBeforeDesign(accessibleName);
    }

    private String extractStyleNameBeforeDesign(String fullText) {
        if (fullText == null || fullText.isBlank()) {
            return "";
        }
        String[] markers = {" both ·", " interior ·", " exterior ·", " design"};
        int cutIndex = fullText.length();
        String lowerText = fullText.toLowerCase();
        for (String marker : markers) {
            int index = lowerText.indexOf(marker.toLowerCase());
            if (index > 0 && index < cutIndex) {
                cutIndex = index;
            }
        }
        if (cutIndex < fullText.length()) {
            return fullText.substring(0, cutIndex).trim();
        }
        return fullText.trim();
    }

    private Link styleLink(String xpath, String elementName) {
        return new Link(page.locator(xpath), elementName);
    }

    private void clickStyleCard(Link link, String stylePath, String styleName) {
        LOGGER.info("[ACTION] Click Styles card - {}", styleName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(stylePath);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Styles card - {} completed - navigated to {}", styleName, targetUrl);
    }

    private void clickSignupLink(Link link, String linkName) {
        LOGGER.info("[ACTION] Click Styles {} link", linkName);
        String targetUrl = EnvironmentConfig.getApplicationUrl(UrlConstants.SIGN_UP_PAGE_PATH);
        String normalizedTargetUrl = normalizeUrl(targetUrl);
        link.scrollIntoView();
        link.clickLink();
        page.waitForURL(url -> normalizeUrl(url).equals(normalizedTargetUrl));
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
        LOGGER.info("[ACTION] Click Styles {} link completed - navigated to {}", linkName, targetUrl);
    }

    private String normalizeUrl(String url) {
        return url.endsWith("/") ? url : url + "/";
    }
}
