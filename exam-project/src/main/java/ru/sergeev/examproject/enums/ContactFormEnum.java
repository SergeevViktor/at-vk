package ru.sergeev.examproject.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ContactFormEnum {
    ROOT("//section[@id='contact']"),
    TITLE_PATH("//h3"),
    TITLE_TEXT("Send Us a Message"),
    USERNAME_FIELD("//input[@data-testid='ContactName']"),
    EMAIL_FIELD("//input[@data-testid='ContactEmail']"),
    PHONE_FIELD("//input[@data-testid='ContactPhone']"),
    SUBJECT_FIELD("//input[@data-testid='ContactSubject']"),
    MASSAGE_FIELD("//textarea[@data-testid='ContactDescription']"),
    PRECEDING_INPUT_FIELD_LABEL("./preceding-sibling::label"),
    SUBMIT_BUTTON(".//button"),

    ERROR_MASSAGE_BLOCK("//div[contains(@class, 'alert')]"),
    LIST_ERROR_MASSAGES("./p"),

    CONFIRM_SUBMIT_BLOCK(".//div[contains(@class, 'card shadow')]"),
    LIST_CONFIRM_SUBMIT_TITLE(".//h3"),
    LIST_CONFIRM_SUBMIT_MASSAGE(".//p");

    private final String val;
}