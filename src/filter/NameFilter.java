package filter;

import model.Contact;

/** Decorator: Partial match on the name, ignoring case. */
public class NameFilter extends FilterDecorator {

    private final String value;

    public NameFilter(ContactFilter wrapped, String value) {
        super(wrapped);
        this.value = value;
    }

    @Override
    protected boolean matches(Contact contact) {
        return contact.getName().toLowerCase().contains(value.toLowerCase());
    }
}
