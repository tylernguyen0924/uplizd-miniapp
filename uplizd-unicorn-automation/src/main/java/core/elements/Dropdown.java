package core.elements;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.SelectOption;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Dropdown extends BaseElement {

    private static final Logger LOGGER = LoggerFactory.getLogger(Dropdown.class);

    public Dropdown(Locator locator, String elementName) {
        super(locator, elementName);
    }

    public void selectByValue(String value) {
        shouldBeVisible();
        LOGGER.info("[ACTION] Select dropdown: {} by value: {}", elementName, value);
        locator.selectOption(value);
        LOGGER.info("[ACTION] Select dropdown completed: {}", elementName);
    }

    public void selectByLabel(String label) {
        shouldBeVisible();
        LOGGER.info("[ACTION] Select dropdown: {} by label: {}", elementName, label);
        locator.selectOption(new SelectOption().setLabel(label));
        LOGGER.info("[ACTION] Select dropdown completed: {}", elementName);
    }
}
