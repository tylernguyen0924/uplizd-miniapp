package handlers.solutions;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public final class UplizdSolutionsHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(UplizdSolutionsHandler.class);

    private static final String XPATH_SOLUTION_DETAIL_TITLE =
            "(//div[contains(@class,'title-premium')])[1]";
    private static final String XPATH_SOLUTION_DETAIL_DESCRIPTION =
            "(//div[contains(@class,'pt-3') and contains(@class,'leading-relaxed') and contains(@class,'font-medium')])[1]";

    private UplizdSolutionsHandler() {
    }

    public static void verifySolutionDetail(Page solutionPage, SolutionTemplateData expectedTemplate) {
        LOGGER.info("[ACTION] Verify Uplizd solution detail for template: {}", expectedTemplate.title());
        solutionPage.waitForLoadState(LoadState.DOMCONTENTLOADED);

        String actualUrl = normalizeUrl(solutionPage.url());
        String expectedUrl = normalizeUrl(expectedTemplate.href());
        LOGGER.info("[ACTION] Verify solution detail URL. Expected: {}, Actual: {}", expectedUrl, actualUrl);
        Assert.assertEquals(actualUrl, expectedUrl, "Solution detail URL should match GO template href.");

        String actualTitle = normalizeText(solutionPage.locator(XPATH_SOLUTION_DETAIL_TITLE).textContent());
        String actualDescription = normalizeText(solutionPage.locator(XPATH_SOLUTION_DETAIL_DESCRIPTION).textContent());

        Assert.assertEquals(
                actualTitle,
                normalizeText(expectedTemplate.title()),
                "Solution detail title should match GO template title.");
        Assert.assertEquals(
                actualDescription,
                normalizeText(expectedTemplate.description()),
                "Solution detail description should match GO template description.");
        LOGGER.info("[ACTION] Verify Uplizd solution detail completed");
    }

    private static String normalizeText(String value) {
        return value == null ? "" : value.replaceAll("\\s+", " ").trim();
    }

    private static String normalizeUrl(String url) {
        if (url == null || url.isBlank()) {
            return url;
        }
        return url.endsWith("/") ? url : url + "/";
    }
}
