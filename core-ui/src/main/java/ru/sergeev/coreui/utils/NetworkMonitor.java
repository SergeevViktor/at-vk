package ru.sergeev.coreui.utils;

import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.HasDevTools;
import org.openqa.selenium.devtools.v159.network.Network;
import org.openqa.selenium.devtools.v159.network.model.Request;
import org.openqa.selenium.devtools.v159.network.model.Response;
import ru.sergeev.corecommon.exceptions.TestDefectException;

import java.util.*;

import static io.qameta.allure.model.Parameter.Mode.HIDDEN;

/**
 * Класс для работы с сетевыми запросами
 */
public class NetworkMonitor {
    private static final List<Request> REQUEST = new ArrayList<>();
    private static final List<Response> RESPONSE = new ArrayList<>();
    private static final Map<String, Request> REQUEST_MAP = new HashMap<>();
    private static final Map<String, Response> RESPONSE_MAP = new HashMap<>();
    private static DevTools devTools;

    public static void startMonitoring() {
        if (WebDriverRunner.getWebDriver() instanceof HasDevTools driver) {
            devTools = driver.getDevTools();
            devTools.createSessionIfThereIsNotOne();
            devTools.send(Network.enable(Optional.empty(),
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty()
            ));

            devTools.addListener(Network.requestWillBeSent(), request -> {
                REQUEST.add(request.getRequest());
                REQUEST_MAP.put(request.getRequestId().toString(), request.getRequest());
            });
            devTools.addListener(Network.responseReceived(), response -> {
                RESPONSE.add(response.getResponse());
                RESPONSE_MAP.put(response.getRequestId().toString(), response.getResponse());
            });
        } else {
            throw new TestDefectException("Webdriver does not implement DevTools");
        }
    }

    public static boolean wasEndpointCalled(@Param(mode = HIDDEN) String endpoint) {
        return REQUEST.stream().anyMatch(request -> request.getUrl().contains(endpoint));
    }

    @Step("Проверка, что был вызван запрос по endpoint: {0} с методом: {1} и статусом: {2}")
    public static boolean wasEndpointCalled(@Param(mode = HIDDEN) String endpoint,
                                            @Param(mode = HIDDEN) String method,
                                            @Param(mode = HIDDEN) int statusCode) {
        return REQUEST.stream()
                .filter(request -> request.getUrl().contains(endpoint)
                        && request.getMethod().equalsIgnoreCase(method))
                .anyMatch(request -> {
                    Optional<Response> matchingResponse = RESPONSE.stream()
                            .filter(response -> response.getUrl().equals(request.getUrl()))
                            .findFirst();

                    return matchingResponse.isPresent() && matchingResponse.get().getStatus() == statusCode;
                });
    }

    public static void clearCapturedData() {
        REQUEST.clear();
        RESPONSE.clear();
        REQUEST_MAP.clear();
        RESPONSE_MAP.clear();
    }
}
