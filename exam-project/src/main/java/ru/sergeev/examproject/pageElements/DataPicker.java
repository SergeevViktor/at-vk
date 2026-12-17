package ru.sergeev.examproject.pageElements;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.sergeev.coreui.pages.BasePage;
import ru.sergeev.examproject.pages.homePage.BookingForm;

import static com.codeborne.selenide.Selenide.$x;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_1;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_2;
import static ru.sergeev.examproject.enums.BookingFormEnum.*;

public class DataPicker extends BasePage {
    private final SelenideElement root;
    private final Button nextMonthBtn;

    public DataPicker(SelenideElement root) {
        this.root = root;
        this.nextMonthBtn = new Button(root.$x(NEXT_MONTH_BUTTON.getVal()));
    }

    @Step("Переходим на следующий месяц")
    public DataPicker toNextMonth() {
        nextMonthBtn.clickOnElement();

        return this;
    }

    @Step("Выбираем дату '{day}'")
    public BookingForm chooseDateAndCastTo(String day) {
        clickOnRequestElement(getXPathByDay(day), SEC_2.toDuration());
        awaitMill(SEC_1.getVal());

        return new BookingForm($x(ROOT.getVal()));
    }

    private SelenideElement getXPathByDay(String day) {
        return root.$x(LIST_DAYS.getVal() + " and text()='" + day + "']");
    }
}
