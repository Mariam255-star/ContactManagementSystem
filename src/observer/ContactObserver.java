package observer;

import model.Contact;

/** Observer: implemented by any object that wants to hear about changes. */
public interface ContactObserver {

    void onContactAdded(Contact contact);

    void onContactUpdated(Contact contact);

    void onContactDeleted(int contactId);
}
