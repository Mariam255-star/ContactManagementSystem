package model;

import java.io.Serializable;

/**
 * Data shared by all contacts. This is the abstract "product" of the Factory:
 * each subclass represents one category.
 */
public abstract class Contact implements Serializable {

    // Version number used by Java serialization.
    private static final long serialVersionUID = 2L;

    private final int id;
    private final String name;
    private final String phone;
    private final String email;

    protected Contact(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    /** Each subclass returns its own category name. */
    public abstract String getCategory();

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }
}
