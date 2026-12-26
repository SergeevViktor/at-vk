package ru.sergeev.hw9;

import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import ru.sergeev.hw9.acts.BaseActs;
import ru.sergeev.hw9.pages.vkvideo.MainPage;
import ru.sergeev.hw9.pages.vkvideo.VideoPlayerPage;

@Owner("sergeevva")
@Feature("ВК Видео")
public class VkVideoTests extends BaseTest {
    private static final String VK_VIDEO_PATH = "src/main/resources/apk/vkvideo-2_2.apk";
    private final BaseActs acts = new BaseActs();

    @BeforeEach
    public void before() {
        init(VK_VIDEO_PATH);
    }

    @DisplayName("Запуск приложения")
    @ParameterizedTest(name = ": ")
    @MethodSource("ru.sergeev.hw9.helper.DataProvider#providerAppOpened")
    public void appOpened(String exceptedApkPackage) {
        acts.open(MainPage.class)
                .someWait()
                .isAppOpened(exceptedApkPackage);
    }

    @DisplayName("Воспроизведение видео")
    @ParameterizedTest(name = ": ")
    @MethodSource("ru.sergeev.hw9.helper.DataProvider#providerVideoPlaybackIsPositive")
    public void videoPlayback(String textToSearch, String textInTitle) {
         acts.open(MainPage.class)
                 .validatePage()
                 .searchByText(textToSearch)
                 .openVideoByTextInTitle(textInTitle, VideoPlayerPage.class)
                 .validatePage()
                 .validateVideoIsPaused()
                 .validateVideoIsPlayed();
    }
}
