package ru.sergeev.hw9.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import ru.sergeev.corecommon.exceptions.TestDefectException;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static io.qameta.allure.model.Parameter.Mode.HIDDEN;
import static java.lang.Thread.sleep;
import static ru.sergeev.coreui.acts.BaseActs.checkResult;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_5;
import static ru.sergeev.hw9.acts.BaseActs.takeScreenshot;
import static ru.sergeev.hw9.enums.BaseEnum.*;

public class BasePage {
    private static final SelenideElement onboardingImg = $(AppiumBy.id(ONBOARDING_IMG.getVal()))
            .as("Onboarding img");
    private static final SelenideElement closeBtnLeft = $(AppiumBy.id(CLOSE_BTN_LEFT.getVal()))
            .as("Close btn left");
    private static final SelenideElement loginView = $(AppiumBy.id(LOGIN_VIEW.getVal()))
            .as("Login view");

    @Step("Закрываем всплывающее окно при запуске приложения")
    public void closeOnboardingImg(@Param(mode = HIDDEN) Duration duration) {
        if (exceptElementToBeVisible(onboardingImg, onboardingImg.getAlias(), duration)) {
            clickRequestElement(closeBtnLeft, closeBtnLeft.getAlias(), SEC_5.toDuration());
        }
    }

    @Step("Закрываем блок с авторизацией")
    public void closeLoginView(@Param(mode = HIDDEN) Duration duration,
                               @Param(mode = HIDDEN) double x,
                               @Param(mode = HIDDEN) double y) {
        if (exceptElementToBeVisible(loginView, loginView.getAlias(), duration)) {
            tapByCoordinatePercentage(x, y);
        }
    }

    @Step("Прокручиваем страницу до текста '{text}'")
    public void scrollToAnyElement(String text) {
        String uiSelector = String.format(
                "new UiScrollable(new UiSelector().scrollable(true).instance(0))" +
                ".scrollIntoView(new UiSelector().textContains(\"%s\").instance(0))", text);
        getWebDriver().findElement(AppiumBy.androidUIAutomator(uiSelector));
    }

    @Step("Проверка, отображается ли элемент '{name}' в течении '{duration}'")
    protected boolean exceptElementToBeVisible(SelenideElement element, String name, Duration duration) {
        return element.is(visible, duration);
    }

    @Step("Кликаем на '{name}'")
    protected void clickRequestElement(SelenideElement element, String name, Duration duration) {
        element.shouldBe(visible, duration).click();
    }

    @Step("Тап по координатам в процентах от ширены '{percentX}' и высоты '{percentY}'")
    protected void tapByCoordinatePercentage(double percentX, double percentY) {
        final var screenSize = getAndroidDriver().manage().window().getSize();
        final var screenWidth = screenSize.getWidth();
        final var screenHeight = screenSize.getHeight();

        int x = (int) (percentX * screenWidth);
        int y = (int) (percentY * screenHeight);

        final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        final var clickPosition = new Sequence(finger, 1);
        clickPosition.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        getAndroidDriver().perform(List.of(clickPosition));
    }

    @Step("Вставляем тескт: '{text}' в поле '{name}'")
    protected void injectTextIntoField(SelenideElement element, String name, String text,
                                       boolean clearBeforeInjection) {
        if (exceptElementToBeVisible(element, name, SEC_5.toDuration())) {
            if (clearBeforeInjection) {
                element.clear();
            }
            element.sendKeys(text);
        } else {
            takeScreenshot();
            throw new TestDefectException("Element '%s' not found", element);
        }
    }

    protected void awaitMill(long sec) {
        try {
            sleep(sec * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Step("Проверка, что открыто приложение '{appPackage}'")
    public void isAppOpened(String appPackage) {
        String currentPackage = getAndroidDriver().getCurrentPackage();
        checkResult(currentPackage, appPackage);
    }

    private AndroidDriver getAndroidDriver() {
        return (AndroidDriver) WebDriverRunner.getWebDriver();
    }
}