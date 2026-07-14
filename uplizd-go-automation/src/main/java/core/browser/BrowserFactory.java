package core.browser;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import core.config.EnvironmentConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public final class BrowserFactory {

    private static final Logger LOGGER = LoggerFactory.getLogger(BrowserFactory.class);

    private BrowserFactory() {
    }

    public static Playwright createPlaywright() {
        LOGGER.info("[ACTION] Create Playwright instance");
        return Playwright.create();
    }

    public static Browser createBrowser(Playwright playwright) {
        String browserName = EnvironmentConfig.getBrowser().toLowerCase();
        int slowMoMs = EnvironmentConfig.getSlowMoMs();
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(EnvironmentConfig.isHeadless())
                .setSlowMo(slowMoMs);

        if ("chromium".equals(browserName)) {
            List<String> args = new ArrayList<>(List.of(
                    "--disable-blink-features=AutomationControlled",
                    "--disable-infobars",
                    "--no-sandbox",
                    "--disable-dev-shm-usage",
                    "--disable-web-security",
                    "--disable-features=VizDisplayCompositor",
                    "--disable-gpu"
            ));
            if (!EnvironmentConfig.isHeadless()) {
                args.add("--start-maximized");
            }
            launchOptions.setArgs(args);

            String browserChannel = EnvironmentConfig.getBrowserChannel();
            if (browserChannel != null && !browserChannel.isBlank()) {
                launchOptions.setChannel(browserChannel);
            }
        }

        LOGGER.info("[ACTION] Launch browser: {} with channel: {} headless: {} and slowMo: {}ms",
                browserName,
                EnvironmentConfig.getBrowserChannel(),
                EnvironmentConfig.isHeadless(),
                slowMoMs);

        return switch (browserName) {
            case "firefox" -> playwright.firefox().launch(launchOptions);
            case "webkit" -> playwright.webkit().launch(launchOptions);
            case "chromium" -> playwright.chromium().launch(launchOptions);
            default -> throw new IllegalArgumentException("Unsupported browser: " + browserName);
        };
    }
}
