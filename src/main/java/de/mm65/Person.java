package de.mm65;

import java.util.Optional;

public record Person(Optional<String> firstName, Optional<String> lastName) {

    public Person(final String firstName, final String lastName) {
        this(Optional.ofNullable(firstName), Optional.ofNullable(lastName));
    }

    public String displayName() {
        return firstName.map(fn -> lastName.map(ln -> fn + " " + ln).orElse(fn))
                .orElse(lastName.map(ln -> "Mr./Ms. " + ln).orElse("<unnamed>"));
    }

}
