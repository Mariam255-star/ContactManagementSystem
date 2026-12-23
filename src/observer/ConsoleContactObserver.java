package observer;

import model.Contact;

/** Observer that writes every change to the console as a simple log. */
public class ConsoleContactObserver implements ContactObserver {

    @Override
    public void onContactAdded(Contact contact) {
        System.out.println("Observer: contact added -> " + contact.getName());
    }

    @Override
    public void onContactUpdated(Contact contact) {
        System.out.println("Observer: contact updated -> " + contact.getName());
    }

    @Override
    public void onContactDeleted(int contactId) {
        System.out.println("Observer: contact deleted, ID -> " + contactId);
    }
}
