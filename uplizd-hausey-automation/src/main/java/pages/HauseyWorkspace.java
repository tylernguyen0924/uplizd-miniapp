package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import core.base.BasePage;
import core.elements.Button;
import core.elements.CheckBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

public class HauseyWorkspace extends BasePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HauseyWorkspace.class);

    public static final String DEFAULT_UPLOAD_IMAGE_NAME = "IMG_0650.png";
    private static final String UPLOAD_IMAGE_RESOURCE_DIR = "Pic/";

    private static final String XPATH_IMAGE_UPLOAD_INPUT =
            "//input[contains(@accept,'image/*,.jpg,.jpeg,.png,.webp,.heic,.heif')]";

    private static final int DESIGN_GENERATION_TIMEOUT_MS = 300_000;

    private final Button buttonStartNewDesign;
    private final Locator inputImageUpload;
    private final CheckBox checkboxMlsSaferMode;
    private final Button buttonGenerateLuxuryStyles;
    private final Locator headingAnalyzingSpace;

    public HauseyWorkspace(Page page) {
        super(page);
        this.buttonStartNewDesign = new Button(
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Start a new design")),
                "btn_Workspace_StartNewDesign");
        this.inputImageUpload = page.locator(XPATH_IMAGE_UPLOAD_INPUT);
        this.checkboxMlsSaferMode = new CheckBox(
                page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("MLS-safer mode (keep")),
                "chk_Workspace_MlsSaferMode");
        this.buttonGenerateLuxuryStyles = new Button(
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Generate 10 luxury styles")),
                "btn_Workspace_GenerateLuxuryStyles");
        this.headingAnalyzingSpace = page.getByRole(
                AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Analyzing your space…"));
    }

    public void clickStartNewDesign() {
        LOGGER.info("[ACTION] Click Start a new design button");
        buttonStartNewDesign.clickButton();
        LOGGER.info("[ACTION] Click Start a new design button completed");
    }

    public void uploadDesignImage(String imageFileName) {
        LOGGER.info("[ACTION] Upload design image: {}", imageFileName);
        Path imagePath = resolveUploadImagePath(imageFileName);
        inputImageUpload.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.ATTACHED));
        inputImageUpload.setInputFiles(imagePath);
        LOGGER.info("[ACTION] Upload design image completed: {}", imageFileName);
    }

    public void uploadDefaultDesignImage() {
        uploadDesignImage(DEFAULT_UPLOAD_IMAGE_NAME);
    }

    public void waitForImageUploadSuccess() {
        LOGGER.info("[ACTION] Wait for image upload success");
        checkboxMlsSaferMode.shouldBeVisible();
        LOGGER.info("[ACTION] Wait for image upload success completed");
    }

    public void enableMlsSaferMode() {
        LOGGER.info("[ACTION] Enable MLS-safer mode");
        checkboxMlsSaferMode.check();
        LOGGER.info("[ACTION] Enable MLS-safer mode completed");
    }

    public void clickGenerateLuxuryStyles() {
        LOGGER.info("[ACTION] Click Generate 10 luxury styles button");
        buttonGenerateLuxuryStyles.clickButton();
        LOGGER.info("[ACTION] Click Generate 10 luxury styles button completed");
    }

    public void waitForDesignComplete() {
        LOGGER.info("[ACTION] Wait for design generation to complete");
        headingAnalyzingSpace.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(DESIGN_GENERATION_TIMEOUT_MS));
        headingAnalyzingSpace.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(DESIGN_GENERATION_TIMEOUT_MS));
        LOGGER.info("[ACTION] Wait for design generation to complete finished");
    }

    public void createNewDesignWithDefaultImage() {
        LOGGER.info("[ACTION] Create new design with default image");
        clickStartNewDesign();
        uploadDefaultDesignImage();
        waitForImageUploadSuccess();
        enableMlsSaferMode();
        clickGenerateLuxuryStyles();
        waitForDesignComplete();
        LOGGER.info("[ACTION] Create new design with default image completed");
    }

    private Path resolveUploadImagePath(String imageFileName) {
        String resourcePath = UPLOAD_IMAGE_RESOURCE_DIR + imageFileName;
        URL resource = getClass().getClassLoader().getResource(resourcePath);
        if (resource == null) {
            throw new IllegalStateException("Upload image not found in resources: " + resourcePath);
        }
        try {
            return Paths.get(resource.toURI());
        } catch (URISyntaxException exception) {
            throw new IllegalStateException("Invalid upload image path: " + resourcePath, exception);
        }
    }
}
