package ru.sergeev.hw9;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import ru.sergeev.hw9.driver.AppiumDriver;

import static ru.sergeev.hw9.helper.ExecuteHelper.exec;

@Tag("android")
public abstract class BaseTest extends AppiumDriver {

    public void init(String app) {
        setAppPath(app);

        driver = createDriver();
        WebDriverRunner.setWebDriver(driver);

        disableAnimation();
    }

    @AfterEach
    public void ternDown() {
        Selenide.closeWebDriver();
    }

    private static void disableAnimation() {
        String adb = System.getenv("ANDROID_HOME") + "\\platform-tools\\adb.exe";
        exec(adb + " shell settings put global window_animation_scale 0");
        exec(adb + " shell settings put global transition_animation_scale 0");
        exec(adb + " shell settings put global animator_duration_scale 0");
    }
}
