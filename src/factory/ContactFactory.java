package factory;

import model.Contact;
import model.FamilyContact;
import model.FriendContact;
import model.OtherContact;
import model.WorkContact;

/** Factory: the only place that decides which Contact subclass to create. */
public class ContactFactory {

    public static Contact createContact(int id, String name, String phone,
            String email, String category) {

        // Choose the concrete class from the category name.
        return switch (category) {
            case "Family" -> new FamilyContact(id, name, phone, email);
            case "Friends" -> new FriendContact(id, name, phone, email);
            case "Work" -> new WorkContact(id, name, phone, email);
            case "Other" -> new OtherContact(id, name, phone, email);
            default -> throw new IllegalArgumentException("Unknown category: " + category);
        };
    }
}
