package observer;

import java.util.ArrayList;
import java.util.List;
import model.Contact;

/** Keeps the list of observers and notifies them after each change. */
public class ContactSubject {

    private final List<ContactObserver> observers = new ArrayList<>();

    public void addObserver(ContactObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(ContactObserver observer) {
        observers.remove(observer);
    }

    public void notifyContactAdded(Contact contact) {
        for (ContactObserver observer : observers) {
            observer.onContactAdded(contact);
        }
    }

    public void notifyContactUpdated(Contact contact) {
        for (ContactObserver observer : observers) {
            observer.onContactUpdated(contact);
        }
    }

    public void notifyContactDeleted(int id) {
        for (ContactObserver observer : observers) {
            observer.onContactDeleted(id);
        }
    }
}
