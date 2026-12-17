package ru.sergeev.examproject;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import ru.sergeev.examproject.acts.AutoInTestingActs;
import ru.sergeev.examproject.dto.body.ContactFormDto;
import ru.sergeev.examproject.pages.HomePage;
import ru.sergeev.examproject.pages.homePage.BookingForm;
import ru.sergeev.examproject.pages.homePage.ContactForm;

import java.util.List;

import static io.qameta.allure.Allure.step;
import static ru.sergeev.coreui.acts.BaseActs.*;

@Owner("sergeev.v.a")
@Epic("AutoInTesting")
@Feature("Shady Meadows B&B")
public class HomePageTests extends ExamProjectAbstractUiTest {
    @Autowired
    private AutoInTestingActs acts;

    @Story("contact-form")
    @DisplayName("Отправка формы")
    @Tag("contact-form")
    @ParameterizedTest(name = ": пустая")
    @MethodSource("ru.sergeev.examproject.helper.DataProvider#providerSubmittingEmptyForm")
    void submittingEmptyForm(List<String> expectedErrorMassages) {
        List<String> errorMassages = acts.open(BASE_EXAM_UI_URL, HomePage.class)
                .validatePage()
                .toContactForm(ContactForm.class)
                .validatePage()
                .submit()
                .getListOfErrorMassages();

        step("Проверка соответствия высветившихся ошибок", () -> {
            checkTruthByListContainsElements(errorMassages, expectedErrorMassages);
        });
    }

    @Story("contact-form")
    @DisplayName("Отправка формы")
    @Tag("contact-form")
    @ParameterizedTest(name = ": корректно заполненная")
    @MethodSource("ru.sergeev.examproject.helper.DataProvider#providerSubmittingContactForm")
    void submittingContactForm(ContactFormDto dto, List<String> expectedTitle, List<String> expectedMassages) {
        ContactForm contactForm = acts.open(BASE_EXAM_UI_URL, HomePage.class)
                .validatePage()
                .toContactForm(ContactForm.class)
                .validatePage()
                .fillFields(dto)
                .submit()
                .initConfirmSubmitSection();

        List<String> title = contactForm.getListConfirmSubmitTitle();
        List<String> massages =contactForm.getListConfirmSubmitMassages();

        step("Проверка соответствия высветившегося тайтла", () -> {
            checkResult(title, expectedTitle);
        });
        step("Проверка соответствия высветившихся сообщений", () -> {
            checkTruthByListContainsElements(massages, expectedMassages);
        });
    }

    @Story("booking-form")
    @DisplayName("Отправка формы")
    @Tag("booking-form")
    @ParameterizedTest(name = ": заполнение дат")
    @MethodSource("ru.sergeev.examproject.helper.DataProvider#providerSubmittingBookingForm")
    void submittingBookingForm(String in, String out) {
        int count = acts.open(BASE_EXAM_UI_URL, HomePage.class)
                .validatePage()
                .toBookingForm(BookingForm.class)
                .validatePage()
                .getDataPickerByInputField("in")
                .toNextMonth()
                .chooseDateAndCastTo(in)
                .getDataPickerByInputField("out")
                .toNextMonth()
                .chooseDateAndCastTo(out)
                .checkAvailability()
                .toRoomsForm()
                .validatePage()
                .getCountRooms();

        step("Проверка, что количество комнат не 0", () -> {
            checkTruth(count > 0);
        });
    }
}
