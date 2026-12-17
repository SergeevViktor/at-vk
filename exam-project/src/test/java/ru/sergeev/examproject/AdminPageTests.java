package ru.sergeev.examproject;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import ru.sergeev.coreui.valueObjects.Credentials;
import ru.sergeev.coreui.valueObjects.NetworkModel;
import ru.sergeev.examproject.acts.AutoInTestingActs;
import ru.sergeev.examproject.pages.AdminPage;
import ru.sergeev.examproject.pages.HomePage;

import static io.qameta.allure.Allure.step;
import static ru.sergeev.coreui.acts.BaseActs.checkResult;
import static ru.sergeev.coreui.acts.BaseActs.checkTruth;
import static ru.sergeev.coreui.utils.NetworkMonitor.startMonitoring;
import static ru.sergeev.coreui.utils.NetworkMonitor.wasEndpointCalled;

@Owner("sergeev.v.a")
@Epic("AutoInTesting")
@Feature("Shady Meadows B&B -> Admin")
public class AdminPageTests extends ExamProjectAbstractUiTest {
    @Autowired
    private AutoInTestingActs acts;

    @Story("login")
    @DisplayName("Аутентификация")
    @Tag("admin")
    @ParameterizedTest(name = ": негативный")
    @MethodSource("ru.sergeev.examproject.helper.DataProvider#providerAuthenticationNegative")
    void authenticationNegative(Credentials credentials, String expectedErrorMassage, NetworkModel networkModel) {
        AdminPage adminPage = acts.open(BASE_EXAM_UI_URL, HomePage.class)
                .validatePage()
                .toAdmin(AdminPage.class)
                .validatePage();

        startMonitoring();

        String errorMassage = adminPage
                .doLogin(credentials.username(), credentials.password())
                .saveErrorMassage();

        step("Проверка ожидаемого сообщения", () -> {
            checkResult(expectedErrorMassage, errorMassage);
        });

        checkTruth(wasEndpointCalled(networkModel.endpoint(), networkModel.method(), networkModel.statusCode()));
    }
}
