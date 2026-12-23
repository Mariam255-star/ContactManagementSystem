package filter;

import java.util.List;
import model.Contact;

/** Concrete component: the starting point, which keeps every contact. */
public class AllContacts implements ContactFilter {

    @Override
    public List<Contact> apply(List<Contact> contacts) {
        return contacts;
    }
}
