package de.mm65;

public record Person(String firstName, String lastName) {

    public String displayName() {
        if  (firstName == null) {
            if  (lastName == null) {
                return "<unnamed>";
            } else  {
                return "Mr./Ms. " + lastName;
            }
        } else {
            if  (lastName == null) {
                return firstName;
            }  else  {
                return firstName + " " + lastName;
            }
        }
    }

}
