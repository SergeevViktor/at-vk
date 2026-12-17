package ru.sergeev.examproject.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum HomePageEnum {
    TITLE("//span[text()='Shady Meadows B&B']"),
    ADMIN_BUTTON("//li/a[text()='Admin']");

    private final String val;
}