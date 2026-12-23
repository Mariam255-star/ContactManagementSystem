package singleton;

import factory.ContactFactory;
import java.util.List;
import model.Contact;
import observer.ContactObserver;
import observer.ContactSubject;
import storage.CachingStorageProxy;
import storage.ContactStorage;
import storage.FileStorageAdapter;
import storage.ObjectFile;

/** Singleton: the single point of access to the contacts. */
public class ContactManager {

    private static ContactManager instance;

    private final ContactStorage storage;
    private final ContactSubject subject = new ContactSubject();

    // Private constructor: no other class can create a ContactManager.
    private ContactManager() {
        storage = new CachingStorageProxy(
                new FileStorageAdapter(new ObjectFile("contacts.dat")));
    }

    public static ContactManager getInstance() {
        if (instance == null) {
            instance = new ContactManager();
        }
        return instance;
    }

    public void addObserver(ContactObserver observer) {
        subject.addObserver(observer);
    }

    public List<Contact> getAllContacts() {
        return storage.load();
    }

    /** Creates a contact with the next free ID and stores it. */
    public void addContact(String name, String phone, String email, String category) {
        int newId = 1;
        for (Contact c : getAllContacts()) {
            newId = Math.max(newId, c.getId() + 1);
        }
        Contact contact = ContactFactory.createContact(newId, name, phone, email, category);
        List<Contact> contacts = getAllContacts();
        contacts.add(contact);
        storage.save(contacts);
        subject.notifyContactAdded(contact);
    }

    public void updateContact(int id, String name, String phone, String email, String category) {
        Contact contact = ContactFactory.createContact(id, name, phone, email, category);
        List<Contact> contacts = getAllContacts();
        // Replace the contact that has the same ID.
        contacts.replaceAll(c -> c.getId() == id ? contact : c);
        storage.save(contacts);
        subject.notifyContactUpdated(contact);
    }

    public void deleteContact(int id) {
        List<Contact> contacts = getAllContacts();
        contacts.removeIf(c -> c.getId() == id);
        storage.save(contacts);
        subject.notifyContactDeleted(id);
    }

    /** True if a contact other than ignoredId already uses this phone. */
    public boolean isPhoneUsed(String phone, int ignoredId) {
        return getAllContacts().stream()
                .anyMatch(c -> c.getId() != ignoredId && c.getPhone().equals(phone));
    }
}
