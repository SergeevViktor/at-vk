package ru.sergeev.examproject.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum RoomsFormEnum {
    ROOT("//section[@id='rooms']"),
    TITLE("//h2"),
    LIST_ROOM_CARTS(".//div[contains(@class, 'card')]");

    private final String val;
}
