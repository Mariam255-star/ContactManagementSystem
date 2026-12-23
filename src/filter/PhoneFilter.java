package filter;

import model.Contact;

/** Decorator: Partial match on the phone number. */
public class PhoneFilter extends FilterDecorator {

    private final String value;

    public PhoneFilter(ContactFilter wrapped, String value) {
        super(wrapped);
        this.value = value;
    }

    @Override
    protected boolean matches(Contact contact) {
        return contact.getPhone().contains(value);
    }
}
