package de.mm65;

public class Main {

    final static String NULL = null;

    public static void main(String[] args) {
        assert(new Person("John", "Doe").displayName().equals("John Doe"));
        assert(new Person("John", NULL).displayName().equals("John"));
        assert(new Person(NULL, "Doe").displayName().equals("Mr./Ms. Doe"));
        assert(new Person(NULL, NULL).displayName().equals("<unnamed>"));
        System.out.println("All tests passed!\n:-)\n");
    }

}