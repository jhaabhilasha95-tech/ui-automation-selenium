package com.leadmanager.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

public class ConfigLoader {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = ConfigLoader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties not found on classpath");
            }
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config.properties", e);
        }
    }

    private ConfigLoader() {}

    public static String get(String key) {
        String fromSys = System.getProperty(key);
        if (isSet(fromSys)) {
            return fromSys;
        }
        String fromEnv = System.getenv(envKeyFor(key));
        if (isSet(fromEnv)) {
            return fromEnv;
        }
        return PROPS.getProperty(key);
    }

    private static boolean isSet(String value) {
        return value != null && !value.isEmpty();
    }

    private static String envKeyFor(String propertyKey) {
        return propertyKey.toUpperCase(Locale.ROOT).replace('.', '_');
    }
}
