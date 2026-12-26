package ru.sergeev.hw9.pages.vkvideo;

import com.codeborne.selenide.SelenideElement;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import ru.sergeev.corecommon.exceptions.TestDefectException;
import ru.sergeev.hw9.pages.BasePage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static io.qameta.allure.Allure.step;
import static ru.sergeev.coreui.acts.BaseActs.checkTruth;
import static ru.sergeev.coreui.enums.AwaitEnum.*;
import static ru.sergeev.hw9.acts.BaseActs.takeScreenshot;
import static ru.sergeev.hw9.enums.vkvideo.VideoPlayerPageEnum.*;

public class VideoPlayerPage extends BasePage {
    private final SelenideElement videoView = $(AppiumBy.id(VIDEO_VIEW.getVal()))
            .as("Video view");
    private final SelenideElement videoProgress = $(AppiumBy.id(VIDEO_PROGRESS.getVal()));

    @Step("Проверяем, что отображается видео плеер")
    public VideoPlayerPage validatePage() {
        if (!videoView.is(visible)) {
            takeScreenshot();
            throw new TestDefectException("Странциа не отображается, " +
                    "проведите дебаг для выяления причины.");
        }

        return this;
    }

    @Step("Проверяем, воспроизводится ли видео")
    public VideoPlayerPage validateVideoIsPlayed() {
        int start = Integer.parseInt(getTimestamp(videoProgress));
        step("Кликаем на плеер, чтобы запустить", () -> {
            clickRequestElement(videoView, videoView.getAlias(), SEC_5.toDuration());
            awaitMill(SEC_2.getVal());
        });
        step("Кликаем еще раз, чтобы остановить", () -> {
            clickRequestElement(videoView, videoView.getAlias(), SEC_5.toDuration());
        });
        int end = Integer.parseInt(getTimestamp(videoProgress));
        step("Проверяем, что прогресс увеличился на " +
                getVideoProgress(start, end) + "сек.", () -> {
            checkTruth(getVideoProgress(start, end) > 0);
        });

        return this;
    }

    @Step("Проверяем, остановленно ли видео")
    public VideoPlayerPage validateVideoIsPaused() {
        step("Кликаем два раза на плеер, чтобы поставить на паузу", () -> {
            for (int i = 0; i < 2 ; i++) {
                clickRequestElement(videoView, videoView.getAlias(), SEC_5.toDuration());
                awaitMill(SEC_1.getVal());
            }
        });
        step("Проверяем, что прогресс не увеличился в течении 2-х сек.", () -> {
            int start = Integer.parseInt(getTimestamp(videoProgress));
            awaitMill(SEC_2.getVal());
            int end = Integer.parseInt(getTimestamp(videoProgress));
            checkTruth(getVideoProgress(start, end) <= 0);
        });

        return this;
    }

    private int getVideoProgress(int start, int end) {
        return end - start;
    }

    private String getTimestamp(SelenideElement element) {
        return element.shouldBe(visible).getText().replaceAll(".*:(\\d+)\\s*/.*", "$1");
    }
}
