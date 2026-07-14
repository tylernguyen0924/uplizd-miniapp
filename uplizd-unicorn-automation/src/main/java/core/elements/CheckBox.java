package core.elements;

import com.microsoft.playwright.Locator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckBox extends BaseElement {

    private static final Logger LOGGER = LoggerFactory.getLogger(CheckBox.class);

    public CheckBox(Locator locator, String elementName) {
        super(locator, elementName);
    }

    public void check() {
        shouldBeVisible();
        LOGGER.info("[ACTION] Check element: {}", elementName);
        locator.check();
        LOGGER.info("[ACTION] Check element completed: {}", elementName);
    }

    public void uncheck() {
        shouldBeVisible();
        LOGGER.info("[ACTION] Uncheck element: {}", elementName);
        locator.uncheck();
        LOGGER.info("[ACTION] Uncheck element completed: {}", elementName);
    }

    public void setChecked(boolean expectedStatus) {
        shouldBeVisible();
        LOGGER.info("[ACTION] Set checkbox: {} with expected status: {}", elementName, expectedStatus);
        if (expectedStatus) {
            locator.check();
        } else {
            locator.uncheck();
        }
        LOGGER.info("[ACTION] Set checkbox completed: {}", elementName);
    }

    public boolean isChecked() {
        shouldBeVisible();
        boolean checked = locator.isChecked();
        LOGGER.info("[ACTION] Check checkbox status: {} with result: {}", elementName, checked);
        return checked;
    }
}
