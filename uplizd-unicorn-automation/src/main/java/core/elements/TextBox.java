package core.elements;

import com.microsoft.playwright.Locator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TextBox extends BaseElement {

    private static final Logger LOGGER = LoggerFactory.getLogger(TextBox.class);

    public TextBox(Locator locator, String elementName) {
        super(locator, elementName);
    }

    public void fill(String value) {
        shouldBeVisible();
        LOGGER.info("[ACTION] Fill element: {} with value: {}", elementName, value);
        locator.fill(value);
        LOGGER.info("[ACTION] Fill element completed: {}", elementName);
    }

    public void clearAndFill(String value) {
        shouldBeVisible();
        LOGGER.info("[ACTION] Clear and fill element: {} with value: {}", elementName, value);
        locator.clear();
        locator.fill(value);
        LOGGER.info("[ACTION] Clear and fill element completed: {}", elementName);
    }

    public void clearAndFillMasked(String value) {
        shouldBeVisible();
        LOGGER.info("[ACTION] Clear and fill element: {} with masked value", elementName);
        locator.clear();
        locator.fill(value);
        LOGGER.info("[ACTION] Clear and fill element completed: {}", elementName);
    }

    public String getValue() {
        shouldBeVisible();
        String value = locator.inputValue();
        LOGGER.info("[ACTION] Get value from element: {} with value: {}", elementName, value);
        return value;
    }
}
