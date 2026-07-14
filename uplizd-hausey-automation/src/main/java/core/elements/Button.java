package core.elements;

import com.microsoft.playwright.Locator;

public class Button extends BaseElement {

    public Button(Locator locator, String elementName) {
        super(locator, elementName);
    }

    public void clickButton() {
        click();
    }
}
