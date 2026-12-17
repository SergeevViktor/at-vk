package ru.sergeev.examproject.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import ru.sergeev.coreui.pages.BasePage;
import ru.sergeev.examproject.enums.BookingFormEnum;
import ru.sergeev.examproject.enums.ContactFormEnum;
import ru.sergeev.examproject.pageElements.Button;
import ru.sergeev.examproject.pages.homePage.BookingForm;
import ru.sergeev.examproject.pages.homePage.ContactForm;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.page;
import static io.qameta.allure.model.Parameter.Mode.HIDDEN;
import static ru.sergeev.coreui.enums.AwaitEnum.SEC_1;
import static ru.sergeev.examproject.enums.HomePageEnum.*;

public class HomePage extends BasePage {
    private static final Button adminBtn = new Button($x(ADMIN_BUTTON.getVal()));
    private static final SelenideElement CONTACT_FORM = $x(ContactFormEnum.ROOT.getVal());
    private static final SelenideElement BOOKING_FORM = $x(BookingFormEnum.ROOT.getVal());

    @Step("Проверка открытия страницы 'Shady Meadows B&B'")
    public HomePage validatePage() {
        validatePageByText("Shady Meadows B&B", TITLE.getVal());

        return this;
    }

    @Step("Переходим раздел 'Admin'")
    public <T extends BasePage> T toAdmin(@Param(mode = HIDDEN) Class<T> nextPage) {
        adminBtn.clickOnElement();

        return nextPage.cast(page(nextPage));
    }

    @Step("Переходим к форме обратной связи")
    public <T extends BasePage> T toContactForm(@Param(mode = HIDDEN) Class<T> nextPage) {
        CONTACT_FORM.scrollIntoCenter();
        awaitMill(SEC_1.getVal());

        return nextPage.cast(page(new ContactForm(CONTACT_FORM)));
    }

    @Step("Переходим к форме првоерки свободных номеров")
    public <T extends BasePage> T toBookingForm(@Param(mode = HIDDEN) Class<T> nextPage) {
        BOOKING_FORM.scrollIntoCenter();
        awaitMill(SEC_1.getVal());

        return nextPage.cast(page(new BookingForm(BOOKING_FORM)));
    }
}
