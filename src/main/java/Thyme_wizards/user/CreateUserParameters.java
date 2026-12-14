package Thyme_wizards.user;

import Thyme_wizards.user.jpa.Gender;
import Thyme_wizards.user.jpa.PhoneNumber;
import Thyme_wizards.user.jpa.UserName;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Objects;

public record CreateUserParameters(
        @NotNull UserName userName,
        @NotNull Gender gender,
        @NotNull LocalDate birthday,
        @NotNull Email email,
        @NotNull PhoneNumber phoneNumber) {

    public CreateUserParameters {
        Objects.requireNonNull(userName, "userName must not be null");
        Objects.requireNonNull(gender, "gender must not be null");
        Objects.requireNonNull(birthday, "birthday must not be null");
        Objects.requireNonNull(email, "email must not be null");
        Objects.requireNonNull(phoneNumber, "phoneNumber must not be null");
    }
}
