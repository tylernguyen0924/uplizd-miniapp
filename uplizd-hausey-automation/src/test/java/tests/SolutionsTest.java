package tests;

import core.constants.UrlConstants;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HauseyHomePage;
import pages.HauseySolutions;
import pages.component.HeaderComponent;
import tests.base.BaseTest;

public class SolutionsTest extends BaseTest {

    private HauseyHomePage homePage;
    private HeaderComponent header;
    private HauseySolutions solutions;

    @BeforeMethod
    public void setUpPage() {
        homePage = new HauseyHomePage(page);
        header = new HeaderComponent(page);
        solutions = header.solutions();
        homePage.openHomePage();
    }

    @Test
    public void solutions_Remodelers_navigatesToCorrectPage() {
        solutions.clickRemodelers();
        solutions.verifySolutionPageLoaded(UrlConstants.REMODELERS_PAGE_PATH, "Win remodeling projects");
    }

    @Test
    public void solutions_KitchenBath_navigatesToCorrectPage() {
        solutions.clickKitchenBath();
        solutions.verifySolutionPageLoaded(UrlConstants.KITCHEN_BATH_PAGE_PATH, "For kitchen & bath remodelers");
    }

    @Test
    public void solutions_Exterior_navigatesToCorrectPage() {
        solutions.clickExterior();
        solutions.verifySolutionPageLoaded(UrlConstants.EXTERIOR_PAGE_PATH, "For exterior remodelers");
    }

    @Test
    public void solutions_DesignBuild_navigatesToCorrectPage() {
        solutions.clickDesignBuild();
        solutions.verifySolutionPageLoaded(UrlConstants.DESIGN_BUILD_PAGE_PATH, "For design-build firms");
    }

    @Test
    public void solutions_PreSales_navigatesToCorrectPage() {
        solutions.clickPreSales();
        solutions.verifySolutionPageLoaded(UrlConstants.PRE_SALES_PAGE_PATH, "Pre-sales visualization");
    }

    @Test
    public void solutions_Designers_navigatesToCorrectPage() {
        solutions.clickDesigners();
        solutions.verifySolutionPageLoaded(UrlConstants.DESIGNERS_PAGE_PATH, "For Interior Designers");
    }

    @Test
    public void solutions_ElementSwap_navigatesToCorrectPage() {
        solutions.clickElementSwap();
        solutions.verifySolutionPageLoaded(UrlConstants.ELEMENT_SWAP_PAGE_PATH, "Pro feature");
    }

    @Test
    public void solutions_Realtors_navigatesToCorrectPage() {
        solutions.clickRealtors();
        solutions.verifySolutionPageLoaded(UrlConstants.FOR_REALTORS_PAGE_PATH, "For real estate agents");
    }

    @Test
    public void solutions_VirtualStaging_navigatesToCorrectPage() {
        solutions.clickVirtualStaging();
        solutions.verifySolutionPageLoaded(UrlConstants.VIRTUAL_STAGING_PAGE_PATH, "Virtual staging for real");
    }
}
