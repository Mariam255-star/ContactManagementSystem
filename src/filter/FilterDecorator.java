package filter;

import java.util.List;
import model.Contact;

/** Base decorator: wraps another filter and adds one more condition to it. */
public abstract class FilterDecorator implements ContactFilter {

    private final ContactFilter wrapped;

    protected FilterDecorator(ContactFilter wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public List<Contact> apply(List<Contact> contacts) {
        // First run the wrapped filter, then keep only what matches this one.
        return wrapped.apply(contacts).stream()
                .filter(this::matches)
                .toList();
    }

    protected abstract boolean matches(Contact contact);
}
