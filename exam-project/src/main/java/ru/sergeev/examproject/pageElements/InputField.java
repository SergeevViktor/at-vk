package ru.sergeev.examproject.pageElements;

import com.codeborne.selenide.SelenideElement;
import ru.sergeev.coreui.pages.BasePage;
import ru.sergeev.examproject.enums.BookingFormEnum;

import static com.codeborne.selenide.Selenide.$x;
import static io.qameta.allure.Allure.step;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_1;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_2;

public class InputField extends BasePage {
    private final SelenideElement root;
    private String name;

    public InputField(SelenideElement root, String siblingSelector) {
        this.root = root;

        if (siblingSelector != null) {
            SelenideElement el = root.$x(siblingSelector);
            if (!el.getText().isBlank()) {
                this.name = el.getText();
            }
        } else {
            this.name = "unnamed";
        }
    }

    public void injectTextInto(String text) {
        step("Заполняем поле '" + name + "' текстом '" + text + "'", () ->
                injectTextIntoField(root, text, true));
    }

    public DataPicker clickOnInputFieldAndGetDataPicker(String xPathDataPicker) {
        step("Кликаем на поле '" + name + "' чтобы открыть календарь", () ->
                clickOnRequestElement(root, SEC_2.toDuration()));
        awaitMill(SEC_1.getVal());

        return new DataPicker($x(BookingFormEnum.ROOT.getVal()).$x(xPathDataPicker));
    }
}
