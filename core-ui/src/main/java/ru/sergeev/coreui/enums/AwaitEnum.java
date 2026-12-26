package ru.sergeev.coreui.enums;

import lombok.Getter;

import java.time.Duration;

public enum AwaitEnum {
    SEC_1(1),
    SEC_2(2),
    SEC_5(5),
    SEC_10(10),
    SEC_12(12),
    SEC_15(15);

    @Getter
    private final long val;

    AwaitEnum(long val) {
        this.val = val;
    }

    public Duration toDuration() {
        return Duration.ofSeconds(val);
    }
}
