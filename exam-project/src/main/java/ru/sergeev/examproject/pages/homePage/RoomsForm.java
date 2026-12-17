package ru.sergeev.examproject.pages.homePage;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.sergeev.coreui.pages.BasePage;

import static ru.sergeev.examproject.enums.RoomsFormEnum.*;

public class RoomsForm extends BasePage {
    private final SelenideElement root;
    private final ElementsCollection listRooms;

    public RoomsForm(SelenideElement root) {
        this.root = root;
        this.listRooms = root.$$x(LIST_ROOM_CARTS.getVal());
    }

    @Step("Проверка наличия формы номеров")
    public RoomsForm validatePage() {
        validatePageByText("Our Rooms", ROOT.getVal() + TITLE.getVal());

        return this;
    }

    @Step("Сохраняем количество появившихся карточек")
    public int getCountRooms() {
        return listRooms.size();
    }
}
