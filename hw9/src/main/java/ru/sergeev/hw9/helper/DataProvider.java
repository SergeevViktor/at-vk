package ru.sergeev.hw9.helper;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

public class DataProvider {

    public static Stream<Arguments> providerAppOpened() {

        return Stream.of(Arguments.of(
                "com.vk.vkvideo"
        ));
    }

    public static Stream<Arguments> providerVideoPlaybackIsPositive() {

        return Stream.of(Arguments.of(
                "appium mobile tests", "Appium Step by Step"
        ));
    }
}
