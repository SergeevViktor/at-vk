package ru.sergeev.hw9.driver;

import com.codeborne.selenide.Configuration;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;
import ru.sergeev.hw9.config.ConfigReader;
import ru.sergeev.hw9.helper.ApkHelper;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;

import static org.junit.jupiter.api.Assertions.assertTrue;

public abstract class AppiumDriver {
    protected WebDriver driver;
    private static final String DEVICE_NAME = ConfigReader.config.deviceName();
    private static final String PLATFORM_NAME = ConfigReader.config.platformName();
    private static final String REMOTE_HOST = ConfigReader.config.host();
    private static final String REMOTE_PORT = ConfigReader.config.port();
    private static String APP = ConfigReader.config.app();
    private static String APP_PACKAGE = ConfigReader.config.appPackage();
    private static String APP_ACTIVITY = ConfigReader.config.appActivity();

    public WebDriver createDriver() {
        Configuration.timeout = 10000;
        Configuration.browserSize = null;
        Configuration.browser = AppiumDriver.class.getName();

        try {
            return new AndroidDriver(URI.create("http://" +
                    REMOTE_HOST + ":" + REMOTE_PORT + "/").toURL(), getOptions());
        } catch (MalformedURLException e) {
            throw new RuntimeException("Не удалось подключиться к Appium серверу", e);
        }
    }

    private UiAutomator2Options getOptions() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(DEVICE_NAME);
        options.setPlatformName(PLATFORM_NAME);
        options.setAutomationName("UiAutomator2");

        options.setApp(getAbsolutePath(APP));
        options.setAppPackage(APP_PACKAGE);
        options.setAppActivity(APP_ACTIVITY);

        options.setCapability("appium:adbExecTimeout", 40000);
        options.setCapability("appium:androidInstallTimeout", 60000);
        options.setCapability("appium:autoGrantPermissions", true);
        options.setCapability("appium:disableAnimations", true);
        options.setCapability("appium:noReset", false);
        options.setCapability("appium:fullReset", false);

        return options;
    }

    protected static void setAppPath(String appPath) {
        APP = (appPath == null || appPath.isEmpty()) ? ConfigReader.config.app() : appPath;
        initApp(APP);
    }

    private static void initApp(String app) {
        ApkHelper apkHelper = new ApkHelper(app);
        APP_PACKAGE = APP_PACKAGE == null ? apkHelper.getAppPackage() : APP_PACKAGE;
        APP_ACTIVITY = APP_ACTIVITY == null ? apkHelper.getAppActivity() : APP_ACTIVITY;
    }

    private String getAbsolutePath(String path) {
        File file = new File(path);
        assertTrue(file.exists(), path + " not found");

        return file.getAbsolutePath();
    }
}
