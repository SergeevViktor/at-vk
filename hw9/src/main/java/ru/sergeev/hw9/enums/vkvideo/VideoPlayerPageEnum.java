package ru.sergeev.hw9.enums.vkvideo;

import lombok.Getter;

public enum VideoPlayerPageEnum {
    VIDEO_VIEW("com.vk.vkvideo:id/videoViewContainer"),
    VIDEO_PROGRESS("com.vk.vkvideo:id/current_progress");

    @Getter
    private String val;

    VideoPlayerPageEnum(String val) {
        this.val = val;
    }
}