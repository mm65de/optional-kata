package de.mm65;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PersonTest {

    final static String NULL = null;

    @Test
    public void testFirstNameAndLastNameAreGiven() {
        final Person p = new Person("John", "Doe");
        assertEquals("John Doe", p.displayName());
    }

    @Test
    public void testOnlyFirstNameIsGiven() {
        final Person p = new Person("John", NULL);
        assertEquals("John", p.displayName());
    }

    @Test
    public void testOnlyLastNameIsGiven() {
        final Person p = new Person(NULL, "Doe");
        assertEquals("Mr./Ms. Doe", p.displayName());
    }

    @Test
    public void testNeitherFirstNameNorLastNameAreGiven() {
        final Person p = new Person(NULL, NULL);
        assertEquals("<unnamed>", p.displayName());
    }

}
