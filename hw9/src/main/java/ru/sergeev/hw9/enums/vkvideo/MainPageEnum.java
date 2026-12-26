package ru.sergeev.hw9.enums.vkvideo;

import lombok.Getter;

public enum MainPageEnum {
    TAB_MAIN("com.vk.vkvideo:id/tab_main"),
    SEARCH_BUTTON("com.vk.vkvideo:id/search_button"),
    QUERY_FIELD("com.vk.vkvideo:id/query"),
    SEARCH_SUGGESTION("com.vk.vkvideo:id/search_suggestion");

    @Getter
    private String val;

    MainPageEnum(String val) {
        this.val = val;
    }
}
