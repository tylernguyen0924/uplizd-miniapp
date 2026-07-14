package core.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class ConfigReader {

    private static final String DEFAULT_ENV = "production";
    private static final Properties PROPERTIES = new Properties();

    static {
        loadProperties();
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }

        String environmentValue = System.getenv(key);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue.trim();
        }

        String propertyValue = PROPERTIES.getProperty(key);
        return propertyValue == null ? null : propertyValue.trim();
    }

    private static void loadProperties() {
        String env = resolveEnvironment();
        String configPath = "config/" + env + ".properties";
        Path rootConfigPath = Path.of(configPath);

        try (InputStream inputStream = Files.exists(rootConfigPath)
                ? Files.newInputStream(rootConfigPath)
                : ConfigReader.class.getClassLoader().getResourceAsStream(configPath)) {
            if (inputStream == null) {
                throw new IllegalStateException("Config file not found: " + configPath);
            }
            PROPERTIES.load(inputStream);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load config file: " + configPath, exception);
        }
    }

    private static String resolveEnvironment() {
        String systemEnv = firstAvailable(System.getProperty("env"), System.getProperty("ENV"));
        if (systemEnv != null && !systemEnv.isBlank()) {
            return systemEnv.trim();
        }

        String environmentEnv = firstAvailable(System.getenv("env"), System.getenv("ENV"));
        if (environmentEnv != null && !environmentEnv.isBlank()) {
            return environmentEnv.trim();
        }

        return DEFAULT_ENV;
    }

    private static String firstAvailable(String firstValue, String secondValue) {
        if (firstValue != null && !firstValue.isBlank()) {
            return firstValue;
        }
        return secondValue;
    }
}
