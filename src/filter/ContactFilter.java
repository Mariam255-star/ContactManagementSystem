package filter;

import java.util.List;
import model.Contact;

/** Component of the Decorator: anything that can produce a list of contacts. */
public interface ContactFilter {

    List<Contact> apply(List<Contact> contacts);
}
