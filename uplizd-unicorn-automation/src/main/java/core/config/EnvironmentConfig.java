package core.config;

import java.net.URI;

public final class EnvironmentConfig {

    private static final String DEFAULT_BROWSER = "chromium";
    private static final String DEFAULT_VIEWPORT_MODE = "fullscreen";
    private static final int DEFAULT_SLOW_MO_MS = 0;
    private static final int DEFAULT_VIEWPORT_WIDTH = 1920;
    private static final int DEFAULT_VIEWPORT_HEIGHT = 1080;

    private EnvironmentConfig() {
    }

    public static String getBaseUrl() {
        return require("BASE_URL");
    }

    public static String getBaseOrigin() {
        URI baseUri = URI.create(getBaseUrl());
        StringBuilder origin = new StringBuilder()
                .append(baseUri.getScheme())
                .append("://")
                .append(baseUri.getHost());

        if (baseUri.getPort() != -1) {
            origin.append(":").append(baseUri.getPort());
        }
        return origin.toString();
    }

    public static String getApplicationUrl(String path) {
        String normalizedPath = path.startsWith("/") ? path : "/" + path;
        return getBaseOrigin() + normalizedPath;
    }

    public static String getUplizdMainUrl() {
        return require("UPLIZD_MAIN_URL");
    }

    public static String getPortalSignUpUrl() {
        return require("UPLIZD_PORTAL_SIGN_UP_URL");
    }

    public static String getUplizdSolutionsUrl() {
        return require("UPLIZD_SOLUTIONS_URL");
    }

    public static String getBrowser() {
        String browser = ConfigReader.get("BROWSER");
        return browser == null || browser.isBlank() ? DEFAULT_BROWSER : browser;
    }

    public static String getBrowserChannel() {
        String browserChannel = ConfigReader.get("BROWSER_CHANNEL");
        return browserChannel == null || browserChannel.isBlank() ? null : browserChannel.trim();
    }

    public static boolean isHeadless() {
        String headless = ConfigReader.get("HEADLESS");
        if (headless == null) {
            return false; // Mặc định là không headless
        }
        return Boolean.parseBoolean(headless);
    }

    public static int getSlowMoMs() {
        String slowMoMs = ConfigReader.get("SLOW_MO_MS");
        if (slowMoMs == null || slowMoMs.isBlank()) {
            return DEFAULT_SLOW_MO_MS;
        }

        try {
            int parsedSlowMoMs = Integer.parseInt(slowMoMs);
            if (parsedSlowMoMs < 0) {
                throw new IllegalArgumentException("SLOW_MO_MS must be greater than or equal to 0.");
            }
            return parsedSlowMoMs;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("SLOW_MO_MS must be a valid integer. Actual value: " + slowMoMs, exception);
        }
    }

    public static String getViewportMode() {
        String viewportMode = ConfigReader.get("VIEWPORT_MODE");
        if (viewportMode == null || viewportMode.isBlank()) {
            return DEFAULT_VIEWPORT_MODE;
        }

        String normalizedViewportMode = viewportMode.trim().toLowerCase();
        if (!"fullscreen".equals(normalizedViewportMode) && !"fixed".equals(normalizedViewportMode)) {
            throw new IllegalArgumentException("VIEWPORT_MODE must be fullscreen or fixed. Actual value: " + viewportMode);
        }
        return normalizedViewportMode;
    }

    public static boolean isFullscreenViewport() {
        return "fullscreen".equals(getViewportMode());
    }

    public static int getViewportWidth() {
        return getPositiveInteger("VIEWPORT_WIDTH", DEFAULT_VIEWPORT_WIDTH);
    }

    public static int getViewportHeight() {
        return getPositiveInteger("VIEWPORT_HEIGHT", DEFAULT_VIEWPORT_HEIGHT);
    }

    private static String require(String key) {
        String value = ConfigReader.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required config: " + key);
        }
        return value;
    }

    private static int getPositiveInteger(String key, int defaultValue) {
        String value = ConfigReader.get(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }

        try {
            int parsedValue = Integer.parseInt(value);
            if (parsedValue <= 0) {
                throw new IllegalArgumentException(key + " must be greater than 0.");
            }
            return parsedValue;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(key + " must be a valid integer. Actual value: " + value, exception);
        }
    }
}
