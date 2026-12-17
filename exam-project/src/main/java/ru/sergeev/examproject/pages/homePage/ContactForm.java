package ru.sergeev.examproject.pages.homePage;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import ru.sergeev.coreui.pages.BasePage;
import ru.sergeev.examproject.dto.body.ContactFormDto;
import ru.sergeev.examproject.pageElements.Button;
import ru.sergeev.examproject.pageElements.InputField;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Selenide.*;
import static io.qameta.allure.model.Parameter.Mode.HIDDEN;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_2;
import static ru.sergeev.examproject.enums.ContactFormEnum.*;

public class ContactForm extends BasePage {
    private final SelenideElement root;
    private final InputField nameFld;
    private final InputField emailFld;
    private final InputField phoneFld;
    private final InputField subjectFld;
    private final InputField massageFld;
    private final Button submitBtn;
    private static final SelenideElement ERROR_MASSAGE = $x(ERROR_MASSAGE_BLOCK.getVal());
    private static SelenideElement confirmSubmitBlock;
    private static ElementsCollection listConfirmSubmitTitle;
    private static ElementsCollection listConfirmSubmitMassages;

    public ContactForm(SelenideElement root) {
        this.root = root;
        this.nameFld = new InputField($x(USERNAME_FIELD.getVal()), PRECEDING_INPUT_FIELD_LABEL.getVal());
        this.emailFld = new InputField($x(EMAIL_FIELD.getVal()), PRECEDING_INPUT_FIELD_LABEL.getVal());
        this.phoneFld = new InputField($x(PHONE_FIELD.getVal()), PRECEDING_INPUT_FIELD_LABEL.getVal());
        this.subjectFld = new InputField($x(SUBJECT_FIELD.getVal()), PRECEDING_INPUT_FIELD_LABEL.getVal());
        this.massageFld = new InputField($x(MASSAGE_FIELD.getVal()), PRECEDING_INPUT_FIELD_LABEL.getVal());
        this.submitBtn = new Button(root.$x(SUBMIT_BUTTON.getVal()));
    }

    @Step("Проверка наличия формы обратной связи")
    public ContactForm validatePage() {
        validatePageByText("Send Us a Message", ROOT.getVal() + TITLE_PATH.getVal());

        return this;
    }

    @Step("Заполняем поля формы")
    public ContactForm fillFields(ContactFormDto dto) {
        nameFld.injectTextInto(dto.getName());
        emailFld.injectTextInto(dto.getEmail());
        phoneFld.injectTextInto(dto.getPhone());
        subjectFld.injectTextInto(dto.getSubject());
        massageFld.injectTextInto(dto.getMassage());

        return this;
    }

    @Step("Отправляем форму")
    public ContactForm submit() {
        submitBtn.scrollToButton().clickOnElement();
        awaitMill(SEC_2.getVal());

        return this;
    }

    @Step("Сохраняем список срок тайтла успешной отправки формы")
    public List<String> getListConfirmSubmitTitle() {
        return getListByElementCollection(listConfirmSubmitTitle);
    }

    @Step("Сохраняем список сообщения успешной отправки формы")
    public List<String> getListConfirmSubmitMassages() {
        return getListByElementCollection(listConfirmSubmitMassages);
    }

    @Step("Возвращаемся к домашней странице")
    public <T extends BasePage> T toHomePage(@Param(mode = HIDDEN) Class<T> nextPage) {
        return nextPage.cast(page(nextPage));
    }

    @Step("Сохраняем список ошибок")
    public List<String> getListOfErrorMassages() {
        ERROR_MASSAGE.scrollIntoCenter();
        awaitMill(SEC_2.getVal());
        List<String> list = new ArrayList<>();
        for (SelenideElement el : ERROR_MASSAGE.$$x(LIST_ERROR_MASSAGES.getVal())) {
            list.add(el.getText());
        }

        return list;
    }

    public ContactForm initConfirmSubmitSection() {
        confirmSubmitBlock = existElementToBeVisible(root.$x(CONFIRM_SUBMIT_BLOCK.getVal()), SEC_2.toDuration());
        listConfirmSubmitTitle = confirmSubmitBlock.$$x(LIST_CONFIRM_SUBMIT_TITLE.getVal());
        listConfirmSubmitMassages = confirmSubmitBlock.$$x(LIST_CONFIRM_SUBMIT_MASSAGE.getVal());

        return this;
    }
}
