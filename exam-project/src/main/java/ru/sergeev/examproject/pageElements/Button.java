package ru.sergeev.examproject.pageElements;

import com.codeborne.selenide.SelenideElement;
import ru.sergeev.coreui.pages.BasePage;

import static io.qameta.allure.Allure.step;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_5;

public class Button extends BasePage {
    private final SelenideElement root;
    private final String name;

    public Button(SelenideElement root) {
        this.root = root;
        if (root.getText().isBlank()) {
            this.name = "unnamed";
        } else {
            this.name = root.getText();
        }
    }

    public void clickOnElement() {
        step("Кликаем на кнопку '" + name + "'", () ->
                clickOnRequestElement(root, SEC_5.toDuration()));
    }

    public Button scrollToButton() {
        step("Прокручиваем до кнопки '" + name + "'", root::scrollIntoCenter);

        return this;
    }
}
