package core.elements;

import com.microsoft.playwright.Locator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Link extends BaseElement {

    private static final Logger LOGGER = LoggerFactory.getLogger(Link.class);

    public Link(Locator locator, String elementName) {
        super(locator, elementName);
    }

    public void clickLink() {
        click();
    }

    public void openHrefInNewTab() {
        shouldBeVisible();
        LOGGER.info("[ACTION] Open href in new tab from link: {}", elementName);
        locator.evaluate("element => window.open(element.href, '_blank')");
        LOGGER.info("[ACTION] Open href in new tab from link completed: {}", elementName);
    }
}
