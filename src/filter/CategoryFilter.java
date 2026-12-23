package filter;

import model.Contact;

/** Decorator: Keeps one category only. */
public class CategoryFilter extends FilterDecorator {

    private final String value;

    public CategoryFilter(ContactFilter wrapped, String value) {
        super(wrapped);
        this.value = value;
    }

    @Override
    protected boolean matches(Contact contact) {
        return contact.getCategory().equalsIgnoreCase(value);
    }
}
