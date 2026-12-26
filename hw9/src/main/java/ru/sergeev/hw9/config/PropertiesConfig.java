package ru.sergeev.hw9.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:env",
        "system:properties",
        "file:src/main/resources/configs/application.properties"
})
public interface PropertiesConfig extends Config {
    @Key("deviceName")
    String deviceName();
    @Key("platformName")
    String platformName();
    @Key("appPackage")
    String appPackage();
    @Key("appActivity")
    String appActivity();
    @Key("host")
    String host();
    @Key("port")
    String port();
    @Key("app")
    String app();
    @Key("deviseHost")
    String deviseHost();
}
