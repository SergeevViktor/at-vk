package ru.sergeev.examproject.dto.factory;

import lombok.experimental.UtilityClass;
import ru.sergeev.examproject.dto.body.ContactFormDto;

@UtilityClass
public class ContactFormFactory {

    public ContactFormDto.ContactFormDtoBuilder defaultContactForm() {
        return ContactFormDto.builder()
                .name("Viktor")
                .email("viktor@test.tu")
                .phone("79019990011")
                .subject("Test subject")
                .massage("Massage for my best test");
    }
}
