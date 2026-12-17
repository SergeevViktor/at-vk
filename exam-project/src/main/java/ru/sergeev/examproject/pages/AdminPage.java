package ru.sergeev.examproject.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import ru.sergeev.coreui.pages.BasePage;
import ru.sergeev.examproject.pageElements.Button;
import ru.sergeev.examproject.pageElements.InputField;

import static com.codeborne.selenide.Selenide.$x;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_10;
import static ru.sergeev.examproject.enums.AdminPageEnum.*;

public class AdminPage extends BasePage {
    private static final InputField usernameFld = new InputField(
            $x(USERNAME_FIELD.getVal()), PRECEDING_INPUT_FIELD_LABEL.getVal());
    private static final InputField passwordFld = new InputField(
            $x(PASSWORD_FIELD.getVal()), PRECEDING_INPUT_FIELD_LABEL.getVal());
    private static final Button loginBtn = new Button($x(LOGIN_BUTTON.getVal()));
    private static final SelenideElement ERROR_MASSAGE = $x(LOGIN_ERROR_MASSAGE.getVal());

    @Step("Проверка открытия страницы 'Admin'")
    public AdminPage validatePage() {
        validatePageByText("Login", TITLE.getVal());

        return this;
    }

    @Step("Авторизация")
    public AdminPage doLogin(String username, String password) {
        usernameFld.injectTextInto(username);
        passwordFld.injectTextInto(password);
        loginBtn.clickOnElement();

        return this;
    }

    @Step("Сохраняем сообщение из ошибки")
    public String saveErrorMassage() {
        return existElementToBeVisible(ERROR_MASSAGE, SEC_10.toDuration()).getText();
    }
}
