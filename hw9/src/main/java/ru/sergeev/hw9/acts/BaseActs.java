package ru.sergeev.hw9.acts;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import lombok.NoArgsConstructor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import ru.sergeev.hw9.pages.BasePage;

import java.io.ByteArrayInputStream;

import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static io.qameta.allure.Allure.addAttachment;
import static io.qameta.allure.model.Parameter.Mode.HIDDEN;

@NoArgsConstructor
public class BaseActs {

    @Step("Открываем приложение")
    public <T extends BasePage> T open(@Param(mode = HIDDEN) Class<T> pageObjectClass) {
        Selenide.open();
        return pageObjectClass.cast(page(pageObjectClass));
    }

    public static void takeScreenshot() {
        byte[] screenshot = ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
        addAttachment("screenshot", new ByteArrayInputStream(screenshot));
    }
}
