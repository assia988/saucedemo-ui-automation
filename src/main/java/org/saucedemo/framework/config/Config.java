package org.saucedemo.framework.config;


import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {

    private static final Properties PROPERTIES = new Properties();

    static {
        try(InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new RuntimeException("config.properties is not found");
            }
            PROPERTIES.load(in);
        } catch (IOException exception) {
            throw new RuntimeException("Failed to load configuration", exception);
        }
    }

    public static String get(String key) {
        String value = PROPERTIES.getProperty(key);
        return value != null ? value : StringUtils.EMPTY;
    }

    public static int getInt(String key, int defaultValue) {
        String value = PROPERTIES.getProperty(key);
        return StringUtils.isBlank(value) ? defaultValue : Integer.parseInt(value);
    }



}
