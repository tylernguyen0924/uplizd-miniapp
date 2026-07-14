package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HauseyHomePage;
import pages.HauseyStyles;
import pages.component.HeaderComponent;
import tests.base.BaseTest;

import java.util.List;

public class StylesTest extends BaseTest {

    private HauseyHomePage homePage;
    private HeaderComponent header;
    private HauseyStyles styles;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HauseyHomePage(page);
        header = new HeaderComponent(page);
        styles = header.styles();
        homePage.openHomePage();
    }

    @Test
    public void styles_HeaderNav_navigatesToCatalogPage() {
        // Act
        header.clickNavStyles();

        // Assert
        styles.verifyStylesPageLoaded();
        styles.verifyDesignStyleCatalogVisible();
    }

    @Test
    public void styles_ShowMore_loadsAllStyleCards() {
        // Arrange
        header.clickNavStyles();
        styles.verifyStylesPageLoaded();

        // Act
        styles.clickShowMoreUntilHidden();
    }

    @Test
    public void styles_Search_eachStyleReturnsMatchingResult() {
        // Arrange
        header.clickNavStyles();
        styles.verifyStylesPageLoaded();
        styles.clickShowMoreUntilHidden();
        List<String> styleNames = styles.getAllStyleNames();

        // Act & Assert
        for (String styleName : styleNames) {
            styles.search(styleName);
            styles.verifySearchResultsMatch(styleName);
        }
    }
}
