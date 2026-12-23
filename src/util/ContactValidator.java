package util;

/** Checks the form input. It has this one responsibility only. */
public class ContactValidator {

    /** Returns an error message, or null when the input is valid. */
    public static String validate(String name, String phone, String email) {
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            return "Please fill in all fields!";
        }
        // Optional leading +, then 7 to 15 digits.
        if (!phone.matches("\\+?[0-9]{7,15}")) {
            return "Phone must contain 7 to 15 digits.";
        }
        // Basic shape: text@text.text
        if (!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            return "Please enter a valid email address.";
        }
        return null;
    }
}
