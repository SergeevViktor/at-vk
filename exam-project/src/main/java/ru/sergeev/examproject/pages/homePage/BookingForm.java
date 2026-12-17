package ru.sergeev.examproject.pages.homePage;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.sergeev.coreui.pages.BasePage;
import ru.sergeev.examproject.enums.RoomsFormEnum;
import ru.sergeev.examproject.pageElements.Button;
import ru.sergeev.examproject.pageElements.DataPicker;
import ru.sergeev.examproject.pageElements.InputField;

import static com.codeborne.selenide.Selenide.$x;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_2;
import static ru.sergeev.examproject.enums.BookingFormEnum.*;

public class BookingForm extends BasePage {
    private final SelenideElement root;
    private final Button checklAvailabilityBtn;
    private final InputField checkInField;
    private final InputField checkOutField;
    private DataPicker dataPicker;

    public BookingForm(SelenideElement root) {
        this.root = root;
        this.checklAvailabilityBtn = new Button(root.$x(CHECK_AVAILABILITY_BUTTON.getVal()));
        this.checkInField = new InputField(root.$x(CHECK_IN_FIELD.getVal()), ANCESTOR_INPUT_FIELD_LABEL.getVal());
        this.checkOutField = new InputField(root.$x(CHECK_OUT_FIELD.getVal()), ANCESTOR_INPUT_FIELD_LABEL.getVal());
    }

    @Step("Проверка наличия формы свободных номеров")
    public BookingForm validatePage() {
        validatePageByText("Check Availability & Book Your Stay", ROOT.getVal() + TITLE.getVal());

        return this;
    }

    @Step("Отправляем форму")
    public BookingForm checkAvailability() {
        checklAvailabilityBtn.scrollToButton().clickOnElement();
        awaitMill(SEC_2.getVal());

        return this;
    }

    @Step("Переходим на форму комнат")
    public RoomsForm toRoomsForm() {
        return new RoomsForm($x(RoomsFormEnum.ROOT.getVal()));
    }

    public DataPicker getDataPickerByInputField(String field) {
        DataPicker dp;
        switch (field) {
            case "in":
                dp = checkInField.clickOnInputFieldAndGetDataPicker(DATA_PICKER.getVal());
                this.dataPicker = dp;
                break;
            case "out":
                dp = checkOutField.clickOnInputFieldAndGetDataPicker(DATA_PICKER.getVal());
                this.dataPicker = dp;
                break;
            default: dp = null;
        }

        return dp;
    }
}
