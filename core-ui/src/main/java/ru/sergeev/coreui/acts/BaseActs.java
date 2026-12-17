package ru.sergeev.coreui.acts;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;

import java.util.List;

import static io.qameta.allure.model.Parameter.Mode.HIDDEN;

public class BaseActs {

    @Step("Переходим по адресу: {relativeOrAbsoluteUrl}")
    public <PageObjectClass> PageObjectClass open(@Param(mode = HIDDEN) String relativeOrAbsoluteUrl,
                                                  @Param(mode = HIDDEN) Class<PageObjectClass> pageObjectClassClass) {
        return Selenide.open(relativeOrAbsoluteUrl, pageObjectClassClass);
    }

    @Step("Проверка результата: условие должно быть true")
    public static void checkTruth(boolean condition) {
        Assertions.assertTrue(condition, "Результат не совпадает с ожидаемым: " + condition);
    }

    @Step("Проверка содержания")
    public static void checkTruthByListContainsElements(List<String> resultList, List<String> expectedList) {
        for (String s : resultList) {
            checkTruth(expectedList.contains(s));
        }
    }

    @Step("Проверка результата: объекты должны быть равны")
    public static void checkResult(Object result, Object expected) {
        Assertions.assertEquals(expected, result,
                "Фактический результат не совпадает с ожидаемым. " +
                        result + "|" + expected);
    }

    @Step("Проверка результата: объекты не должны быть равны")
    public static void checkDifference(Object result, Object expected) {
        Assertions.assertNotEquals(expected, result,
                "Фактический результат совпадает с ожидаемым. " +
                        result + "|" + expected);
    }
}
