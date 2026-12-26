package ru.sergeev.hw9.config;

import org.aeonbits.owner.ConfigFactory;

public class ConfigReader {
    public static final PropertiesConfig config =
            ConfigFactory.create(PropertiesConfig.class, System.getProperties());
}
