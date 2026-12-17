package ru.sergeev.examproject.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum BookingFormEnum {
    ROOT("//section[@id='booking']"),
    TITLE("//h3"),
    CHECK_IN_FIELD(".//label[@for='checkin']/..//input"),
    CHECK_OUT_FIELD(".//label[@for='checkout']/..//input"),
    ANCESTOR_INPUT_FIELD_LABEL("./ancestor::div/label"),
    CHECK_AVAILABILITY_BUTTON(".//button"),

    DATA_PICKER(".//div[@aria-label='Choose Date']"),
    NEXT_MONTH_BUTTON(".//button[@aria-label='Next Month']"),
    LIST_DAYS(".//div[contains(@class, 'react-datepicker__day')");

    private final String val;
}