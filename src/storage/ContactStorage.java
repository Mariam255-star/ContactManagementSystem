package storage;

import java.util.List;
import model.Contact;

/** The interface the program expects for storage (the Adapter's "target"). */
public interface ContactStorage {

    List<Contact> load();

    void save(List<Contact> contacts);
}
