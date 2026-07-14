package core.elements;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseElement {

    private static final Logger LOGGER = LoggerFactory.getLogger(BaseElement.class);

    protected final Locator locator;
    protected final String elementName;

    public BaseElement(Locator locator, String elementName) {
        this.locator = locator;
        this.elementName = elementName;
    }

    public void click() {
        shouldBeVisible();
        LOGGER.info("[ACTION] Click element: {}", elementName);
        locator.click();
        LOGGER.info("[ACTION] Click element completed: {}", elementName);
    }

    public void shouldBeVisible() {
        LOGGER.info("[ACTION] Wait element visible: {}", elementName);
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        LOGGER.info("[ACTION] Element visible: {}", elementName);
    }

    public void shouldBeVisible(double timeout) {
        LOGGER.info("[ACTION] Wait element visible: {} with timeout: {}", elementName, timeout);
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(timeout));
        LOGGER.info("[ACTION] Element visible: {}", elementName);
    }

    public void shouldBeHidden() {
        LOGGER.info("[ACTION] Wait element hidden: {}", elementName);
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        LOGGER.info("[ACTION] Element hidden: {}", elementName);
    }

    public boolean isVisible() {
        boolean visible = locator.isVisible();
        LOGGER.info("[ACTION] Check element visible: {} with result: {}", elementName, visible);
        return visible;
    }

    public String getText() {
        shouldBeVisible();
        String text = locator.textContent().trim();
        LOGGER.info("[ACTION] Get text from element: {} with value: {}", elementName, text);
        return text;
    }

    public void scrollIntoView() {
        LOGGER.info("[ACTION] Scroll to element: {}", elementName);
        locator.scrollIntoViewIfNeeded();
        LOGGER.info("[ACTION] Scroll to element completed: {}", elementName);
    }

    public void hover() {
        shouldBeVisible();
        LOGGER.info("[ACTION] Hover element: {}", elementName);
        locator.hover();
        LOGGER.info("[ACTION] Hover element completed: {}", elementName);
    }
}
