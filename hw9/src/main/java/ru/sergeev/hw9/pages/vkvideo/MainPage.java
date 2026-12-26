package ru.sergeev.hw9.pages.vkvideo;

import com.codeborne.selenide.SelenideElement;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import ru.sergeev.corecommon.exceptions.TestDefectException;
import ru.sergeev.hw9.pages.BasePage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static io.qameta.allure.Allure.step;
import static io.qameta.allure.model.Parameter.Mode.HIDDEN;
import static ru.sergeev.coreui.enums.AwaitEnum.*;
import static ru.sergeev.hw9.acts.BaseActs.takeScreenshot;
import static ru.sergeev.hw9.enums.vkvideo.MainPageEnum.*;

public class MainPage extends BasePage {
    private static final SelenideElement tabMain = $(AppiumBy.id(TAB_MAIN.getVal()));
    private static final SelenideElement searchBtn = $(AppiumBy.id(SEARCH_BUTTON.getVal()))
            .as("Search btn");
    private static final SelenideElement queryField = $(AppiumBy.id(QUERY_FIELD.getVal()))
            .as("Query field");
    private static final SelenideElement searchSuggestion = $(AppiumBy.id(SEARCH_SUGGESTION.getVal()))
            .as("Search suggestion");

    private static final double X = 0.5;
    private static final double Y = 0.3;

    @Step("Проверяем, что отображается главная страница")
    public MainPage validatePage() {
        closeOnboardingImg(SEC_10.toDuration());
        closeLoginView(SEC_10.toDuration(), X, Y);
        awaitMill(SEC_2.getVal());
        step("Проверяем, что в нижнем меню выделена иконка главной страницы", () -> {
            if (!tabMain.is(selected)) {
                takeScreenshot();
                throw new TestDefectException("Странциа не отображается, " +
                        "проведите дебаг для выяления причины.");
            }
        });

        return this;
    }

    @Step("Ищем видео через поисковую строку")
    public MainPage searchByText(String text) {
        clickRequestElement(searchBtn, searchBtn.getAlias(), SEC_5.toDuration());
        injectTextIntoField(queryField, queryField.getAlias(), text, false);
        clickRequestElement(searchSuggestion, searchSuggestion.getAlias(), SEC_5.toDuration());

        return this;
    }

    @Step("Открываем видео, содержащее в названии '{0}'")
    public <T extends BasePage> T openVideoByTextInTitle(String text,
                                                         @Param(mode = HIDDEN) Class<T> nextPage) {
        scrollToAnyElement(text);
        SelenideElement element = getVideoElementByTextInTitle(text).as("Video element: " + text);

        clickRequestElement(element, element.getAlias(), SEC_10.toDuration());
        awaitMill(SEC_12.getVal());

        return nextPage.cast(page(nextPage));
    }

    public MainPage someWait() {
        awaitMill(SEC_5.getVal());

        return this;
    }

    private SelenideElement getVideoElementByTextInTitle(String text) {
        return $x("//*[contains(@text, '" + text + "')]" +
                "/ancestor::android.widget.LinearLayout");
    }
}
