package ru.sergeev.coreui.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import ru.sergeev.corecommon.exceptions.TestDefectException;

import java.io.ByteArrayInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static io.qameta.allure.Allure.addAttachment;
import static io.qameta.allure.model.Parameter.Mode.HIDDEN;
import static java.lang.Thread.sleep;
import static ru.sergeev.coreui.acts.BaseActs.checkResult;
import static ru.sergeev.coreui.enums.AwaitEnum.*;

public abstract class BasePage {

    public static void takeScreenshot() {
        byte[] screenshot = ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
        addAttachment("screenshot", "image/png", new ByteArrayInputStream(screenshot), ".png");
    }

    public BasePage validatePageByText(@Param(mode = HIDDEN) String name,
                                       @Param(mode = HIDDEN) String xpath) {
        String text = existElementToBeVisible($x(xpath), SEC_10.toDuration()).getText();
        checkResult(name, text);

        return this;
    }

    @Step("Добавляем cookie: {cookie}")
    public void addCookie(@Param(mode = HIDDEN) Cookie cookie) {
        getWebDriver().manage().addCookie(cookie);
    }

    @Step("Прокручиваем страницу до текста '{0}'")
    public void scrollToAnyElement(String text) {
        WebDriver driver = getWebDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        By locator = By.xpath("//*[contains(normalize-space(text()), '" + text + "')]");

        long deadline = System.currentTimeMillis() + SEC_10.getVal() * 1000;

        js.executeScript("window.scrollTo(0, 0);");
        while (System.currentTimeMillis() < deadline) {
            List<WebElement> found = driver.findElements(locator);
            if (!found.isEmpty()) {
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", found.get(0));
                return;
            }
            js.executeScript("window.scrollBy(0, 400);");
            awaitMill(SEC_1.getVal());
        }
        throw new TestDefectException("Text is not found: " + text);
    }

    protected boolean exceptElementToBeVisible(SelenideElement element, Duration duration) {
        return element.is(visible, duration);
    }

    protected SelenideElement existElementToBeVisible(SelenideElement element, Duration duration) {
        return element.shouldBe(visible, duration);
    }

    protected void clickOnRequestElement(SelenideElement element, Duration duration) {
        element.shouldBe(visible, duration).click();
    }

    protected void injectTextIntoField(SelenideElement element, String text, boolean clearBeforeInjection) {
        if (exceptElementToBeVisible(element, SEC_5.toDuration())) {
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

    protected List<String> getListByElementCollection(ElementsCollection elements) {
        List<String> list = new ArrayList<>();
        for (SelenideElement el : elements) {
            list.add(el.getText());
        }

        return list;
    }
}
