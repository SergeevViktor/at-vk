package ru.sergeev.hw9.enums;

import lombok.Getter;

public enum BaseEnum {
    ONBOARDING_IMG("com.vk.vkvideo:id/onboarding_image"),
    CLOSE_BTN_LEFT("com.vk.vkvideo:id/close_btn_left"),
    LOGIN_VIEW("com.vk.vkvideo:id/fast_login_view");

    @Getter
    private String val;

    BaseEnum(String val) {
        this.val = val;
    }
}
