package ru.sergeev.examproject.helper;

import org.apache.http.HttpStatus;
import org.junit.jupiter.params.provider.Arguments;
import ru.sergeev.coreui.valueObjects.Credentials;
import ru.sergeev.coreui.valueObjects.NetworkModel;
import ru.sergeev.examproject.dto.body.ContactFormDto;
import ru.sergeev.examproject.dto.factory.ContactFormFactory;

import java.util.List;
import java.util.stream.Stream;

public class DataProvider {

    public static Stream<Arguments> providerAuthenticationNegative() {

        return Stream.of(Arguments.of(
                new Credentials("testUser", "testPassword"),
                "Invalid credentials",
                new NetworkModel("ui-api/auth/login", "POST", HttpStatus.SC_UNAUTHORIZED)
        ));
    }

    public static Stream<Arguments> providerSubmittingEmptyForm() {

        return Stream.of(Arguments.of(
                List.of("Phone may not be blank", "Name may not be blank", "Subject may not be blank",
                        "Message must be between 20 and 2000 characters.", "Phone must be between 11 and 21 characters.",
                        "Email may not be blank", "Subject must be between 5 and 100 characters.",
                        "Message may not be blank")
        ));
    }

    public static Stream<Arguments> providerSubmittingContactForm() {
        ContactFormDto dto = ContactFormFactory.defaultContactForm().build();

        return Stream.of(Arguments.of(
                dto, List.of("Thanks for getting in touch " + dto.getName() + "!"),
                List.of("We'll get back to you about", dto.getSubject(), "as soon as possible.")
        ));
    }

    public static Stream<Arguments> providerSubmittingBookingForm() {

        return Stream.of(Arguments.of(
                "11", "17"
        ));
    }
}