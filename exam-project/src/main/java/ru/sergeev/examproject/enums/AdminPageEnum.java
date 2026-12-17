package ru.sergeev.examproject.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AdminPageEnum {
    TITLE("//h2"),
    USERNAME_FIELD("//input[@id='username']"),
    PASSWORD_FIELD("//input[@id='password']"),
    LOGIN_BUTTON("//button[@id='doLogin']"),
    PRECEDING_INPUT_FIELD_LABEL("./preceding-sibling::label"),

    LOGIN_ERROR_MASSAGE("//div[contains(@class, 'alert')]");

    private final String val;
}
